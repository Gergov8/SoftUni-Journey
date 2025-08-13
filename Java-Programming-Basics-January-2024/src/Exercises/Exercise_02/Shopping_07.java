package uprajneniq.Upr_02;

import java.util.Scanner;

public class Shopping_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double budget = Double.parseDouble(scanner.nextLine());
        int gpuCount = Integer.parseInt(scanner.nextLine());
        int cpuCount = Integer.parseInt(scanner.nextLine());
        int ramCount = Integer.parseInt(scanner.nextLine());

        double gpuPrice = gpuCount * 250.0;
        double cpuPrice = (gpuPrice * 0.35) * cpuCount;
        double ramPrice = (gpuPrice * 0.1) * ramCount;

        double totalPrice = gpuPrice + cpuPrice + ramPrice;


        if(gpuCount > cpuCount) {
           totalPrice = totalPrice - (totalPrice * 0.15);
        }


        double diff = Math.abs(totalPrice - budget);


        if(budget >= totalPrice) {
            System.out.printf("You have %.2f leva left!", diff);
        } else {
            System.out.printf("Not enough money! You need %.2f leva more!", diff);
        }
    }
}
