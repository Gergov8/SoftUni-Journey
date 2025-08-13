package NORMAL_ADVANCED.EXERCISES.SetsAndDictionaries_03;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class FixEmails_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, String> emails = new LinkedHashMap<>();

        String names = scanner.nextLine();
        while (!names.equals("stop")) {

            String emailLine = scanner.nextLine();
            String[] emailParts = emailLine.split("@");
            String normalPart = emailParts[0];
            String address = emailParts[1];

            if (address.contains("us") || address.contains("uk") || address.contains("com")) {

            } else {
                emails.put(names, emailLine);
            }

            names = scanner.nextLine();
        }

        for (Map.Entry<String,String> entry : emails.entrySet()) {

            System.out.printf("%s -> %s%n", entry.getKey(), entry.getValue());
        }
    }
}
