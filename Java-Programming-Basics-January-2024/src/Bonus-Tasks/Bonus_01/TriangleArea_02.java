package dop.Dop_01;

import java.util.Scanner;

public class TriangleArea_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        double a = Double.parseDouble(scanner.nextLine());
        double h = Double.parseDouble(scanner.nextLine());

        //Пресмятаме лицето на триъгълника чрез дадената формула
        double triangleArea = a * h / 2;

        System.out.printf("%.2f", triangleArea);
    }
}
