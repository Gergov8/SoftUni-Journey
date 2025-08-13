package NORMAL_ADVANCED.LESSONS.StackAndQueues_01.Stacks;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Scanner;

public class SimpleCalculator_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<String> stack = new ArrayDeque<>();

        String input = scanner.nextLine();

        String[] tokens = input.split(" ");

        /*for (int i = 0; i <= tokens.length; i++) {
            stack.push(tokens[i]);
        }*/
        
        Collections.addAll(stack, tokens);

        while (stack.size() > 1) {
            int num1 = Integer.parseInt(stack.pop());
            String iterator = stack.pop();
            int num2 = Integer.parseInt(stack.pop());

            int result = 0;
            if (iterator.equals("+")) {

                result = num1 + num2;

            } else {

                result = num1 - num2;

            }

            stack.push(String.valueOf(result));
        }
        System.out.println(stack.peek());
    }
}
