package uprajneniq.Upr_01;

import java.util.Scanner;

public class DepositCalculator_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        double depSum = Double.parseDouble(scanner.nextLine());
        int month = Integer.parseInt(scanner.nextLine());
        double yearly = Double.parseDouble(scanner.nextLine());

        //Пресмятаме печалбата за месец
        double sum = depSum + month *((depSum * (yearly / 100)/ 12));

        System.out.println(sum);
    }
}
