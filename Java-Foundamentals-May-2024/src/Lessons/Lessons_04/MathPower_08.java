package Lessons.Lessons_04;

import java.util.Scanner;

public class MathPower_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());
        int power = Integer.parseInt(scanner.nextLine());
        int result = 0;
        numToPower(number, power, result);
    }

    public static void numToPower(int number, int power, int result) {
        result = 0;
        for (int i = 1; i <= power - 1; i++) {
            if (i == 1) {
                result += number * number;
            } else {
                result = result * number;
            }
        }
        if (power == 1) {
            result = number;
        } else if (power == 0) {
            result = 1;
        }
        System.out.println(result);
    }
}
