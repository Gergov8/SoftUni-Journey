package softuni.exam.service.impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.MountainDto;
import softuni.exam.models.entity.Country;
import softuni.exam.models.entity.Mountain;
import softuni.exam.repository.MountainRepository;
import softuni.exam.service.CountryService;
import softuni.exam.service.MountainService;
import softuni.exam.util.ValidationUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class MountainServiceImpl implements MountainService {

    private final Gson gson;
    private final ValidationUtil validator;
    private final ModelMapper modelMapper;
    private final CountryService countryService;
    private MountainRepository repository;


    public MountainServiceImpl(MountainRepository repository, Gson gson, ValidationUtil validator, ModelMapper modelMapper, CountryService countryService) {
        this.repository = repository;
        this.gson = gson;
        this.validator = validator;
        this.modelMapper = modelMapper;
        this.countryService = countryService;
    }

    @Override
    public boolean areImported() {
        return repository.count() > 0;
    }

    @Override
    public String readMountainsFileContent() throws IOException {
        Path path = Paths.get("src/main/resources/files/json/mountains.json");
        return Files.readString(path);
    }

    @Override
    public String importMountains() throws IOException {

        // 1. Parse mountains.json -> MountainDto[]
        MountainDto[] inputDtos = gson.fromJson(readMountainsFileContent(), MountainDto[].class);

        // 3.
        StringBuilder sb = new StringBuilder();
        // 2. Create a mountain for each input DTO (Keep track of the success)
        for (MountainDto inputDto : inputDtos) {
            Mountain createdMountain = create(inputDto);

            if (createdMountain == null) sb.append(String.format("Invalid mountain%n"));
            else sb.append(String.format("Successfully imported mountain %s%n", createdMountain.getName()));
        }

        // 3. Prepare the output
        return sb.toString();
    }

    @Override
    public String exportMountains() {

        List<Mountain> mountains = repository.findExportable(true, 3000);

        StringBuilder sb = new StringBuilder();
        for (Mountain mountain : mountains) {

            Country country = mountain.getCountry();

            sb.append(String.format("Mountain: %s" +
                    "%n" +
                    "   *Located in: %s" +
                    "%n" +
                    "   **Elevation: %d%n", mountain.getName(), country.getName(), mountain.getElevation()));
        }

        return sb.toString();
    }

    @Override
    public Mountain getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }

    private Mountain create(MountainDto inputDto) {
        if (!validator.isValid(inputDto) || repository.existsByName(inputDto.getName())) {
            return null;
        }

        try {

            Mountain mountain = modelMapper.map(inputDto, Mountain.class);

            Long countryId = inputDto.getCountry();
            if (countryId != null) {
                Country country = countryService.getReferenceById(countryId);
                mountain.setCountry(country);
            }

            repository.save(mountain);

            return mountain;

        } catch (Exception e) {

            return null;

        }
    }
}
