package Lessons.lessons_06_Objects.Students_05;

import Lessons.lessons_06_Objects.Students_02_06.Students2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String names = scanner.nextLine();
        List<Students> studentsList = new ArrayList<>();
        while (!names.equals("end")) {

            String[] parts = names.split(" ");
            String firstName = parts[0];
            String lastName = parts[1];
            int age = Integer.parseInt(parts[2]);
            String hometown = parts[3];

            Students students = new Students(firstName, lastName, age, hometown);

            studentsList.add(students);
            names = scanner.nextLine();
        }
       String city = scanner.nextLine();

        for (Students students:studentsList) {
            if (students.getHomeTown().equals(city)) {
                System.out.printf("%s %s is %d years old%n", students.getFirstName(), students.getLastName(), students.getAge());
            }
        }
    }
}
