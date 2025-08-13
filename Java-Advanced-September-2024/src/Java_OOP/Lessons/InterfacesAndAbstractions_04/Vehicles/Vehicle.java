package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.Vehicles;

public interface Vehicle {

        String drive(double distance);

        void refuel(double liters);

        default void setEmpty(boolean empty) {
            //TODO print Method not supported
        }
    }
