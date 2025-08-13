package NORMAL_ADVANCED.LESSONS.DefiningClasses_06.CarInfo_01;

public class Car {
    // Полета - характеристика
    private String brand;
    private String model;
    private int horsePower;

    public Car(String brand, String model, int hp) {
    }

    public Car(String brand) {
    }

    // Методи - поведение
    public void drive() {
        System.out.println("Car is moving!");
    }
    public String getBrand() {
        return this.brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return this.model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getHorsePower() {
        return this.horsePower;
    }
    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }
    public String carInfo() {
        return String.format("The JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.car is: %s %s - %d HP.", this.brand, this.model, this.horsePower);
    }
}
