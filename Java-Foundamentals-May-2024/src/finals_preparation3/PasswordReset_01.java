package finals_preparation3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PasswordReset_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

       String initialPassword = scanner.nextLine();
       StringBuilder modifiedPassword = new StringBuilder();
       modifiedPassword.append(initialPassword);

        List<Character> chars = new ArrayList<>();
       String commands = scanner.nextLine();
        while(!commands.equals("Done")) {

            String[] commandParts = commands.split(" ");
            String typeCommand = commandParts[0];

            switch (typeCommand) {
                case "TakeOdd":

                    for (int i = 0; i <= modifiedPassword.length() - 1; i++) {

                        if (i % 2 != 0) {
                            chars.add(modifiedPassword.charAt(i));
                        }
                    }
                    modifiedPassword.delete(0, modifiedPassword.length());
                    String characters = chars.toString().replaceAll("]", "").replaceAll("\\[", "").replaceAll(",", "").replaceAll(" ", "");
                    modifiedPassword.append(characters);
                    System.out.println(modifiedPassword);
                    break;

                case "Cut":

                    int index = Integer.parseInt(commandParts[1]);
                    int length = Integer.parseInt(commandParts[2]);

                    modifiedPassword.delete(index, index + length);

                    System.out.println(modifiedPassword);

                    break;
                case "Substitute":

                    String substring = commandParts[1];
                    String substitute = commandParts[2];

                    if (modifiedPassword.toString().contains(substring)) {
                        String replacement = modifiedPassword.toString().replaceAll(substring, substitute);
                        modifiedPassword.delete(0, modifiedPassword.length());
                        modifiedPassword.append(replacement);
                        System.out.println(modifiedPassword);
                    } else {
                        System.out.println("Nothing to replace!");
                    }

                    break;
            }
            commands = scanner.nextLine();
            }


        System.out.printf("Your password is: %s", modifiedPassword);
        }


    }

