package uroci.urok_05;

import java.util.Scanner;

public class Graduation_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();
        double grade;
        int countFail = 0;
        int classGrade = 0;
        double averageGrades = 0;
        double sum = 0;

        while (classGrade < 12) {
            grade = Double.parseDouble(scanner.nextLine());
            if (grade < 4.00) {
                countFail++;
            }

            if (countFail == 2) {
                System.out.printf("%s has been excluded at %d grade", name, classGrade);
                break;
            }
            sum += grade;
            averageGrades = sum / 12;
            classGrade++;

        }
        if(countFail < 2) {
            System.out.printf("%s graduated. Average grade: %.2f", name, averageGrades);
        }
    }
}
