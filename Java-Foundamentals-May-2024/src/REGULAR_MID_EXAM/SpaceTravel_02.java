package REGULAR_MID_EXAM;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SpaceTravel_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] commands = scanner.nextLine().split("\\|");
        int fuel = Integer.parseInt(scanner.nextLine());
        int ammo = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < commands.length; i++) {

            String[] currentRoute = commands[i].split(" ");

            String enemyTravelRepairOrTitan = currentRoute[0];

            if (enemyTravelRepairOrTitan.equals("Travel")) {
                int lightYears = Integer.parseInt(currentRoute[1]);
                fuel = fuel - lightYears;
                
                if (fuel >= 0) {
                    System.out.printf("The spaceship travelled %d light-years.%n", lightYears);
                } else if (fuel < 0) {
                    System.out.printf("Mission failed.");
                    break;
                }
            } else if (enemyTravelRepairOrTitan.equals("Enemy")) {
                int enemyArmor = Integer.parseInt(currentRoute[1]);

                if (ammo >= enemyArmor) {
                    ammo = ammo - enemyArmor;
                    System.out.printf("An enemy with %d armour is defeated.%n", enemyArmor);
                } else if (ammo < enemyArmor && fuel >= enemyArmor * 2) {
                    fuel = fuel - (enemyArmor * 2);
                    System.out.printf("An enemy with %d armour is outmaneuvered.%n", enemyArmor);
                } else {
                    System.out.println("Mission failed.");
                    break;
                }
            }
            if (enemyTravelRepairOrTitan.equals("Repair")) {
                int fuelAdded = Integer.parseInt(currentRoute[1]);
                int ammoAdded = fuelAdded * 2;
                fuel = fuelAdded + fuel;
                ammo = ammoAdded + ammo;
                System.out.printf("Ammunitions added: %d.%n", ammoAdded);
                System.out.printf("Fuel added: %d.%n", fuelAdded);
            }
            if (enemyTravelRepairOrTitan.equals("Titan")) {
                System.out.println("You have reached Titan, all passengers are safe.");
                break;
            }
        }

    }
}
