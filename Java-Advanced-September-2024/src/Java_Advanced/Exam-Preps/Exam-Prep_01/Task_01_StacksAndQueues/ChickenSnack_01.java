package NORMAL_ADVANCED.EXAM_PREPARATION_01.Task_01_StacksAndQueues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Scanner;

public class ChickenSnack_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> change = new ArrayDeque<>();

        fillStack(change, scanner);

        ArrayDeque<Integer> price = new ArrayDeque<>();

        fillQueue(price, scanner);


        int foodsEaten = 0;
        while (!change.isEmpty() && !price.isEmpty()) {

            int priceOfFood = price.peek();
            int changeAvailable = change.peek();

            if (priceOfFood == changeAvailable) {
                price.poll();
                change.pop();
                foodsEaten++;
            } else if (changeAvailable > priceOfFood){
                int changeLeft = changeAvailable - priceOfFood;
                price.poll();
                change.pop();
                int changesToCombine = change.pop();
                change.push(changesToCombine + changeLeft);
                foodsEaten++;
            } else if (priceOfFood > changeAvailable) {
                change.pop();
                price.poll();
            }

        }
        if (foodsEaten >= 4) {
            System.out.printf("Gluttony of the day! Henry ate %d foods.", foodsEaten);
        } else if (foodsEaten == 0) {
            System.out.println("Henry remained hungry. He will try next weekend again.");
        } else {
            if (foodsEaten > 1) {
                System.out.printf("Henry ate: %d foods.", foodsEaten);
            } else if (foodsEaten == 1) {
                System.out.printf("Henry ate: %d food.", foodsEaten);
            }
        }

    }

    private static void fillQueue(ArrayDeque<Integer> price, Scanner scanner) {
        int[] priceArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < priceArray.length; i++) {
            price.offer(priceArray[i]);
        }

    }

    private static void fillStack(ArrayDeque<Integer> change, Scanner scanner) {
        int[] changeArray = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < changeArray.length; i++) {
            change.push(changeArray[i]);
        }
    }
}
