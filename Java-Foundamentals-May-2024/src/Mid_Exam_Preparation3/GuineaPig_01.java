package Mid_Exam_Preparation3;

import java.util.Scanner;

public class GuineaPig_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double food = Double.parseDouble(scanner.nextLine());
        double hay = Double.parseDouble(scanner.nextLine());
        double cover = Double.parseDouble(scanner.nextLine());
        double weight = Double.parseDouble(scanner.nextLine());

        int days = 0;
        while (food > 0 && hay > 0 && cover > 0) {
            days++;

            if (days > 30) {
                break;
            }
            food = food - 0.300;

            if (days % 2 == 0) {
                hay = hay - (0.05 * food);
            }
            if (days % 3 == 0) {
                cover = cover - (weight / 3);
            }

        }
        if (food > 0 && hay > 0 && cover > 0) {
            System.out.printf("Everything is fine! Puppy is happy! Food: %.2f, Hay: %.2f, Cover: %.2f.", food, hay, cover);
        } else {
            System.out.println("Merry must go to the pet store!");
        }
    }
}
