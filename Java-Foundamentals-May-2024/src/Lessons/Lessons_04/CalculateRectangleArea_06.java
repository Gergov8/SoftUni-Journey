package Lessons.Lessons_04;

import java.util.Scanner;

public class CalculateRectangleArea_06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a = Integer.parseInt(scanner.nextLine());
        double b = Integer.parseInt(scanner.nextLine());
        double area = rectangleArea(a, b);
        System.out.println((int)area);
    }

    public static double rectangleArea (double a, double b) {
        return a * b;
    }
}
