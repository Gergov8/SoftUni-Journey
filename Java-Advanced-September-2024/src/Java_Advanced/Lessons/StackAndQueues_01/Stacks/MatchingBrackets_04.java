package NORMAL_ADVANCED.LESSONS.StackAndQueues_01.Stacks;

import java.util.ArrayDeque;
import java.util.Scanner;

public class MatchingBrackets_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        String input = scanner.nextLine();

        for (int i = 0; i < input.length(); i++) {
            char check = input.charAt(i);
            if (check == '(') {
                stack.push(i);
            } else if (check == ')') {
                int startIndex = stack.pop();
                String substring = input.substring(startIndex, i + 1);
                System.out.println(substring);
            }
        }
    }
}