package Lessons.Lessons_08_Text_processing;

import java.util.Scanner;

public class ReverseStrings_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String words = scanner.nextLine();
        while (!words.equals("end")) {
            String reverse = "";

            for (int i = words.length() - 1; i >= 0; i--) {

                char currentSymbol = words.charAt(i);

                reverse = reverse + currentSymbol;

            }

            System.out.println(words + " = " + reverse);

            words = scanner.nextLine();
        }
    }
}
