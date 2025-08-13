package NORMAL_ADVANCED.EXAM_PREPARATION_03;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Scanner;

public class OffroadChallenge_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> fuelStack = new ArrayDeque<>();
        fillStack(scanner, fuelStack);

        ArrayDeque<Integer> fuelQueue = new ArrayDeque<>();
        fillQueue1(scanner, fuelQueue);

        ArrayDeque<Integer> neededFuelQueue = new ArrayDeque<>();
        fillQueue2(scanner, neededFuelQueue);


        int altitudes = 0;
        boolean hasFailed = false;
        while (!fuelStack.isEmpty() && !fuelQueue.isEmpty() && !neededFuelQueue.isEmpty()) {

            int fuelInCar = fuelStack.peek() - fuelQueue.peek();
            if (fuelInCar < neededFuelQueue.peek()) {
                System.out.println("John did not reach: Altitude " + (altitudes + 1));
                hasFailed = true;
                break;
            } else if (fuelInCar >= neededFuelQueue.peek()) {
                altitudes++;
                System.out.println("John has reached: Altitude " + altitudes);
                fuelQueue.poll();
                fuelStack.pop();
                neededFuelQueue.poll();
            }
        }
        if (hasFailed && altitudes > 0) {
            int alt = 0;
            System.out.println("John failed to reach the top.");
            System.out.print("Reached altitudes: ");
            for (int i = 1; i <= altitudes; i++) {
                System.out.printf("Altitude %d", i);
                if (altitudes - i != 0) {
                    System.out.printf(", ");
                }
            }
        } else if (hasFailed && altitudes == 0) {
            System.out.println("John failed to reach the top. John didn't reach any altitude.");
        } else if (!hasFailed) {
            System.out.println("John has reached all the altitudes and managed to reach the top!");
        }
    }

    private static void fillQueue2(Scanner scanner, ArrayDeque<Integer> neededFuelQueue) {
        int[] inputArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        for (int i = 0; i < inputArray.length; i++) {
            neededFuelQueue.offer(inputArray[i]);
        }
    }

    private static void fillQueue1(Scanner scanner, ArrayDeque<Integer> fuelQueue) {
        int[] inputArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < inputArray.length; i++) {
            fuelQueue.offer(inputArray[i]);
        }
    }

    private static void fillStack(Scanner scanner, ArrayDeque<Integer> fuelStack) {
        int[] inputArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < inputArray.length; i++) {
            fuelStack.push(inputArray[i]);
        }
    }
}
