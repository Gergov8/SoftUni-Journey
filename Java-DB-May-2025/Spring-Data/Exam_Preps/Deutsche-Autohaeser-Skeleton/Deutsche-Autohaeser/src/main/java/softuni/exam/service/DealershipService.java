package softuni.exam.service;



import softuni.exam.models.Dealership;

import java.io.IOException;
import java.util.Optional;

public interface DealershipService {

    boolean areImported();

    String readDealershipsFromFile() throws IOException;

	String importDealerships() throws IOException;

    Dealership getReferenceById(Long id);

    CharSequence findById(Long dealership);
}
