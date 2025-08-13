package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Scanner;

public class MaximumElement_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        int countCommands = Integer.parseInt(scanner.nextLine());


        for (int i = 0; i < countCommands; i++) {

            String commands = scanner.nextLine();
            String[] commandParts = commands.split(" ");
            String commandType = commandParts[0];

            switch (commandType) {
                case "1" :
                   int elementToPush = Integer.parseInt(commandParts[1]);
                   stack.push(elementToPush);
                    break;
                case "2" :
                    stack.pop();
                    break;
                case "3" :
                    System.out.println(Collections.max(stack));
                    break;
            }
        }
    }
}
