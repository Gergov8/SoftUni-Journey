package NORMAL_ADVANCED.EXERCISES.DefiningClasses_06.OpinionPoll_01;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<PeopleData> names = new ArrayList<>();
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= n; i++) {

            String[] nameAndAge = scanner.nextLine().split(" ");
            String name = nameAndAge[0];
            int age = Integer.parseInt(nameAndAge[1]);

            PeopleData person = new PeopleData(name, age);
            names.add(person);
        }
        names.stream()
                .filter(person -> person.getAge() > 30)
                .sorted((person1, person2) -> person1.getName().compareTo(person2.getName()))
                .forEach(System.out::println);
    }
}
