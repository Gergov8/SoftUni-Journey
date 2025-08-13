package Exercises.exercise_04;

import java.util.Scanner;

public class MiddleCharacters_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String word = scanner.nextLine();

        printWordMiddle(word);
    }

    public static void printWordMiddle(String word) {
        int length = word.length();

        if (length % 2 != 0) {

            int positionMiddle = length / 2;

            System.out.println(word.charAt(positionMiddle));
        } else if (length % 2 == 0) {

            int posOfSecond = length / 2;
            int posOfFirst = posOfSecond - 1;
            System.out.print(word.charAt(posOfFirst));
            System.out.print(word.charAt(posOfSecond));
        }
    }
}
