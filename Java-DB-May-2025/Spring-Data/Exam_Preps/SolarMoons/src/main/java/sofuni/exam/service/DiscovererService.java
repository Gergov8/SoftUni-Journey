package sofuni.exam.service;

import org.springframework.stereotype.Service;
import sofuni.exam.models.entity.Discoverer;
import sofuni.exam.models.entity.Planet;

import java.io.IOException;

@Service
public interface DiscovererService {

    boolean areImported();

    String readDiscovererFileContent() throws IOException;

    String importDiscoverers() throws IOException;

    Discoverer getReferenceById(Long id);
}
