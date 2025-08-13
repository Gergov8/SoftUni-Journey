package Finals_Preparation1;

import java.util.*;

public class ThePianist_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        Map<String, List<String>> data = new LinkedHashMap<>();


        for (int i = 1; i <= n ; i++) {

            //прочитаме текущо произведение
            String[] currentInput = scanner.nextLine().split("\\|");

            //вземаме всички елементи от масива
            String currentPiece = currentInput[0];
            String currentComposer = currentInput[1];
            String currentKey = currentInput[2];

            List<String> currentCK = new ArrayList<>();

            currentCK.add(currentComposer);
            currentCK.add(currentKey);

            data.put(currentPiece, currentCK);
        }


        String commands = scanner.nextLine();
        while (!commands.equals("Stop")) {

            String[] commandParts = commands.split("\\|");
            String commandType = commandParts[0];

            switch (commandType) {

                case "Add" :
                    List<String> currentListToAdd = new ArrayList<>();
                    String newPiece = commandParts[1];
                    String newComposer = commandParts[2];
                    String newKey = commandParts[3];
                    String newSong = commandParts[1] + "|" + commandParts[2] + "|" + commandParts[3];

                    if (data.containsKey(newPiece)) {
                        System.out.printf("%s is already in the collection!%n", newPiece);
                    } else {
                        currentListToAdd.add(newComposer);
                        currentListToAdd.add(newKey);
                        data.put(newPiece, currentListToAdd);
                        System.out.printf("%s by %s in %s added to the collection!%n", newPiece, newComposer, newKey);
                    }
                    break;
                case "Remove" :
                    String newPart = commandParts[1];
                    if (data.containsKey(newPart)){
                        data.remove(newPart);
                        System.out.printf("Successfully removed %s!%n", newPart);
                    } else {
                        System.out.printf("Invalid operation! %s does not exist in the collection.%n", newPart);
                    }
                    break;
                case "ChangeKey" :
                    String newPart2 = commandParts[1];
                    String newKey2 = commandParts[2];
                    if (data.containsKey(newPart2)) {
                        data.get(newPart2).set(1, newKey2);
                        System.out.printf("Changed the key of %s to %s!%n", newPart2, newKey2);
                    } else {
                        System.out.printf("Invalid operation! %s does not exist in the collection.%n", newPart2);
                    }
                    break;
            }

            commands = scanner.nextLine();
        }

        data.entrySet()
                .forEach(entry -> System.out.printf("%s -> Composer: %s, Key: %s%n", entry.getKey(), entry.getValue().get(0), entry.getValue().get(1)));
    }
}
