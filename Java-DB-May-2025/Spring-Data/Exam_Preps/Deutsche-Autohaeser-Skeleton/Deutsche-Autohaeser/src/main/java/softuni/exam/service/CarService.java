package softuni.exam.service;


import softuni.exam.models.Car;
import softuni.exam.models.dto.CarImportDto;

import java.io.IOException;
import java.util.List;

public interface CarService {

    boolean areImported();

    String readCarsFileContent() throws IOException;
	
	String importCars() throws IOException;

    Car create(CarImportDto dto);

    String exportCars();

    Car getReferenceById(Long id);

}
