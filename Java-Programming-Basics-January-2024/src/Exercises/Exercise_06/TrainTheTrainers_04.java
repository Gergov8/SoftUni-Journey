package uprajneniq.Upr_06;

import java.util.Scanner;

public class TrainTheTrainers_04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int juryCount = Integer.parseInt(scanner.nextLine());
        double totalAverage = 0;
        int presentationsCount = 0;

        String presentationName = scanner.nextLine();

        while (!presentationName.equals("Finish")) {
            double sumGrades = 0;

            for (int i = 0; i < juryCount; i++) {
                double grade = Double.parseDouble(scanner.nextLine());
                sumGrades += grade;
            }

            double averageGrade = sumGrades / juryCount;
            totalAverage += averageGrade;
            presentationsCount++;

            System.out.printf("%s - %.2f.%n", presentationName, averageGrade);

            presentationName = scanner.nextLine();
        }

        double finalAverage = totalAverage / presentationsCount;
        System.out.printf("Student's final assessment is %.2f.%n", finalAverage);
    }
}