package finals_preparation3;

import java.util.*;

public class HeroesOfCodeAndLogicVII_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countHeroes = Integer.parseInt(scanner.nextLine());

        Map<String, List<Integer>> heroesData = new LinkedHashMap<>();

        for (int i = 1; i <= countHeroes; i++) {
            String input = scanner.nextLine();

            String[] partsOfInput = input.split(" ");
            String nameHero = partsOfInput[0];
            int hp = Integer.parseInt(partsOfInput[1]);
            int mp = Integer.parseInt(partsOfInput[2]);

            if (hp > 100) {
                if (mp > 200) {
                    mp = 200;
                }
                hp = 100;
            }
                List<Integer> hpAndMp = new ArrayList<>();
                hpAndMp.add(hp);
                hpAndMp.add(mp);
            heroesData.put(nameHero, hpAndMp);
        }

        String commands = scanner.nextLine();
        while (!commands.equals("End")) {
            String[] commandParts = commands.split(" - ");
            String commandName = commandParts[0];
            String heroName = commandParts[1];

            switch (commandName) {
                case "CastSpell" :
                    int mpNeeded = Integer.parseInt(commandParts[2]);
                    String spellName = commandParts[3];
                    if (heroesData.containsKey(heroName)) {
                        int heroMp = heroesData.get(heroName).get(1);
                        if (heroMp >= mpNeeded) {
                            heroesData.get(heroName).set(1, heroMp - mpNeeded);
                            System.out.printf("%s has successfully cast %s and now has %d MP!%n", heroName, spellName, heroesData.get(heroName).set(1, heroMp - mpNeeded));
                        } else {
                            System.out.printf("%s does not have enough MP to cast %s!%n", heroName, spellName);
                        }
                    }
                    break;
                case  "TakeDamage" :
                    int damage = Integer.parseInt(commandParts[2]);
                    String attacker = commandParts[3];
                    int currentHp = heroesData.get(heroName).get(0);

                    heroesData.get(heroName).set(0, currentHp - damage);

                    int damageLeft = heroesData.get(heroName).set(0, currentHp - damage);
                    if (heroesData.get(heroName).get(0) > 0) {
                        System.out.printf("%s was hit for %d HP by %s and now has %d HP left!%n", heroName, damage, attacker, damageLeft);
                    } else {
                        System.out.printf("%s has been killed by %s!%n", heroName, attacker);
                        heroesData.remove(heroName);
                    }
                    break;
                case "Recharge" :
                    int amountMp = Integer.parseInt(commandParts[2]);

                    int currentMp = heroesData.get(heroName).get(1);

                    if (currentMp + amountMp > 200) {
                        System.out.printf("%s recharged for %d MP!%n", heroName, amountMp - ((heroesData.get(heroName).get(1) + amountMp) - 200));
                        heroesData.get(heroName).set(1, 200);
                    } else {
                        heroesData.get(heroName).set(1, currentMp + amountMp);
                        System.out.printf("%s recharged for %d MP!%n", heroName, amountMp);
                    }
                    break;
                case "Heal" :
                    int amountHp = Integer.parseInt(commandParts[2]);

                    int hpBeforeRecharge = heroesData.get(heroName).get(0);

                    if (hpBeforeRecharge + amountHp > 100) {
                        System.out.printf("%s healed for %d HP!%n", heroName, amountHp - ((heroesData.get(heroName).get(0) + amountHp) - 100));
                        heroesData.get(heroName).set(0, 100);
                    } else {
                        heroesData.get(heroName).set(0, hpBeforeRecharge + amountHp);
                        System.out.printf("%s healed for %d HP!%n", heroName, amountHp);
                    }
                    break;
            }

            commands = scanner.nextLine();
        }

        heroesData.entrySet()
                .forEach(entry -> System.out.printf("%s%n HP: %d%n MP: %d%n", entry.getKey(), entry.getValue().get(0), entry.getValue().get(1)));
    }
}
