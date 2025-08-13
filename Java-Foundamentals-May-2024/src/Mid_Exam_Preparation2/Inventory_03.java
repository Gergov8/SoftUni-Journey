package Mid_Exam_Preparation2;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Inventory_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> initialItems = Arrays.stream(scanner.nextLine().split(", "))
                .collect(Collectors.toList());

        String commands = scanner.nextLine();
        while (!commands.equals("Craft!")) {

            String[] commandParts = commands.split(" - ");
            String commandName = commandParts[0];
            String item = commandParts[1];

            switch (commandName) {

                case "Collect":
                    if (initialItems.contains(item)) {
                        break;
                    }else {
                        initialItems.add(item);
                    }
                    break;
                case "Drop":
                    if (initialItems.contains(item)) {
                        initialItems.remove(item);
                    }
                    break;
                case "Combine Items":
                    String[] combining = item.split(":");
                    String newItem = combining[1];
                    String oldItem = combining[0];
                    if (initialItems.contains(oldItem)) {
                        initialItems.add(initialItems.indexOf(oldItem) + 1, newItem);
                    }

                    break;
                case "Renew":
                    if (initialItems.contains(item)) {
                        initialItems.remove(item);
                        initialItems.add(item);
                    }
                    break;
            }

            commands = scanner.nextLine();
        }
        System.out.println(initialItems.toString()
                .replace("[", "")
                .replace("]", ""));
    }
}
