package Lessons.lessons_06_Objects.Students_02_06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String names = scanner.nextLine();
        List<Students2> studentsList = new ArrayList<>();
        while (!names.equals("end")) {

            String[] parts = names.split(" ");
            String firstName = parts[0];
            String lastName = parts[1];
            int age = Integer.parseInt(parts[2]);
            String hometown = parts[3];

            Students2 students = getExistingStudent(studentsList, firstName, lastName);

            if (students != null) {

                students.setAge(age);
                students.setHomeTown(hometown);
            } else {
                students = new Students2(firstName, lastName, age, hometown);
                studentsList.add(students);
            }

            studentsList.add(students);
            names = scanner.nextLine();
        }
        String city = scanner.nextLine();

        for (Students2 students : studentsList) {
            if (students.getHomeTown().equals(city)) {
                System.out.printf("%s %s is %d years old%n", students.getFirstName(), students.getLastName(), students.getAge());
            }
        }
    }

    private static Students2 getExistingStudent(List<Students2> students, String firstName, String lastName) {

        for (Students2 student : students) {
            if (student.getFirstName().equals(firstName) && student.getLastName().equals(lastName)) {
                return student;
            }
        }

        return null;
    }
}

