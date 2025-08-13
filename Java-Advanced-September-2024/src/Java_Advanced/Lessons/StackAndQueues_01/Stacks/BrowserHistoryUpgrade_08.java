package NORMAL_ADVANCED.LESSONS.StackAndQueues_01.Stacks;

import java.util.ArrayDeque;
import java.util.Scanner;

public class BrowserHistoryUpgrade_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<String> stack = new ArrayDeque<>();
        ArrayDeque<String> forwardPages = new ArrayDeque<>();

        String input = scanner.nextLine();
        String removedForward = "";
        while (!input.equals("Home")) {

            if (input.equals("back")) {
                if (stack.size() > 1) {
                    forwardPages.addFirst(stack.peek());
                    removedForward = stack.pop();
                    System.out.println(stack.peek());
                } else {
                    System.out.println("no previous URLs");
                }
            } else if (input.equals("forward")) {
                if (!forwardPages.isEmpty()) {
                    System.out.println(forwardPages.peek());
                    stack.push(forwardPages.pop());
                } else {
                    System.out.println("no next URLs");
                }
            } else {
                stack.push(input);
                System.out.println(input);
                forwardPages.clear();
            }
            input = scanner.nextLine();
        }
    }
}
