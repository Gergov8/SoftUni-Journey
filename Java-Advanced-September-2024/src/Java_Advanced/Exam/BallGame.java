package NORMAL_ADVANCED.EXAAAM;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Scanner;

public class BallGame {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> strengthStack = new ArrayDeque<>();
        fillStack(strengthStack, scanner);

        ArrayDeque<Integer> accuracyQueue = new ArrayDeque<>();
        fillQueue(accuracyQueue, scanner);

        int goalsScored = 0;
        while (!strengthStack.isEmpty() && !accuracyQueue.isEmpty()) {

            int currentStrength = strengthStack.peek();
            int currentAccuracy = accuracyQueue.peek();

            if (currentStrength + currentAccuracy == 100) {
                strengthStack.pop();
                accuracyQueue.poll();
                goalsScored++;
            } else if (currentStrength + currentAccuracy < 100) {
                if (currentStrength < currentAccuracy) {
                    strengthStack.pop();
                } else if (currentStrength > currentAccuracy) {
                    accuracyQueue.poll();
                } else if (currentStrength == currentAccuracy) {
                    int sumOfBoth = currentStrength + currentAccuracy;
                    strengthStack.pop();
                    strengthStack.push(sumOfBoth);
                    accuracyQueue.poll();
                }
            } else if (currentStrength + currentAccuracy > 100) {
                strengthStack.pop();
                strengthStack.push(currentStrength - 10);
                accuracyQueue.poll();
                accuracyQueue.offerLast(currentAccuracy);
            }
        }

        if (goalsScored == 3) {
            System.out.println("Paul scored a hat-trick!");
        } else if (goalsScored == 0) {
            System.out.println("Paul failed to score a single goal.");
        } else  if (goalsScored > 3) {
            System.out.println("Paul performed remarkably well!");
        } else if (goalsScored > 0 && goalsScored < 3) {
            System.out.println("Paul failed to make a hat-trick.");
        }

        if (goalsScored > 0) {
            System.out.printf("Goals scored: %d%n", goalsScored);
        }

        if (!strengthStack.isEmpty()) {
            System.out.print("Strength values left: ");
            printStackInReverse(strengthStack);
            }
        if (!accuracyQueue.isEmpty()) {
            System.out.print("Accuracy values left: ");
            printDeque(accuracyQueue);
        }

    }

    private static void printStackInReverse(ArrayDeque<Integer> strengthStack) {
        Integer[] reversedArray = new Integer[strengthStack.size()];
        int index = 0;

        while (!strengthStack.isEmpty()) {
            reversedArray[index++] = strengthStack.pop();
        }

        for (int i = reversedArray.length - 1; i >= 0; i--) {
            System.out.print(reversedArray[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }


    private static void printDeque(ArrayDeque<Integer> deque) {
        StringBuilder output = new StringBuilder();
        for (int value : deque) {
            output.append(value).append(", ");
        }
        // Remove the trailing comma and space
        if (output.length() > 0) {
            output.setLength(output.length() - 2);
        }
        System.out.println(output);
    }

    private static void fillQueue(ArrayDeque<Integer> accuracyQueue, Scanner scanner) {
        int[] accuracyArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < accuracyArray.length; i++) {
            accuracyQueue.offer(accuracyArray[i]);
        }
    }

    private static void fillStack(ArrayDeque<Integer> strengthStack, Scanner scanner) {
        int[] strengthArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < strengthArray.length; i++) {
            strengthStack.push(strengthArray[i]);
        }
    }
}
