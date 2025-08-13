package uprajneniq.Upr_02;

import java.util.Scanner;

public class LunchBreak_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String ST = scanner.nextLine();
        int lentOfEp = Integer.parseInt(scanner.nextLine());
        int lentOfLunchBreak = Integer.parseInt(scanner.nextLine());

        double timeForEat = lentOfLunchBreak / 8.0;
        double timeForRelax = lentOfLunchBreak / 4.0;

        double leftTime = lentOfLunchBreak - (timeForEat + timeForRelax);

        double diff = Math.ceil(Math.abs(leftTime - lentOfEp));

        if(lentOfEp <= leftTime) {
            System.out.printf("You have enough time to watch %s and left with %.0f minutes free time.", ST, diff);
        } else {
            System.out.printf("You don't have enough time to watch %s, you need %.0f more minutes.", ST, diff);
        }


    }
}
