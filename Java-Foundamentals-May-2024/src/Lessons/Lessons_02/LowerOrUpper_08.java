package Lessons.Lessons_02;

import java.util.Scanner;

public class LowerOrUpper_08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char num1 = scanner.next().charAt(0);

        String num = "" + num1;
        if (num.equals(num.toLowerCase())) {
            System.out.println("lower-case");
        } else {
            System.out.println("upper-case");
        }
    }
}
