package REGULAR_FINAL_EXAM;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BossRush_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int bossCount = Integer.parseInt(scanner.nextLine());
        String regex = "\\|(?<boss>[A-Z]{4,})\\|:#(?<title>[A-z]+[ ][A-z]+)\\#";

        for (int i = 1; i <= bossCount; i++) {
            String input = scanner.nextLine();
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(input);

            if (matcher.find()) {
                String boss = matcher.group("boss");
                String title = matcher.group("title");
                int strength = boss.length();
                int armour = title.length();
                System.out.printf("%S, The %s%n>> Strength: %d%n>> Armor: %d%n", boss, title, strength, armour);

            } else {
                System.out.println("Access denied!");
            }
        }
    }
}
