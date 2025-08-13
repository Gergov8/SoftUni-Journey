package Exercises.Exersice_08_TextProccesing.ReplaceRepeatingCharacters_06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReplaceRepeatingChars_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i <= input.length() - 1; i++) {

            char currentChar = input.charAt(i);

            if (i > 0) {
                char lastChar = input.charAt(i - 1);
                if (currentChar == lastChar) {

                } else {
                   sb.append(currentChar);
                }
            }
            if (i == 1 && currentChar == input.charAt(i - 1)) {
                sb.append(currentChar);
            }
        }
        System.out.println(sb);
        }
    }

