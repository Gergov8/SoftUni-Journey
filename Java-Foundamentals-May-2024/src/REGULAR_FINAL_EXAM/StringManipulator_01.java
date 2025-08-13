package REGULAR_FINAL_EXAM;

import java.util.Scanner;

public class StringManipulator_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();
        StringBuilder modifiedText = new StringBuilder();
        modifiedText.append(text);

        String commands = scanner.nextLine();
        while (!commands.equals("End")) {
            String[] commandParts = commands.split(" ");
            String commandName = commandParts[0];

            switch (commandName) {
                case "Translate" :
                    String charToReplace = commandParts[1];
                    String replacement = commandParts[2];

                    if (modifiedText.toString().contains(charToReplace)) {
                        String translatedText = modifiedText.toString().replaceAll(charToReplace, replacement);
                        modifiedText.delete(0, modifiedText.length());
                        modifiedText.append(translatedText);
                        System.out.println(modifiedText);
                    } else {
                        System.out.println(modifiedText);
                    }
                    break;
                case  "Includes" :
                    String substring = commandParts[1];
                    if (modifiedText.toString().contains(substring)) {
                        System.out.println("True");
                    } else {
                        System.out.println("False");
                    }
                    break;
                case  "Start" :
                    String substring1 = commandParts[1];
                    int substringLength = substring1.length();
                    if (modifiedText.substring(0, substringLength).contains(substring1)) {
                        System.out.println("True");
                    } else {
                        System.out.println("False");
                    }
                    break;
                case  "Lowercase" :
                    String lower = modifiedText.toString().toLowerCase();
                    modifiedText.delete(0, modifiedText.length());
                    modifiedText.append(lower);
                    System.out.println(modifiedText);
                    break;
                case  "FindIndex" :
                    String character = commandParts[1];
                    System.out.println(modifiedText.lastIndexOf(character));
                    break;
                case "Remove" :
                    int startIndex = Integer.parseInt(commandParts[1]);
                    int count = Integer.parseInt(commandParts[2]);
                    modifiedText.delete(startIndex, startIndex + count);
                    System.out.println(modifiedText);
                    break;
            }
            commands = scanner.nextLine();
        }
    }
}
