package Lessons.Lessons_07_AssociativeArrays;

import java.util.*;

public class WordSynonyms_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countWords = Integer.parseInt(scanner.nextLine());

        List<String> synonyms = new ArrayList<>();

        Map<String, List<String>> combos = new LinkedHashMap<>();

        for (int i = 1; i <= countWords; i++) {
            String words = scanner.nextLine();
            String same = scanner.nextLine();

            synonyms.add(same);
            combos.putIfAbsent(words, new ArrayList<>());
            combos.get(words).add(same);
        }

        for (Map.Entry<String, List<String>> entry : combos.entrySet()) {
           String currentWord = entry.getKey();
           List<String> synonymsForCurrentWord = entry.getValue();
            System.out.printf("%s - %s%n", currentWord, String.join(", ", synonymsForCurrentWord));
        }
    }
}
