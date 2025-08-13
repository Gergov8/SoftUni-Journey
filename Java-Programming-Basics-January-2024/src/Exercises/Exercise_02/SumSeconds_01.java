package uprajneniq.Upr_02;

import java.util.Scanner;

public class SumSeconds_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int time = Integer.parseInt(scanner.nextLine());
        int time2 = Integer.parseInt(scanner.nextLine());
        int time3 = Integer.parseInt(scanner.nextLine());

        int TotalTime = time + time2 + time3;
        int minutes = TotalTime / 60;
        int seconds = TotalTime % 60;

        if(seconds < 10) {
            System.out.printf("%d:0%d", minutes, seconds);
        } else {
            System.out.printf("%d:%d", minutes, seconds);
        }

    }
}
