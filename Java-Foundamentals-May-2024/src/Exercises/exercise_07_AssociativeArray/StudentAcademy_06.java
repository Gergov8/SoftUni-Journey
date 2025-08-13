package Exercises.exercise_07_AssociativeArray;


import java.util.*;

public class StudentAcademy_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, List<Double>> studentData = new LinkedHashMap<>();

        int countStudents = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= countStudents; i++) {
            String studentName = scanner.nextLine();
            double studentGrade = Double.parseDouble(scanner.nextLine());

            if (!studentData.containsKey(studentName)) {
                studentData.put(studentName, new ArrayList<>());
                studentData.get(studentName).add(studentGrade);

            } else {
                List<Double> currentGrades = studentData.get(studentName);
                currentGrades.add(studentGrade);
            }

        }


        for (Map.Entry<String, List<Double>> entry : studentData.entrySet()) {
                //entry
                //entry.getKey() -> име на студента
                //entry.getValue() -> списък с оценки
                String studentName = entry.getKey();
                List<Double> grades = entry.getValue();
                double averageGrade = getAverageGrade(grades);

                if (averageGrade >= 4.50) {
                    System.out.printf("%s -> %.2f%n", studentName, averageGrade);
                }
            }



    }
    private static double getAverageGrade (List < Double > grades) {
        //{5, 4, 6, 3}
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }
}
