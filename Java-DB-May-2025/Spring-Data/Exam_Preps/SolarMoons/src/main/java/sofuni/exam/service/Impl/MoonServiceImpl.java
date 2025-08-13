package sofuni.exam.service.Impl;

import jakarta.xml.bind.JAXBException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import sofuni.exam.models.dto.MoonDto;
import sofuni.exam.models.dto.MoonImportDto;
import sofuni.exam.models.entity.Discoverer;
import sofuni.exam.models.entity.Moon;
import sofuni.exam.models.entity.Planet;
import sofuni.exam.models.enums.Type;
import sofuni.exam.repository.MoonRepository;
import sofuni.exam.service.DiscovererService;
import sofuni.exam.service.MoonService;
import sofuni.exam.service.PlanetService;
import sofuni.exam.util.ValidationUtil;
import sofuni.exam.util.XmlParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;

@Service
public class MoonServiceImpl implements MoonService {

    private final XmlParser xmlParser;
    private final ValidationUtil validator;
    private final ModelMapper modelMapper;
    private final PlanetService planetService;
    private final DiscovererService discovererService;
    private MoonRepository repository;

    public MoonServiceImpl(MoonRepository repository, XmlParser xmlParser, ValidationUtil validator, ModelMapper modelMapper, PlanetService planetService, DiscovererService discovererService) {
        this.repository = repository;
        this.xmlParser = xmlParser;
        this.validator = validator;
        this.modelMapper = modelMapper;
        this.planetService = planetService;
        this.discovererService = discovererService;
    }

    @Override
    public boolean areImported() {
        return repository.count() > 0;
    }

    @Override
    public String readMoonsFileContent() throws IOException {
        Path path = Paths.get("src/main/resources/files/xml/moons.xml");
        return Files.readString(path);
    }

    @Override
    public String importMoons() throws IOException, JAXBException {

        // 1. Parse moons.xml -> MoonImportDto[]
        MoonImportDto importDto = xmlParser.fromXml(readMoonsFileContent(), MoonImportDto.class);

        //3.
        StringBuilder sb = new StringBuilder();

        // 2. Create a planet for each input DTO (Keep track of the success)
        for (MoonDto inputDto : importDto.getInput()) {
            Moon createdMoon = create(inputDto);

            if (createdMoon == null) sb.append(String.format("Invalid moon%n"));
            else sb.append(String.format("Successfully imported moon %s%n", createdMoon.getName()));
        }

        // 3. Prepare the output
        return sb.toString();
    }

    @Override
    public String exportMoons() {

        List<Moon> moons = repository.findExportable(Type.valueOf("GAS_GIANT"), 700.0, 2000.0);

        StringBuilder sb = new StringBuilder();
        for (Moon moon : moons) {

            String formattedRadius = String.format(Locale.US, "%.2f", moon.getRadius());
            Planet planet = moon.getPlanet();
            Discoverer discoverer = moon.getDiscoverer();

            sb.append(String.format("***Moon %s is a natural satellite of %s and has a radius of %s km.%n" +
                    "****Discovered by %s %s%n%n", moon.getName(), planet.getName(), formattedRadius, discoverer.getFirstName(), discoverer.getLastName()));

        }


        return sb.toString();
    }

    private Moon create(MoonDto inputDto) {
        if (!validator.isValid(inputDto)) return null;

        try {

            Moon moon = modelMapper.map(inputDto, Moon.class);

            Long planetId = inputDto.getPlanet();
            if (planetId != null) {
                Planet planet = planetService.getReferenceById(planetId);
                moon.setPlanet(planet);
            }

            Long discovererId = inputDto.getDiscoverer();
            if (discovererId != null) {
                Discoverer discoverer = discovererService.getReferenceById(discovererId);
                moon.setDiscoverer(discoverer);
            }

            repository.save(moon);

            return moon;

        } catch (Exception e) {

            return null;

        }
    }
}
