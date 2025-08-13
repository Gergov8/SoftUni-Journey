package Exercises.exercise_04;

import java.util.Scanner;

public class NxNMatrix_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        printNxNMatrix(n);
    }

    public static void printNxNMatrix(int n) {
        for (int rows = 1; rows <= n; rows++) {
            for (int columns = 1; columns <= n; columns++) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }
}
