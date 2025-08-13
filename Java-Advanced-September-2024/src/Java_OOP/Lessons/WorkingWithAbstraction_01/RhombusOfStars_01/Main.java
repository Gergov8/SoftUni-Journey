package JAVA_OOP.LESSONS.WorkingWithAbstraction_01.RhombusOfStars_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Размер на ромба
        int size = Integer.parseInt(scanner.nextLine());

        printRhombusOfStars(size);
    }

    private static void printRhombusOfStars(int size) {

        if (size == 1) {
            System.out.println("*");
            return;
        }

        for (int row = 1; row <= size; row++) {
            printRowOfCols(row, size);
        }

        for (int row = size - 1; row >= 1; row--) {
            printRowOfCols(row, size);
        }
    }

    private static void  printRowOfCols(int row, int size) {

        int countOfWitheSpace = size - row;

        for (int i = 0; i < countOfWitheSpace; i++) {
            System.out.print(" ");
        }

        for (int col = 1; col <= row; col++) {
            System.out.print("* ");
        }
        System.out.println();
    }


}
