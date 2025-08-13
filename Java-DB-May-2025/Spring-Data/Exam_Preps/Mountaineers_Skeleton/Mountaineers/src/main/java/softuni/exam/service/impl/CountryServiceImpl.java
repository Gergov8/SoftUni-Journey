package softuni.exam.service.impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.CountryDto;
import softuni.exam.models.entity.Country;
import softuni.exam.repository.CountryRepository;
import softuni.exam.service.CountryService;
import softuni.exam.util.ValidationUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class CountryServiceImpl implements CountryService {

    private final Gson gson;
    private final ValidationUtil validator;
    private final ModelMapper modelMapper;
    private CountryRepository repository;


    public CountryServiceImpl(CountryRepository repository, Gson gson, ValidationUtil validator, ModelMapper modelMapper) {
        this.repository = repository;
        this.gson = gson;
        this.validator = validator;
        this.modelMapper = modelMapper;
    }

    @Override
    public boolean areImported() {
        return repository.count() > 0;
    }

    @Override
    public String readCountriesFromFile() throws IOException {
        Path path = Paths.get("src/main/resources/files/json/countries.json");
        return Files.readString(path);
    }

    @Override
    public String importCountries() throws IOException {

        // 1. Parse Countries.json -> CountryDto[]
        CountryDto[] inputDtos = gson.fromJson(readCountriesFromFile(), CountryDto[].class);

        // 3.
        StringBuilder sb = new StringBuilder();

        // 2. Create a country for each input DTO (Keep track of the success)
        for (CountryDto inputDto : inputDtos) {
            Country createdCountry = create(inputDto);

            if (createdCountry == null) sb.append(String.format("Invalid country%n"));
            else sb.append(String.format("Successfully imported country %s - %s%n", createdCountry.getName(), createdCountry.getCapital()));
        }

        // 3. Prepare the output
        return sb.toString();
    }

    @Override
    public Country getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }

    private Country create(CountryDto inputDto) {
        if (!validator.isValid(inputDto) || repository.existsByName(inputDto.getName())) {
            return null;
        }

        try {

            Country country = modelMapper.map(inputDto, Country.class);
            repository.save(country);

            return country;

        } catch (Exception e) {

            return null;

        }
    }
}
