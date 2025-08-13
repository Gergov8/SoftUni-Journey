package NORMAL_ADVANCED.LESSONS.StackAndQueues_01.Queues;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Scanner;

public class HotPotato_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<String> queue = new ArrayDeque<>();

        String participants = scanner.nextLine();
        String[] namesOfThem = participants.split(" ");

        int n = Integer.parseInt(scanner.nextLine());

        Collections.addAll(queue, namesOfThem);

        int rotations = 0;
        while (queue.size() > 1) {

            String firstKid = queue.poll();

            rotations++;

            if (rotations % n == 0) {

                System.out.println("Removed " + firstKid);
            } else {
                queue.offer(firstKid);
            }
        }
        System.out.println("Last is " + queue.peek());
    }
}
