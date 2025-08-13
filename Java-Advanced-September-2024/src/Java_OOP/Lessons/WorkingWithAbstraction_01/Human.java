package JAVA_OOP.LESSONS.WorkingWithAbstraction_01;

public class Human {

    private City city;
    private Month monthOfBirth;

    public Human(City city) {
        this.city = city;
    }

    // Вложен клас
    private static class City {

    }
}
