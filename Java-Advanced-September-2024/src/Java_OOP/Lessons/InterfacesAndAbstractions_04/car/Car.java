package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.car;

import java.io.Serializable;

public interface Car extends Serializable {
    Integer TIRES = 4;

    String getModel();

    String getColor();

    int getHorsePower();

    String countryProduced();
}
