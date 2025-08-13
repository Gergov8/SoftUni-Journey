package sofuni.exam.service;

import jakarta.xml.bind.JAXBException;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public interface MoonService {

    boolean areImported();

    String readMoonsFileContent() throws IOException;

    String importMoons() throws IOException, JAXBException;

    String exportMoons();

}
