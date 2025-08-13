package REGULAR_FINAL_EXAM;

import java.util.*;

public class HeroRecruitment_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, List<String>> heroesSpells = new LinkedHashMap<>();

        String commands = scanner.nextLine();
        while (!commands.equals("End")) {
            String[] commandParts = commands.split(" ");
            String commandName = commandParts[0];
            String heroName = commandParts[1];

            switch (commandName) {
                case "Enroll" :
                 if (!heroesSpells.containsKey(heroName)) {
                     heroesSpells.put(heroName, new ArrayList<>());
                 } else {
                     System.out.printf("%s is already enrolled.%n", heroName);
                 }
                    break;
                case "Learn" :
                    String spellName = commandParts[2];
                    if (heroesSpells.containsKey(heroName)) {

                        if (!heroesSpells.get(heroName).contains(spellName)) {
                           heroesSpells.get(heroName).add(spellName);
                        } else {
                            System.out.printf("%s has already learnt %s.%n", heroName, spellName);
                        }
                    } else {
                        System.out.printf("%s doesn't exist.%n", heroName);
                    }
                    break;
                case "Unlearn" :
                    String spellName1 = commandParts[2];
                    if (heroesSpells.containsKey(heroName)) {
                        if (heroesSpells.get(heroName).contains(spellName1)) {
                            heroesSpells.get(heroName).remove(spellName1);
                        } else {
                            System.out.printf("%s doesn't know %s.%n", heroName, spellName1);
                        }
                    } else {
                        System.out.printf("%s doesn't exist.%n", heroName);
                    }
                    break;
                }
                commands = scanner.nextLine();
            }
        System.out.printf("Heroes:%n");
        heroesSpells.entrySet()
                .forEach(entry -> System.out.printf("== %s: %s%n", entry.getKey(), entry.getValue().toString().replaceAll("\\[", "")
                        .replaceAll("]", "")));
        }
    }
