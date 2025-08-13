package Exercises.exercise_07_AssociativeArray;

import java.util.*;

public class CountCharsInAString_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        //символ -> брой срещания

        Map<Character, Integer> charsCount = new LinkedHashMap<>();

        //input = "Desislava".toCharArray() -> ['D', 'e', 's', 'i', 's', 'l', 'a', 'v', 'a']
        for (char symbol : input.toCharArray()) {
            //проверка дали в Мапа сме срещали такъв символ

            if (symbol != ' ') {

                if (!charsCount.containsKey(symbol)) {
                    //не сме срещали такъв символ
                    charsCount.put(symbol, 1);
                } else {
                    //срещали сме такъв символ
                    int currentCount = charsCount.get(symbol);
                    charsCount.put(symbol, currentCount + 1);
                }
            }
        }


       for (Map.Entry<Character, Integer> entry : charsCount.entrySet()) {
           //entry -> всеки отделен запис
           //entry.getKey() -> символ
           //entry.getValue() -> брой срещания
           System.out.printf("%c -> %d%n", entry.getKey(), entry.getValue());
       }
    }
}
