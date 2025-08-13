package dop.Dop_01;

import java.util.Scanner;

public class VegetableMarket_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        double N = Double.parseDouble(scanner.nextLine());
        double M = Double.parseDouble(scanner.nextLine());
        int kgN = Integer.parseInt(scanner.nextLine());
        int kgM = Integer.parseInt(scanner.nextLine());

        //Пресмятаме цената на зеленчуците
        double veggiesPrice = (N * kgN) / 1.94;
        double fruitsPrice = (M * kgM) / 1.94;
        double fullPrice = veggiesPrice + fruitsPrice;

        System.out.printf("%.2f", fullPrice);
    }
}
