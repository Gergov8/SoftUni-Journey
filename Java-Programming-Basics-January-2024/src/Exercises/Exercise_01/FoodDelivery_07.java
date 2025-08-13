package uprajneniq.Upr_01;

import java.util.Scanner;

public class FoodDelivery_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        int chicken = Integer.parseInt(scanner.nextLine());
        int fish = Integer.parseInt(scanner.nextLine());
        int veggie = Integer.parseInt(scanner.nextLine());

        //Пресмятаме цената на всяко меню
        double priceForChicken = chicken * 10.35;
        double priceForFish = fish * 12.40;
        double priceForVeggie = veggie * 8.15;

        //Пресмятаме сумата с десерт и доставка
        double sumForMenus = priceForChicken + priceForFish + priceForVeggie;
        double sumForDesert = (20.00 / 100) * sumForMenus;
        double SumForAll = sumForDesert + sumForMenus + 2.50;

        System.out.println(SumForAll);


    }
}
