package Lessons.Lessons_01;

import java.util.Scanner;

public class evenNumber_11 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());

        while (number % 2 == 1) {

            System.out.println("Please write an even number.");
            number = Math.abs(Integer.parseInt(scanner.nextLine()));
        }

        System.out.print("The number is: ");
        System.out.print(Math.abs(number));

    }
}
