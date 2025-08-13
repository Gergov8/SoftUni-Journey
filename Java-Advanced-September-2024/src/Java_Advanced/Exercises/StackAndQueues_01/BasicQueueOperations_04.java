package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import java.util.stream.Stream;

public class BasicQueueOperations_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> queue = new ArrayDeque<>();

        String input = scanner.nextLine();
        String[] inputParts = input.split(" ");
        
        int n = Integer.parseInt(inputParts[0]);
        int s = Integer.parseInt(inputParts[1]);
        int x = Integer.parseInt(inputParts[2]);

        Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .forEach(queue::offer);

        for (int i = 1; i <= s; i++) {
            queue.poll();
        }
        
        if (queue.contains(x)) {
            System.out.println("true");
        } else if (!queue.contains(x) && !queue.isEmpty()) {
            System.out.println(Collections.min(queue));
        } else if (queue.isEmpty()) {
            System.out.println(0);
        }
    }
}
