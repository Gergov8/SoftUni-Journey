package Exercises.objects_06.OpinionPoll_06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Person> theData = new ArrayList<>();
        int n = Integer.parseInt(scanner.nextLine());



        for (int i = 1; i <= n; i++) {
            String data = scanner.nextLine();
            String[] dataParts = data.split(" ");
            String names = dataParts[0];
            String ages = dataParts[1];

            Person personData = new Person(names, ages);

            theData.add(personData);

        }

        for (Person oldPersonal:theData) {
            if (oldPersonal.getAge() > 30) {
                System.out.printf("%s - %d%n", oldPersonal.getName(), oldPersonal.getAge());
            }
        }
    }
}
