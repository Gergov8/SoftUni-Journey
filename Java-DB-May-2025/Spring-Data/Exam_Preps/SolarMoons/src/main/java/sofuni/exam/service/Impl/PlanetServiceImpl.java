package sofuni.exam.service.Impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import sofuni.exam.models.dto.PlanetDto;
import sofuni.exam.models.entity.Planet;
import sofuni.exam.repository.PlanetRepository;
import sofuni.exam.service.PlanetService;
import sofuni.exam.util.ValidationUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class PlanetServiceImpl implements PlanetService {

    private final PlanetRepository repository;
    private final Gson gson;
    private final ModelMapper modelMapper;
    private final ValidationUtil validator;


    public PlanetServiceImpl(PlanetRepository repository, Gson gson, ModelMapper modelMapper, ValidationUtil validator) {
        this.repository = repository;
        this.gson = gson;
        this.modelMapper = modelMapper;
        this.validator = validator;
    }

    @Override
    public boolean areImported() {
        return repository.count() > 0;
    }

    @Override
    public String readPlanetsFileContent() throws IOException {
        Path path = Paths.get("src/main/resources/files/json/planets.json");
        return Files.readString(path);
    }

    @Override
    public String importPlanets() throws IOException {
        // 1. Parse planets.json -> PlanetDto[]
        PlanetDto[] inputDtos = gson.fromJson(readPlanetsFileContent(), PlanetDto[].class);

        //3.
        StringBuilder sb = new StringBuilder();

        // 2. Create a planet for each input DTO (Keep track of the success)
        for (PlanetDto inputDto : inputDtos) {
            Planet createdPlanet = create(inputDto);

            if (createdPlanet == null) sb.append(String.format("Invalid planet%n"));
            else sb.append(String.format("Successfully imported planet %s%n", createdPlanet.getName()));
        }

        // 3. Prepare the output
        return sb.toString();
    }

    @Override
    public Planet getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }

    private Planet create(PlanetDto inputDto) {
        if (!validator.isValid(inputDto)) {
            return null;
        }

        try {

            Planet planet = modelMapper.map(inputDto, Planet.class);
            repository.save(planet);

            return planet;

        } catch (Exception e) {

            return null;

        }
    }
}
