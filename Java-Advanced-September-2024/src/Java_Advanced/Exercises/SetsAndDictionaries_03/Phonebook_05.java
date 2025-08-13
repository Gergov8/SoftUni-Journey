package NORMAL_ADVANCED.EXERCISES.SetsAndDictionaries_03;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Phonebook_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, String> phoneBook = new HashMap<>();

        String input = scanner.nextLine();
        while (!input.equals("search")) {

            String[] inputParts = input.split("-");
            String name = inputParts[0];
            String num = inputParts[1];

            phoneBook.putIfAbsent(name, num);

            input = scanner.nextLine();
        }

        String searching = scanner.nextLine();
        while (!searching.equals("stop")) {

            if (phoneBook.containsKey(searching)) {
                System.out.printf("%s -> %s%n", searching, phoneBook.get(searching));
            } else {
                System.out.printf("Contact %s does not exist.%n", searching);
            }

            searching = scanner.nextLine();
        }
    }
}
