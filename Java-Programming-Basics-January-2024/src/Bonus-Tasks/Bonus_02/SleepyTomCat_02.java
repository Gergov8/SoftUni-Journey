package dop.Dop_02;

import java.util.Scanner;

public class SleepyTomCat_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int holiday = Integer.parseInt(scanner.nextLine());
        int daysInYear = 365;
        int daysToNotPlay = daysInYear - holiday;
        int totalPlaytime = daysToNotPlay * 63 + holiday * 127;
        int norm = 30000;

        int diff = Math.abs(norm - totalPlaytime);
        double H = Math.floor(diff / 60.00);
        double M = diff % 60.00;

        if (totalPlaytime > norm) {
            System.out.println("Tom will run away");
            System.out.printf("%.0f hours and %.0f minutes more for play", H, M);
        } else {
            System.out.println("Tom sleeps well");
            System.out.printf("%.0f hours and %.0f minutes less for play", H, M);
        }
    }
}
