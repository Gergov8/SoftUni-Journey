package Lessons.Lessons_01;

import java.util.Scanner;

public class passed_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float grade = Float.parseFloat(scanner.nextLine());

        if (grade >= 3.00) {
            System.out.println("Passed!");
        }
    }
}
