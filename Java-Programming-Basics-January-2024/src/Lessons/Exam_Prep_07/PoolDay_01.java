package uroci.TestPodgotovka_urok_07;

import java.util.Scanner;

public class PoolDay_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countPeople = Integer.parseInt(scanner.nextLine());
        double taxEntry = Double.parseDouble(scanner.nextLine());
        double taxOneSit = Double.parseDouble(scanner.nextLine());
        double taxOneUmbrella = Double.parseDouble(scanner.nextLine());

        double totalEntry = countPeople * taxEntry;
        double totalSits = Math.ceil((countPeople * 0.75)) * taxOneSit;
        double totalUmbrellas = Math.ceil((countPeople * 0.5)) * taxOneUmbrella;

        double totalPriceWin = totalEntry + totalSits + totalUmbrellas;

        System.out.printf("%.2f lv.", totalPriceWin);
    }
}
