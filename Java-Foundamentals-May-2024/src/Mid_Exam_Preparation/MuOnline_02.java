package Mid_Exam_Preparation;

import java.util.Arrays;
import java.util.Scanner;

public class MuOnline_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int health = 100;
        int initialBitcoins = 0;
        String[] rooms = scanner.nextLine().split("\\|");

        for (int i = 0; i < rooms.length; i++) {
            String[] currentRoom = rooms[i].split(" ");


            String commandOrMonster = currentRoom[0];
            int damageOBitcoin = Integer.parseInt(currentRoom[1]);

            if (commandOrMonster.equals("potion")) {
                health += damageOBitcoin;
                if (health > 100) {
                    System.out.printf("You healed for %d hp.%n", 100 - (health - damageOBitcoin));
                    health = 100;
                }else {
                    System.out.printf("You healed for %d hp.%n", damageOBitcoin);
                }
                System.out.printf("Current health: %d hp.%n", health);
            } else if (commandOrMonster.equals("chest")) {
                initialBitcoins += damageOBitcoin;
                System.out.printf("You found %d bitcoins.%n", damageOBitcoin);
            } else {
                health = health - damageOBitcoin;

                if (health > 0) {
                    System.out.printf("You slayed %s.%n", commandOrMonster);
                } else if (health <= 0) {
                    System.out.printf("You died! Killed by %s.%n", commandOrMonster);
                    System.out.printf("Best room: %d%n", i + 1);
                    System. exit(0);
                }
            }
        }
        System.out.printf("You've made it!%n");
        System.out.printf("Bitcoins: %d%n", initialBitcoins);
        System.out.printf("Health: %d%n", health);
    }
}
