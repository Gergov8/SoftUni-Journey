package NORMAL_ADVANCED.EXAM_PREPARATION_02;

import java.util.ArrayDeque;
import java.util.Scanner;

public class PiePursuit_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayDeque<Integer> consumerLimit = new ArrayDeque<>();

        fillQueue(consumerLimit, scanner);

        ArrayDeque<Integer> piePieces = new ArrayDeque<>();

        fillStack(piePieces, scanner);

        while (!consumerLimit.isEmpty() && !piePieces.isEmpty()) {

            int currentPie = piePieces.peek();
            int currentConsumer = consumerLimit.peek();

            if (currentConsumer > currentPie) {
                consumerLimit.poll();
                piePieces.pop();
                consumerLimit.offer(currentConsumer - currentPie);
            } else if (currentConsumer == currentPie) {
                consumerLimit.poll();
                piePieces.pop();
            } else if (currentPie > currentConsumer) {
                int num = consumerLimit.poll();
                int num1 = piePieces.pop();
                piePieces.push(num1 - num);

                if (piePieces.size() > 1) {
                    if (piePieces.peek() == 1) {
                        piePieces.pop();
                        int num2 = piePieces.pop();
                        piePieces.add(num2 + 1);
                    }
                }
            }
        }
        if (piePieces.isEmpty() && !consumerLimit.isEmpty()) {
            System.out.println("We will have to wait for more pies to be baked!");
            System.out.print("Contestants left: ");
            for (int contest : consumerLimit) {
                if (consumerLimit.size() == 1) {
                    System.out.printf("%d", contest);
                } else {
                    System.out.printf("%d, ", contest);
                }
                consumerLimit.poll();
            }

        } else if (piePieces.isEmpty() && consumerLimit.isEmpty()) {
            System.out.println("We have a champion!");
        } else if (!piePieces.isEmpty() && consumerLimit.isEmpty()) {
            System.out.println("Our contestants need to rest!");
            System.out.print("Pies left: ");
            for (int pies : piePieces) {
                if (piePieces.size() == 1) {
                    System.out.printf("%d", pies);
                } else {
                    System.out.printf("%d, ", pies);
                }
                piePieces.pop();
            }
        }
    }

    private static void fillStack(ArrayDeque<Integer> piePieces, Scanner scanner) {
        String input = scanner.nextLine();
        String[] inputParts = input.split(" ");
        for (int i = 0; i < inputParts.length; i++) {
            int pieces = Integer.parseInt(inputParts[i]);
            piePieces.push(pieces);
        }

    }

    private static void fillQueue(ArrayDeque<Integer> consumerLimit, Scanner scanner) {
        String input = scanner.nextLine();
        String[] inputParts = input.split(" ");
        for (int i = 0; i < inputParts.length; i++) {
            int limit = Integer.parseInt(inputParts[i]);
            consumerLimit.offer(limit);
        }
    }
}
