package Exercises.exercise_04;

import java.util.Scanner;

public class CharactersInRange_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        char symbol1 = scanner.next().charAt(0);
        char symbol2 = scanner.next().charAt(0);

        printBetween(symbol1, symbol2);
    }

    public static void printBetween(char symbol1, char symbol2) {
        if (symbol1 < symbol2) {
            for (int i = symbol1 + 1; i < symbol2; i++) {
                System.out.print((char) i + " ");
            }
        } else if (symbol2 < symbol1) {
            for (int i = symbol2 + 1; i < symbol1; i++) {
                System.out.print((char) i + " ");
            }
        }
    }
}
