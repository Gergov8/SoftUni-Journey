package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class ReverseNumbersWithAStack_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .forEach(stack::push);

        while (!stack.isEmpty()) {
            int element = stack.pop();
            System.out.print(element + " ");
        }
    }
}
