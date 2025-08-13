package NORMAL_ADVANCED.LESSONS.SetsAndDictionaries_03;

import java.util.*;

public class AverageStudentsGrades_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int studentsCount = Integer.parseInt(scanner.nextLine());

        Map<String, List<Double>> studentsAndGrades = new TreeMap<>();

        for (int i = 0; i <= studentsCount - 1; i++) {

            String input = scanner.nextLine();
            String[] inputParts = input.split(" ");
            String name = inputParts[0];
            double grade = Double.parseDouble(inputParts[1]);

            studentsAndGrades.putIfAbsent(name, new ArrayList<>());

            List<Double> grades = studentsAndGrades.get(name);
                    grades.add(grade);


                    studentsAndGrades.put(name, grades);

        }

        for (Map.Entry<String, List<Double>> entry : studentsAndGrades.entrySet()) {

            System.out.print(entry.getKey() + " -> ");
            entry.getValue().forEach(grade -> System.out.printf("%.2f ", grade));
            System.out.printf("(avg: %.2f)%n", getAverageGrade(entry.getValue()));
        }
    }

    private static double getAverageGrade(List<Double> value) {

        double sumGrades = 0;
        for (Double grade : value){
            sumGrades += grade;
        }
        return sumGrades / value.size();
    }
}
