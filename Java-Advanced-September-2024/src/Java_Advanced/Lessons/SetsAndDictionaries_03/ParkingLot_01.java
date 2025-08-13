package NORMAL_ADVANCED.LESSONS.SetsAndDictionaries_03;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class ParkingLot_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        Set<String> carNumbersSet = new LinkedHashSet();

        while (!input.equals("END")) {

            String[] inputParts = input.split(", ");
            String commandType = inputParts[0];

            switch (commandType) {

                case "IN" :
                    String carNumbersIn = inputParts[1];
                    carNumbersSet.add(carNumbersIn);
                    break;
                case "OUT" :
                    String carNumbersOut = inputParts[1];
                    carNumbersSet.remove(carNumbersOut);
                    break;
            }

            input = scanner.nextLine();
        }

        if (carNumbersSet.isEmpty()) {
            System.out.println("Parking Lot is Empty");
        } else {
            for (String result : carNumbersSet) {
                System.out.println(result);
            }
        }
    }
}
