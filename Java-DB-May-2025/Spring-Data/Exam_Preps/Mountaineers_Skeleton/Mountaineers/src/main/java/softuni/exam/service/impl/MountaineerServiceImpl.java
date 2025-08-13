package softuni.exam.service.impl;

import jakarta.xml.bind.JAXBException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.MountaineerDto;
import softuni.exam.models.dto.MountaineerImportDto;
import softuni.exam.models.entity.Mountain;
import softuni.exam.models.entity.Mountaineers;
import softuni.exam.repository.MountaineerRepository;
import softuni.exam.service.MountainService;
import softuni.exam.service.MountaineerService;
import softuni.exam.util.ValidationUtil;
import softuni.exam.util.XmlParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class MountaineerServiceImpl implements MountaineerService {

    private final XmlParser xmlParser;
    private final ValidationUtil validator;
    private final ModelMapper modelMapper;
    private final MountainService mountainService;
    private MountaineerRepository repository;


    public MountaineerServiceImpl(MountaineerRepository repository, XmlParser xmlParser, ValidationUtil validator, ModelMapper modelMapper, MountainService mountainService) {
        this.repository = repository;
        this.xmlParser = xmlParser;
        this.validator = validator;
        this.modelMapper = modelMapper;
        this.mountainService = mountainService;
    }

    @Override
    public boolean areImported() {
        return repository.count() > 0;
    }

    @Override
    public String readMountaineersFromFile() throws IOException {
        Path path = Paths.get("src/main/resources/files/xml/mountaineers.xml");
        return Files.readString(path);
    }

    @Override
    public String importMountaineers() throws IOException, JAXBException {

        // 1. Parse mountaineers.xml -> MountaineerDto[]
        MountaineerImportDto importDto = xmlParser.fromXml(readMountaineersFromFile(), MountaineerImportDto.class);

        // 3.
        StringBuilder sb = new StringBuilder();

        // 2. Create a mountaineer for each input DTO (Keep track of the success)
        for (MountaineerDto inputDto : importDto.getInput()) {
            Mountaineers createdMountaineer = create(inputDto);

            if (createdMountaineer == null) sb.append(String.format("Invalid mountaineer%n"));
            else sb.append(String.format("Successfully imported mountaineer %s %s%n", createdMountaineer.getFirstName(), createdMountaineer.getLastName()));
        }
        // 3. Prepare the output

        return sb.toString();
    }

    private Mountaineers create(MountaineerDto inputDto) {
        if (!validator.isValid(inputDto) || repository.existsByFirstNameAndLastName(inputDto.getFirstName(), inputDto.getLastName())) {
            return null;
        }

        try {

            Mountaineers mountaineers = modelMapper.map(inputDto, Mountaineers.class);

            Long mountainId = inputDto.getClimbingMountain();
            if (mountainId != null) {
                Mountain mountain = mountainService.getReferenceById(mountainId);
                mountaineers.setClimbingMountain(mountain);
            }

            repository.save(mountaineers);

            return mountaineers;

        } catch (Exception e) {
            return null;
        }
    }
}
