package Lessons.Lessons_01;

import java.util.Scanner;

public class timeAfter30Minutes_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int hours = Integer.parseInt(scanner.nextLine());
        int minutes = Integer.parseInt(scanner.nextLine());

        int time = minutes + 30;

        if (time >= 60) {
            hours++;
            time -= 60;
        }
        if (hours > 23) {
            hours = 0;
        }

        if (time <= 9) {
            System.out.printf("%d:%02d", hours, time);
        } else {
            System.out.printf("%d:%d", hours, time);
        }
    }
}
