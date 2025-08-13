package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.JediGalaxy_05;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

            int[] dimensions = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int x = dimensions[0];
            int y = dimensions[1];

            int[][] matrix = new int[x][y];

            fillMatrix(matrix, x, y);

            long sum = 0;
            String command = scanner.nextLine();
            while (!command.equals("Let the Force be with you")) {

                int[] peterCoordinates = Arrays.stream(command.split(" ")).mapToInt(Integer::parseInt).toArray();
                int[] evil = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
                int xEvil = evil[0];
                int yEvil = evil[1];

                evilDiagonalMovement(matrix, yEvil, xEvil);

                int xPete = peterCoordinates[0];
                int yPete = peterCoordinates[1];

                sum = peterDiagonalMovement(matrix, xPete, yPete, sum);

                command = scanner.nextLine();
            }

        System.out.println(sum);


    }

    private static long peterDiagonalMovement(int[][] matrix, int xPete, int yPete, long sum) {

        while (xPete >= 0 && yPete < matrix[1].length) {

            if (xPete >= 0 && xPete < matrix.length && yPete >= 0 && yPete < matrix[0].length) {

                sum += matrix[xPete][yPete];

            }

            yPete++;
            xPete--;
        }

        return sum;
    }

    private static void evilDiagonalMovement(int[][] matrix,int yEvil, int xEvil) {

        while (xEvil >= 0 && yEvil >= 0) {

            if (xEvil >= 0 && xEvil < matrix.length && yEvil >= 0 && yEvil < matrix[0].length) {
                matrix[xEvil] [yEvil] = 0;
            }

            xEvil--;
            yEvil--;
        }

    }

    private static void fillMatrix(int[][] matrix, int x, int y) {

        int value = 0;
        for (int i = 0; i < x; i++)
        {
            for (int j = 0; j < y; j++)
            {
                matrix[i][j] = value++;
            }
        }
    }
}
