package NORMAL_ADVANCED.EXERCISES;

import java.util.ArrayDeque;
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        stack.push(8);
        stack.push(15);
        stack.push(14);
        stack.push(7);

        System.out.println(stack.peek());

        while (!stack.isEmpty()) {
            int element = stack.pop();
            System.out.println(element);
        }
    }
}
