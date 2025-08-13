package dop.Dop_01;

import java.util.Scanner;
public class CircleAreaAndPerimeter_08 {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        double r = Double.parseDouble(scanner.nextLine());

        double C = 2 * Math.PI * r;
        double A = Math.PI * (r * r);

        System.out.printf("%.2f", A);
        System.out.printf("%n%.2f", C);

    }
}