package Mid_Exam_Preparation;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MovingTarget_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> targets = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());

        String command = scanner.nextLine();
        while (!command.equals("End")) {

            String[] commandParts = command.split(" ");
            String commandName = commandParts[0];
            int commandIndex = Integer.parseInt(commandParts[1]);

            switch (commandName) {
                case "Shoot":
                    int shootPower = Integer.parseInt(commandParts[2]);
                    if (commandIndex >= 0 && commandIndex < targets.size()) {
                        int resultOfShot = targets.get(commandIndex) - shootPower;
                        targets.set(commandIndex, resultOfShot);
                        if (resultOfShot <= 0) {
                            targets.remove(commandIndex);
                        }
                    } else {
                        break;
                    }
                    break;
                case "Add":
                    int addValue = Integer.parseInt(commandParts[2]);
                    if (commandIndex >= 0 && commandIndex < targets.size()) {
                        targets.add(commandIndex, addValue);
                    } else {
                        System.out.println("Invalid placement!");
                    }
                    break;
                case "Strike":
                    int strikeRadius = Integer.parseInt(commandParts[2]);
                    if (commandIndex - strikeRadius >= 0 && commandIndex + strikeRadius < targets.size()) {
                        targets.subList(commandIndex - strikeRadius, commandIndex + strikeRadius + 1).clear();
                    } else {
                        System.out.println("Strike missed!");
                        break;
                    }
                    break;
            }

            command = scanner.nextLine();
        }

        System.out.print(targets.toString().replace("[", "").replace("]", "").replaceAll(",", "|").replaceAll(" ", ""));
    }
}
