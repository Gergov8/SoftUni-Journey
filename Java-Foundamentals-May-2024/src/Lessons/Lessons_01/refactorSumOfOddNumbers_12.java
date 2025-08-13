package Lessons.Lessons_01;

import java.util.Scanner;

public class refactorSumOfOddNumbers_12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        int sum = 0;

        for (int i = 0; i <= n - 1; i++) {

            System.out.println(2 * i + 1);

            sum += 2 * i + 1;

        }

        System.out.printf("Sum: %d%n", sum);
    }
}
