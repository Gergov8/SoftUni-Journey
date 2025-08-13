package uprajneniq.Upr_01;

import java.util.Scanner;

public class SuppliesForSchool_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //прочитаме входните данни
        double pen = Double.parseDouble(scanner.nextLine());
        double mark = Double.parseDouble(scanner.nextLine());
        double liter = Double.parseDouble(scanner.nextLine());
        double precent = Double.parseDouble(scanner.nextLine());

        //Пресмятаме за химикали, маркери и препарат
        double price = pen * 5.80 + mark * 7.20 + liter * 1.20;
        double Fprice = price - ((precent / 100) * price);

        System.out.println(Fprice);

    }
}
