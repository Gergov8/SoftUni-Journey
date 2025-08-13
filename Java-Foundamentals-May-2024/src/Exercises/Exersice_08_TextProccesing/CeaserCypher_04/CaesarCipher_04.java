package Exercises.Exersice_08_TextProccesing.CeaserCypher_04;

import java.util.Scanner;

public class CaesarCipher_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        for (int i = 0; i <= input.length() - 1; i++) {

            char currentChar = input.charAt(i);

            char newChar = (char) (currentChar + 3);

            System.out.print(newChar);
        }
    }
}
