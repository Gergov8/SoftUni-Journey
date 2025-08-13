package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.util.ArrayDeque;
import java.util.Scanner;

public class SimpleTextEditor_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<String> queue = new ArrayDeque<>();
        ArrayDeque<String> commandTypeStack = new ArrayDeque<>();
        ArrayDeque<String> commandInput = new ArrayDeque<>();

        int commandsCount = Integer.parseInt(scanner.nextLine());
        for (int i = 1; i <= commandsCount; i++) {
            String commands = scanner.nextLine();
            String[] commandParts = commands.split(" ");
            String commandType = commandParts[0];

            if (commandType.equals("1") || commandType.equals("2")) {
                commandTypeStack.push(commandType);
                commandInput.push(commandParts[1]);
            }
            switch (commandType) {

                case "1" :
                    String textToAppend = commandParts[1];
                    for (int j = 0; j <= textToAppend.length() - 1; j++) {
                        char symbol = textToAppend.charAt(j);
                        queue.offer(String.valueOf(symbol));
                    }
                    break;
                case "2" :
                    int countOfPolls = Integer.parseInt(commandParts[1]);
                    for (int j = 1; j <= countOfPolls; j++) {
                        queue.pollLast();
                    }
                    break;
                case "3" :
                    int indexOfReturnElement = Integer.parseInt(commandParts[1]);
                    ArrayDeque<String> offerAgain = new ArrayDeque<>();
                    if (indexOfReturnElement > 1) {
                        for (int j = 1; j <= indexOfReturnElement - 1; j++) {
                            String polledFromQueue = queue.poll();
                            offerAgain.offer(polledFromQueue);
                        }
                        System.out.println(queue.peek());
                        for (int j = 0; j <= offerAgain.size(); j++) {
                            queue.offerFirst(offerAgain.poll());
                        }
                    } else {
                        System.out.println(queue.peek());
                    }
                    break;
                case "4" :
                    String typeOfCommandToUndo = commandTypeStack.pop();
                    if (typeOfCommandToUndo.equals("1")) {
                        String textToDelete = commandInput.pop();
                        for (int j = 0; j <= textToDelete.length() - 1; j++) {
                            queue.pollLast();
                        }
                    } else if (typeOfCommandToUndo.equals("2")) {
                        int characterToEraseCount = Integer.parseInt(commandInput.pop());
                        for (int j = 0; j <= characterToEraseCount - 1; j++) {
                            char symbol = commandInput.peek().charAt(j);
                            queue.offer(String.valueOf(symbol));
                        }
                        commandInput.pop();
                    }
                    break;
            }
        }

    }
}
