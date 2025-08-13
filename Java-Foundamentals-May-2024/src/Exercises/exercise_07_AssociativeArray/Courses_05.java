package Exercises.exercise_07_AssociativeArray;

import java.util.*;

public class Courses_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, List<String>> coursesInfo = new LinkedHashMap<>();

        String data = scanner.nextLine();
        while (!data.equals("end")) {
            String[] dataParts = data.split(" : ");
            String typeOfCourse = dataParts[0];
            String studentName = dataParts[1];

            if (!coursesInfo.containsKey(typeOfCourse)) {
                coursesInfo.put(typeOfCourse, new ArrayList<>());
                coursesInfo.get(typeOfCourse).add(studentName);
            } else {
                coursesInfo.get(typeOfCourse).add(studentName);
            }

            data = scanner.nextLine();
        }

        coursesInfo.entrySet().forEach(stringListEntry -> {
                    System.out.println(stringListEntry.getKey() + ": " + stringListEntry.getValue().size());
                    stringListEntry.getValue().forEach(studentName -> System.out.println("-- " + studentName));
                });

        }
    }

