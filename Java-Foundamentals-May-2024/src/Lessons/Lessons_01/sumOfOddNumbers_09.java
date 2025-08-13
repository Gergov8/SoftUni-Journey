package Lessons.Lessons_01;

import java.util.Scanner;

public class sumOfOddNumbers_09 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        int currentNum = 1;
        int sum = 0;
        for (int i = 1; i <= n; i++ ) {

            System.out.println(currentNum);
            sum += currentNum;
            currentNum += 2;
        }

        System.out.printf("Sum: %d", sum);
    }
}
