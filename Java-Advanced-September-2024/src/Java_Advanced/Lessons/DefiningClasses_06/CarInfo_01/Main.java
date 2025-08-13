package NORMAL_ADVANCED.LESSONS.DefiningClasses_06.CarInfo_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= n; i++) {

            String[] tokens = scanner.nextLine().split(" ");
            String brand = tokens[0];
            String model = tokens[1];
            int hp = Integer.parseInt(tokens[2]);

            Car car = new Car(brand);
            car.setBrand(brand);
            car.setModel(model);
            car.setHorsePower(hp);

            System.out.println(car.carInfo());
        }

    }
}
