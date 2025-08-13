package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.BorderControl_05;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        List<String> ids = new ArrayList<>();

        while (!input.equals("End")) {

            String[] inputParts = input.split(" ");
            if (inputParts.length == 2) {
                Robot robot = new Robot(inputParts[0], inputParts[1]);
                ids.add(inputParts[1]);
            } else if (inputParts.length == 3) {
                Citizen citizen = new Citizen(inputParts[0], Integer.parseInt(inputParts[1]), inputParts[2]);
                ids.add(inputParts[2]);
            }
            input = scanner.nextLine();
        }
        String fakeNum = scanner.nextLine();

        for (String id : ids) {
            if (id.contains(fakeNum)) {
                System.out.println(id);
            }
        }

    }
}
