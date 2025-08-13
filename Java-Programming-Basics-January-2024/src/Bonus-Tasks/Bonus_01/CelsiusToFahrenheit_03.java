package dop.Dop_01;

import java.util.Scanner;

public class CelsiusToFahrenheit_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        double C = Double.parseDouble(scanner.nextLine());

        //Песмятаме температурата във фаренхайт
        double F = C * 9/5 + 32;

        System.out.printf("%.2f", F);
    }
}
