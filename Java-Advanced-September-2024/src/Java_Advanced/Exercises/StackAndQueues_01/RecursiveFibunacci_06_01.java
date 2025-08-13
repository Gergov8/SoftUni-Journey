package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.util.ArrayDeque;
import java.util.Scanner;

public class RecursiveFibunacci_06_01 {
    public static void main(String[] args) {

        Scanner scanner =new Scanner(System.in);

        ArrayDeque<Long> stack = new ArrayDeque<>();

        int n = Integer.parseInt(scanner.nextLine());
        stack.push(0L);
        stack.push(1L);

        if (n < 2) {
            System.out.println(1);
            return;
        }
        for (int i = 0; i < n; i++) {
            //n - 1
            long num1 = stack.pop();
            //n - 2
            long num2 = stack.pop();

            //Push num 1 back to the stack
            stack.push(num1);
            //Calculate num2
            stack.push(num1 + num2);
        }
        System.out.println(stack.pop());
    }
}
