package softuni.exam.service;

import org.springframework.stereotype.Service;
import softuni.exam.models.entity.Country;

import java.io.IOException;

@Service
public interface CountryService {

    boolean areImported();

    String readCountriesFromFile() throws IOException;

    String importCountries() throws IOException;

    Country getReferenceById(Long id);
}
