package softuni.exam.service.impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import softuni.exam.models.Car;
import softuni.exam.models.dto.CarImportDto;
import softuni.exam.repository.CarRepository;
import softuni.exam.repository.DealershipRepository;
import softuni.exam.service.CarService;
import softuni.exam.service.DealershipService;
import softuni.exam.util.ValidationUtilImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Collectors;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository repository;
    private final Gson gson;
    private final ValidationUtilImpl validator;
    private final ModelMapper modelMapper;
    private final DealershipService dealershipService;
    private final DealershipRepository dealershipRepository;


    public CarServiceImpl(CarRepository repository, Gson gson, ValidationUtilImpl validator, ModelMapper modelMapper, DealershipService dealershipService, DealershipRepository dealershipRepository) {
        this.repository = repository;
        this.gson = gson;
        this.validator = validator;
        this.modelMapper = modelMapper;
        this.dealershipService = dealershipService;
        this.dealershipRepository = dealershipRepository;
    }

    @Override
    public boolean areImported() {
        return this.repository.count() > 0;
    }

    @Override
    public String readCarsFileContent() throws IOException {
        Path path = Path.of("src/main/resources/files/json/cars.json");
        return Files.readString(path);
    }

    @Override
    public String importCars() throws IOException {
        StringBuilder sb = new StringBuilder();

        CarImportDto[] carImportDtos = gson.fromJson(readCarsFileContent(), CarImportDto[].class);

        for (CarImportDto dto : carImportDtos) {
            Car car = create(dto);

            if (car != null) {
                sb.append(String.format("Successfully imported car %s - %d km.",
                                car.getBrand(), car.getMileage()))
                        .append(System.lineSeparator());
            } else {
                sb.append("Invalid car").append(System.lineSeparator());
            }
        }

        return sb.toString().trim();
    }


    @Override
    public Car create(CarImportDto dto) {
        if (!validator.isValid(dto) || repository.existsByVin(dto.getVin())) {
            return null;
        }

        if (dealershipService.findById(dto.getDealership()).isEmpty()) {
            return null;
        }

        Car car = modelMapper.map(dto, Car.class);
        car.setDealership(dealershipRepository.findById(dto.getDealership()).get());

        return repository.save(car);
    }

    @Override
    public String exportCars() {
        return repository.findAll().stream()
                .filter(car -> car.getCarType().name().equals("COMBI") && car.getMileage() < 100000)
                .sorted(Comparator.comparing(Car::getMileage).reversed())
                .map(car -> String.format("Brand: %s\n" +
                                "   Mileage: %d km.\n" +
                                "   Model: %s\n" +
                                "   Dealership: %s",
                        car.getBrand(),
                        car.getMileage(),
                        car.getModel(),
                        car.getDealership().getName()))
                .collect(Collectors.joining("\n"));
    }

    @Override
    public Car getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }
}
