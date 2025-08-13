package uprajneniq.Upr_02;

import java.util.Scanner;

public class TimePlus15Minutes_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int hour = Integer.parseInt(scanner.nextLine());
        int min = Integer.parseInt(scanner.nextLine());

        int PlusMin = 15;
        int TotalMin = min + PlusMin;

        if(hour > 23){
            System.out.println("Error");
        } if(min > 59) {
            System.out.println("Error");
        }

        if(TotalMin > 59) {
            hour = hour + 1;
            TotalMin = TotalMin - 60;
        }


        if(hour <= 23) {
            System.out.printf("%d", hour);
        } else if((hour + 1) >= 24) {
            hour = hour - 24;
            System.out.printf("%d", hour);
        }
        if(TotalMin < 10) {
            System.out.printf(":0%d", TotalMin);
        } else if(TotalMin >= 10) {
            System.out.printf(":%d", TotalMin);
        }

    }
}
