package dop.Dop_01;

import java.util.Scanner;

public class TrapeziodArea_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        double b1 = Double.parseDouble(scanner.nextLine());
        double b2 = Double.parseDouble(scanner.nextLine());
        double h = Double.parseDouble(scanner.nextLine());

        //Пресмятаме лицето на трапеца чрез дадената формула
        double trapezoidArea = (b1 + b2) * h / 2;

        System.out.printf("%.2f", trapezoidArea);
    }
}
