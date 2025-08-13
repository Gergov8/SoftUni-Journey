package Lessons.Lessons_08_Text_processing.RepeatStrings_02;

import java.util.Scanner;

public class RepeatStrings_02_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] input = scanner.nextLine().split(" ");

        for (String word : input) {

            System.out.println(word.repeat(word.length()));

        }
    }
}

