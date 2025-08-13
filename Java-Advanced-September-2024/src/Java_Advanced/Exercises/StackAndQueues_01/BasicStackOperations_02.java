package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class BasicStackOperations_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        String input = scanner.nextLine();
        String[] inputParts = input.split(" ");
        int n = Integer.parseInt(inputParts[0]);
        int s = Integer.parseInt(inputParts[1]);
        int x = Integer.parseInt(inputParts[2]);

        Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .forEach(stack::push);

        for (int i = 1; i <= s; i++) {
            stack.pop();
        }

        if (stack.contains(x)) {
            System.out.println("true");
        } else if (!stack.contains(x) && !stack.isEmpty()){
            System.out.println(Collections.min(stack));
        } else if (stack.isEmpty()) {
            System.out.println(0);
        }

    }
}
