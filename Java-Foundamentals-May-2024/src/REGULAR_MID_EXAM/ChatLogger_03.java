package REGULAR_MID_EXAM;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatLogger_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> chatHistory = new ArrayList<>();
        String commands = scanner.nextLine();
        while (!commands.equals("end")) {
            String[] commandParts = commands.split(" ");
            String commandName = commandParts[0];
            String commandMessage = commandParts[1];

            switch (commandName) {

                case "Chat":
                    chatHistory.add(commandMessage);
                    break;
                case "Delete":
                    if (chatHistory.contains(commandMessage)) {
                        chatHistory.remove(commandMessage);
                    }
                    break;
                case "Edit":
                    String editedMessage = commandParts[2];
                    if (chatHistory.contains(commandMessage)) {
                        chatHistory.set(chatHistory.indexOf(commandMessage), editedMessage);
                    }
                    break;
                case "Pin":
                    if (chatHistory.contains(commandMessage)) {
                        chatHistory.remove(commandMessage);
                        chatHistory.add(commandMessage);
                    }
                    break;
                case "Spam":
                    for (int i = 1; i < commandParts.length; i++) {
                        chatHistory.add(commandParts[i]);
                    }
                    break;
            }


            commands = scanner.nextLine();
        }

        for (String result:chatHistory) {
            System.out.println(result);
        }
    }
}
