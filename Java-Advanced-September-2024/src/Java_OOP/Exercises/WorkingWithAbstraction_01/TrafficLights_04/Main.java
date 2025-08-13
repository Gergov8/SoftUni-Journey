package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.TrafficLights_04;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Lights[] lights = Arrays.stream(scanner.nextLine().split("\\s+"))
                .map(Lights::valueOf)
                .toArray(Lights[]::new);

        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            Lights.updateLight(lights);
            Lights.printLight(lights);
        }
    }
}