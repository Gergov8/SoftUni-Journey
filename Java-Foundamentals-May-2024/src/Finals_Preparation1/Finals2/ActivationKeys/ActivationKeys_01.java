package Finals_Preparation1.Finals2.ActivationKeys;

import java.util.Scanner;

public class ActivationKeys_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String activationLink = scanner.nextLine();

        StringBuilder aL = new StringBuilder();

        aL.append(activationLink);

        String commands = scanner.nextLine();

        while(!commands.equals("Generate")) {

            String[] commandParts = commands.split(">>>");
            String commandType = commandParts[0];

            switch (commandType) {

                case "Contains" :
                    String substring = commandParts[1];
                    if ((aL.toString().contains(substring))) {
                        System.out.printf("%s contains %s", activationLink, substring);
                    } else {
                        System.out.println("Substring not found!");
                    }
                    break;
                case  "Flip" :
                    String upperOrLower = commandParts[1];
                    int startIndex = Integer.parseInt(commandParts[2]);
                    int endIndex = Integer.parseInt(commandParts[3]);
                    if (upperOrLower.equals("Lower")) {
                       String textToModify = aL.substring(startIndex, endIndex).toLowerCase();
                       aL.replace(startIndex, endIndex, textToModify);
                    } else {
                        String textToModify1 = aL.substring(startIndex, endIndex).toUpperCase();
                        aL.replace(startIndex, endIndex, textToModify1);
                    }
                    System.out.println(aL);
                    break;
                case  "Slice" :
                    int startIndex1 = Integer.parseInt(commandParts[1]);
                    int endIndex1 = Integer.parseInt(commandParts[2]);
                    aL.replace(startIndex1, endIndex1, "");
                    System.out.println(aL);
                    break;
            }

            commands = scanner.nextLine();
        }

        System.out.printf("Your activation key is: %s", aL);
    }
}
