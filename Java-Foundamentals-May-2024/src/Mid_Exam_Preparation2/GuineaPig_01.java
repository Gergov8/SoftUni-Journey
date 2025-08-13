package Mid_Exam_Preparation2;

import java.util.Scanner;

public class GuineaPig_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double foodForAMonth = Double.parseDouble(scanner.nextLine());
        double hayForAMonth = Double.parseDouble(scanner.nextLine());
        double coverForAMonth = Double.parseDouble(scanner.nextLine());
        double puppyWeight = Double.parseDouble(scanner.nextLine());

        for (int days = 1; days <= 30; days++) {
            foodForAMonth = foodForAMonth - 0.300;
            if (days % 2 == 0) {
                hayForAMonth = hayForAMonth - (foodForAMonth * 0.05);
            } if (days % 3 == 0) {
                coverForAMonth = coverForAMonth - (puppyWeight / 3);
            }
            if (foodForAMonth <= 0 || hayForAMonth <= 0 || coverForAMonth <= 0) {
                break;
            }
        }

        if (foodForAMonth < 0 || hayForAMonth < 0 || coverForAMonth < 0) {
            System.out.println("Merry must go to the pet store!");
        } else {
            System.out.printf("Everything is fine! Puppy is happy! Food: %.2f, Hay: %.2f, Cover: %.2f.", foodForAMonth, hayForAMonth, coverForAMonth);
        }
    }
}
