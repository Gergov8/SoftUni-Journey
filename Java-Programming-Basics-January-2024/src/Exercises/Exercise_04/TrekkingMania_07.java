package uprajneniq.upr_04;

import java.util.Scanner;

public class TrekkingMania_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        int countP1 = 0;
        int countP2 = 0;
        int countP3 = 0;
        int countP4 = 0;
        int countP5 = 0;
        for (int i = 1; i <= n; i++) {
            int peopleCount = Integer.parseInt(scanner.nextLine());
           
            if (peopleCount <= 5) {
                countP1 = countP1 + peopleCount;
            } else if (peopleCount <= 12) {
                countP2 = countP2 + peopleCount;
            } else if (peopleCount <= 25) {
                countP3 = countP3 + peopleCount;
            } else if (peopleCount <= 40) {
                countP4 = countP4 + peopleCount;
            } else {
                countP5 = countP5 + peopleCount;
            }
        }
        int totalPeople = countP1 + countP2 + countP3 + countP4 + countP5;

        double p1Percent = (countP1 * 1.00 / totalPeople) * 100;
        double p2Percent = (countP2 * 1.00 / totalPeople) * 100;
        double p3Percent = (countP3 * 1.00 / totalPeople) * 100;
        double p4Percent = (countP4 * 1.00 / totalPeople) * 100;
        double p5Percent = (countP5 * 1.00 / totalPeople) * 100;

        System.out.printf("%.2f%%%n", p1Percent);
        System.out.printf("%.2f%%%n", p2Percent);
        System.out.printf("%.2f%%%n", p3Percent);
        System.out.printf("%.2f%%%n", p4Percent);
        System.out.printf("%.2f%%%n", p5Percent);
    }
}
