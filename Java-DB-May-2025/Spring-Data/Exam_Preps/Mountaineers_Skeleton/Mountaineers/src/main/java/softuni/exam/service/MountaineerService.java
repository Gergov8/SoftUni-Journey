package softuni.exam.service;

import jakarta.xml.bind.JAXBException;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public interface MountaineerService {

    boolean areImported();

    String readMountaineersFromFile() throws IOException;

	String importMountaineers() throws IOException, JAXBException;


}
