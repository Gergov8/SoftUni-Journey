package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.CardRank_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Card Ranks: ");

        for (Ranks ranks : Ranks.values()) {
            System.out.println("Ordinal value: " + ranks.ordinal() + "; Name value: " + ranks);
        }
    }
}
