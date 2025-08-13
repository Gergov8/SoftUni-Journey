package uprajneniq.upr_04;

import java.util.Scanner;

public class Histogram_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        //Променливи за броя на числата във всеки диапазон

        int countP1 = 0;
        int countP2 = 0;
        int countP3 = 0;
        int countP4 = 0;
        int countP5 = 0;

        //Правим цикъл
        for (int i = 1; i <= n; i++) {

           //числата въведени от потребителя
            int number = Integer.parseInt(scanner.nextLine());

            //Проверяваме коя категория попада в текущото число и съответно увелиаваме броя на числата в категорията

            if(number <= 199) {
                countP1++;
            } else if (number <= 399) {
                countP2++;
            } else if (number <= 599) {
                countP3++;
            } else if (number <= 799) {
                countP4++;
            } else {
                countP5++;
            }
        }

        double p1Percent = (countP1 * 1.00 / n) * 100;
        double p2Percent = (countP2 * 1.00 / n) * 100;
        double p3Percent = (countP3 * 1.00 / n) * 100;
        double p4Percent = (countP4 * 1.00 / n) * 100;
        double p5Percent = (countP5 * 1.00 / n) * 100;

        System.out.printf("%.2f%%%n", p1Percent);
        System.out.printf("%.2f%%%n", p2Percent);
        System.out.printf("%.2f%%%n", p3Percent);
        System.out.printf("%.2f%%%n", p4Percent);
        System.out.printf("%.2f%%%n", p5Percent);
    }
}
