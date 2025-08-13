package softuni.exam.service.impl;

import ch.qos.logback.core.pattern.FormatInfo;
import com.google.gson.Gson;
import jakarta.xml.bind.JAXBException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.Validator;
import softuni.exam.models.Car;
import softuni.exam.models.Dealer;
import softuni.exam.models.Dealership;
import softuni.exam.models.dto.DealerDto;
import softuni.exam.models.dto.DealerImportDto;
import softuni.exam.models.dto.DealershipDto;
import softuni.exam.repository.DealerRepository;
import softuni.exam.service.CarService;
import softuni.exam.service.DealerService;
import softuni.exam.util.ValidationUtilImpl;
import softuni.exam.util.XmlParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class DealerServiceImpl implements DealerService {

    private final DealerRepository repository;
    private final ValidationUtilImpl validator;
    private final ModelMapper modelMapper;
    private final XmlParser xmlParser;
    private final CarService carService;

    public DealerServiceImpl(DealerRepository repository, ValidationUtilImpl validator, ModelMapper modelMapper, XmlParser xmlParser, CarService carService) {
        this.repository = repository;
        this.xmlParser = xmlParser;
        this.validator = validator;
        this.modelMapper = modelMapper;
        this.carService = carService;
    }

    @Override
    public boolean areImported() {
        return this.repository.count() > 0;
    }

    @Override
    public String readDealersFromFile() throws IOException {
        Path path = Path.of("src/main/resources/files/xml/dealers.xml");
        return Files.readString(path);
    }

    @Override
    public String importDealers() throws IOException, JAXBException {
        DealerImportDto dealerImportDto = xmlParser.fromFile(readDealersFromFile(), DealerImportDto.class);

        StringBuilder sb = new StringBuilder();

        for (DealerDto importDto : dealerImportDto.getDealers()) {
            Dealer createdDealer = create(importDto);

            if (createdDealer == null) {
                sb.append(String.format("Invalid dealer%n"));
            } else {
                sb.append(String.format("Successfully imported dealer %s %s%n", createdDealer.getFirstName(), createdDealer.getLastName()));
            }
        }

        return sb.toString();
    }

    private Dealer create(DealerDto importDto) {
        if (!validator.isValid(importDto)) {
            return null;
        }

        try {
            Dealer dealer = modelMapper.map(importDto, Dealer.class);

            Long offeringCarId = importDto.getOfferingsCar();

            if (offeringCarId != null) {
                Car car = carService.getReferenceById(offeringCarId);
                dealer.setOfferingCar(car);
            }
            repository.save(dealer);
            return dealer;
        } catch (Exception e) {
            return null;
        }
    }
}

