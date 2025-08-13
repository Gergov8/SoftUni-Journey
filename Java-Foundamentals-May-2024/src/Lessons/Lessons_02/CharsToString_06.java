package Lessons.Lessons_02;

import java.util.Scanner;

public class CharsToString_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        char num1 = scanner.next().charAt(0);
        char num2 = scanner.next().charAt(0);
        char num3 = scanner.next().charAt(0);

        System.out.println(""+ num1 + num2 + num3);

    }
}
