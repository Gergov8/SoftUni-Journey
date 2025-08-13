package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.CardsWithPower_03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CardsPower cardType = CardsPower.valueOf(scanner.nextLine());
        Suits cardSuit = Suits.valueOf(scanner.nextLine());

        int totalCardPower = cardType.getPower() + cardSuit.getSuitPower();

        System.out.println("Card name: " + cardType + " of " + cardSuit + "; Card power: " + totalCardPower);


    }
}
