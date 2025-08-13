package Mid_Exam_Preparation2;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ShoppingList_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> shoppingList = Arrays.stream(scanner.nextLine().split("!"))
                .collect(Collectors.toList());

        String commands = scanner.nextLine();
        while (!commands.equals("Go Shopping!")) {

            String[] commandParts = commands.split(" ");
            String commandName = commandParts[0];
            String item = commandParts[1];

            switch (commandName) {
                case "Urgent":
                    if (shoppingList.contains(item)){
                        break;
                    }
                    shoppingList.add(0, item);
                    break;
                case "Unnecessary":
                    if (shoppingList.contains(item)) {
                        shoppingList.remove(item);
                    }
                    break;
                case "Correct":
                    String newItem = commandParts[2];
                    if (shoppingList.contains(item)) {
                        shoppingList.set(shoppingList.indexOf(item), newItem);
                    }
                    break;
                case "Rearrange":
                    if (shoppingList.contains(item)) {
                        shoppingList.remove(item);
                        shoppingList.add(item);
                    }
                    break;
            }
            commands = scanner.nextLine();
        }

        System.out.println(shoppingList.toString().replace("[", "").replace("]", ""));
    }
}
