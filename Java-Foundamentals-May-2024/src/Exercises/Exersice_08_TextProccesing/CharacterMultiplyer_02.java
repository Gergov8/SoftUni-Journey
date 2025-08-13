package Exercises.Exersice_08_TextProccesing;

import java.util.Scanner;

public class CharacterMultiplyer_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        String firstText = input.split(" ")[0];
        String secondText = input.split(" ")[1];

        sumOfBothTexts(firstText, secondText);
    }

    public static void sumOfBothTexts(String firstText, String secondText) {

        int minLength = Math.min(firstText.length(), secondText.length());

        int sum = 0;
        for (int i = 0; i <= minLength - 1; i++) {
            char firstChar = firstText.charAt(i);
            char secondChar = secondText.charAt(i);

            int multi = firstChar * secondChar;
            sum += multi;
        }

        if (firstText.length() == secondText.length()) {

        } else if (firstText.length() > secondText.length()) {
            for (int i = minLength; i <= firstText.length() - 1; i++) {
                sum += firstText.charAt(i);
            }
        } else if (secondText.length() > firstText.length()) {
            for (int i = minLength; i <= secondText.length() - 1; i++) {
                sum += secondText.charAt(i);
            }
        }

        System.out.println(sum);
    }
}
