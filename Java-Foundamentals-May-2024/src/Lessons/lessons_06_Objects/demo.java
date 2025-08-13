package Lessons.lessons_06_Objects;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class demo {



    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        Car Golf = new Car("Volkswagen Golf II", 180, "Dark Blue");
        Car Passat = new Car("Volkswagen Passat", 80, "Black");
        Car M3 = new Car("BMW M3", 260, "Orange");

        List<Car> garage = new ArrayList<>();

        garage.add(Golf);
        garage.add(Passat);
        garage.add(M3);


        System.out.println(Golf.getBrand());
        M3.setColor("Green");
        System.out.println(M3.getBrand());
        System.out.println(M3.getHp());
        System.out.println(M3.getColor());
        Golf.startEngine();
    }
}
