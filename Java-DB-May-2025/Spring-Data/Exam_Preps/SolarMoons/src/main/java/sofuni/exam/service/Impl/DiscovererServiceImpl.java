package sofuni.exam.service.Impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import sofuni.exam.models.dto.DiscovererDto;
import sofuni.exam.models.entity.Discoverer;
import sofuni.exam.repository.DiscovererRepository;
import sofuni.exam.service.DiscovererService;
import sofuni.exam.util.ValidationUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class DiscovererServiceImpl implements DiscovererService {

    private final Gson gson;
    private final ValidationUtil validator;
    private final ModelMapper modelMapper;
    private DiscovererRepository repository;

    public DiscovererServiceImpl(DiscovererRepository repository, Gson gson, ValidationUtil validator, ModelMapper modelMapper) {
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
    public String readDiscovererFileContent() throws IOException {
        Path path = Paths.get("src/main/resources/files/json/discoverers.json");
        return Files.readString(path);
    }

    @Override
    public String importDiscoverers() throws IOException {

        // 1. Parse discoverers.json -> DiscovererDto[]
        DiscovererDto[] inputDtos = gson.fromJson(readDiscovererFileContent(), DiscovererDto[].class);

        //3.
        StringBuilder sb = new StringBuilder();

        // 2. Create a planet for each input DTO (Keep track of the success)
        for (DiscovererDto inputDto : inputDtos) {
            Discoverer createdDiscoverer = create(inputDto);

            if (createdDiscoverer == null) sb.append(String.format("Invalid discoverer%n"));
            else sb.append(String.format("Successfully imported discoverer %s %s%n", createdDiscoverer.getFirstName(), createdDiscoverer.getLastName()));
        }

        // 3. Prepare the output
        return sb.toString();
    }

    @Override
    public Discoverer getReferenceById(Long id) {
        return repository.getReferenceById(String.valueOf(id));
    }

    private Discoverer create(DiscovererDto inputDto) {
        if (!validator.isValid(inputDto) || repository.existsByFirstNameAndLastName(inputDto.getFirstName(), inputDto.getLastName())) {
            return null;
        }

        try {

            Discoverer discoverer = modelMapper.map(inputDto, Discoverer.class);
            repository.save(discoverer);

            return discoverer;

        } catch (Exception e) {

            return null;

        }
    }
}
