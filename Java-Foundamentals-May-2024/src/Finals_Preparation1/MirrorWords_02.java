package Finals_Preparation1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MirrorWords_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        String regex = "([@|#]{1})(?<firstWord>[A-Za-z]{3,})+\\1{2}(?<secondWord>[A-Za-z]{3,})\\1{1}";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        List<String> mirrorWords = new ArrayList<>();

        int matchword = 0;
        while(matcher.find()) {
            matchword++;
            String firstWord = matcher.group("firstWord");
            String secondWord = matcher.group("secondWord");

            String reversedWord = "";
            for (int i = secondWord.length() - 1; i >= 0;i--) {
                char currentSymbol = secondWord.charAt(i);

                reversedWord += currentSymbol;
            }

            if (reversedWord.equals(firstWord)) {
                mirrorWords.add(firstWord);
                mirrorWords.add(" <=> ");
                mirrorWords.add(secondWord);
                mirrorWords.add(", ");
            }

        }
        if (matchword > 0) {
            System.out.println(matchword + " word pairs found!");
        } else {
            System.out.println("No word pairs found!");
        }
        if (mirrorWords.isEmpty()) {
            System.out.println("No mirror words!");
        } else {
            System.out.println("The mirror words are:");
            mirrorWords.remove(mirrorWords.size() - 1);
            for (String item : mirrorWords) {
                System.out.print(item);
            }
        }
    }
}
