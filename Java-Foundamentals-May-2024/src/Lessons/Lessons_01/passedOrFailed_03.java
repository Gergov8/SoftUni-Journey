package Lessons.Lessons_01;

import java.util.Scanner;

public class passedOrFailed_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float grade = Float.parseFloat(scanner.nextLine());

        if (grade >= 3.00) {
            System.out.println("Passed!");
        } else {
            System.out.println("Failed!");
        }
    }
}
