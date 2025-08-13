package softuni.exam.service.impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import softuni.exam.models.Dealership;
import softuni.exam.models.dto.DealershipDto;
import softuni.exam.repository.DealerRepository;
import softuni.exam.repository.DealershipRepository;
import softuni.exam.service.DealershipService;
import softuni.exam.util.ValidationUtilImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public abstract class DealershipServiceImpl implements DealershipService {

    private final DealershipRepository repository;
    private final Gson gson;
    private final ValidationUtilImpl validator;
    private final ModelMapper modelMapper;

    public DealershipServiceImpl(DealershipRepository repository, Gson gson, ValidationUtilImpl validator, ModelMapper modelMapper) {
        this.repository = repository;
        this.gson = gson;
        this.validator = validator;
        this.modelMapper = modelMapper;
    }

    @Override
    public boolean areImported() {
        return this.repository.count() > 0;
    }

    @Override
    public String readDealershipsFromFile() throws IOException {
        Path path = Path.of("src/main/resources/files/json/dealerships.json");
        return Files.readString(path);
    }

    @Override
    public String importDealerships() throws IOException {
        DealershipDto[] inputDtos = gson.fromJson(readDealershipsFromFile(), DealershipDto[].class);

        StringBuilder sb = new StringBuilder();

        for (DealershipDto dealershipDto : inputDtos) {
            Dealership createdDealership = create(dealershipDto);

            if (createdDealership == null) {
                sb.append(String.format("Invalid dealership%n"));
            } else {
                sb.append(String.format("Successfully imported dealership %s%n", createdDealership.getName()));
            }
        }

        return sb.toString();
    }

    @Override
    public Dealership getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }

    private Dealership create(DealershipDto dto) {
        if (!validator.isValid(dto)) {
            return null;
        }

        try {
            Dealership dealership = modelMapper.map(dto, Dealership.class);
            repository.save(dealership);
            return dealership;
        } catch (Exception e) {
            return null;
        }
    }
}
