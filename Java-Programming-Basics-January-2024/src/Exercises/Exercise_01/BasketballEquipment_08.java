package uprajneniq.Upr_01;

import java.util.Scanner;

public class BasketballEquipment_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        double yearlyTax = Double.parseDouble(scanner.nextLine());

        //Пресмятаме цената за кецове, екип, топка и аксесоари
        double trainersPrice = yearlyTax - ((40.00 / 100) * yearlyTax);
        double clothingPrice = trainersPrice - ((20.00 / 100) * trainersPrice);
        double basketballPrice = 0.25 * clothingPrice;
        double acsesoriesPrice = 0.20 * basketballPrice;

        //Пресмятаме финалната цена
        double fullPrice = yearlyTax + trainersPrice + clothingPrice + basketballPrice + acsesoriesPrice;

        System.out.println(fullPrice);

    }
}
