package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.CardSuit_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Card Suits: ");

        for (Suits suits : Suits.values()) {
            System.out.println("Ordinal value: " + suits.ordinal() + "; Name value: " + suits);
        }
    }
}
