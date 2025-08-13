package NORMAL_ADVANCED.LESSONS.StackAndQueues_01.Queues;

import java.util.ArrayDeque;
import java.util.Scanner;

public class PrinterQueue_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<String> queue = new ArrayDeque<>();

        String input = scanner.nextLine();
        while (!input.equals("print")) {

            if (input.equals("cancel")) {

                if (queue.size() >= 1) {
                    String removed = queue.poll();
                    System.out.println("Canceled " + removed);
                } else {
                    System.out.println("Printer is on standby");
                }
            } else {
                queue.offer(input);
            }
            input = scanner.nextLine();
        }
        while (queue.size() >= 1) {
            System.out.println(queue.peek());
            queue.poll();
        }
    }
}
