package Exercises.exercise_04;

import java.util.Scanner;

public class VowelsCount_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String word = scanner.nextLine().toLowerCase();


        System.out.println(printCountOfVowels(word));
    }

    public static int printCountOfVowels(String word) {
        int count = 0;

        for (char symbol : word.toCharArray()) {
            if (symbol == 'a' || symbol == 'e' || symbol == 'i' || symbol == 'o' || symbol == 'u') {
                count++;
            }

        }

        return count;
    }
}



