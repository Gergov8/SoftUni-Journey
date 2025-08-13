package Exercises.objects_06.Students_04;

import java.util.*;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Students> studentsList = new ArrayList<>();
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= n; i++) {
            String data = scanner.nextLine();
            String[] dataParts = data.split(" ");
            String firstName = dataParts[0];
            String lastName = dataParts[1];
            double grade = Double.parseDouble(dataParts[2]);

            Students studentsData = new Students(firstName, lastName, grade);

            studentsList.add(studentsData);
        }

        studentsList.sort(Comparator.comparingDouble(Students::getGrade).reversed());


        for (Students resultTable:studentsList) {
            System.out.printf("%s %s: %.2f%n", resultTable.getFirstName(), resultTable.getLastName(), resultTable.getGrade());

        }
    }
}
