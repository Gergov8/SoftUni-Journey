package Lessons.Lessons_08_Text_processing;

import java.util.Scanner;

public class Substring_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String substring = scanner.nextLine();
        String word = scanner.nextLine();

        while (word.contains(substring)) {

          word = word.replace(substring, "");
        }
        System.out.println(word);
    }
}
