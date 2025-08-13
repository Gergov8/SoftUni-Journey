package Exercises.exercise_07_AssociativeArray;

import java.util.*;

public class CompanyUsers_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, List<String>> companyUsers = new LinkedHashMap<>();


        String input = scanner.nextLine();
        while (!input.equals("End")) {
            String[] inputParts = input.split(" -> ");
            String companyName = inputParts[0];
            String employeeId = inputParts[1];

            if (!companyUsers.containsKey(companyName)) {
                companyUsers.put(companyName, new ArrayList<>());
                companyUsers.get(companyName).add(employeeId);
            } else {
                List<String> currentEmployees = companyUsers.get(companyName);

                if (!currentEmployees.contains(employeeId)) {
                    currentEmployees.add(employeeId);
                }
            }

            input = scanner.nextLine();
        }


        companyUsers.entrySet().forEach(stringListEntry -> {
            System.out.println(stringListEntry.getKey());
            stringListEntry.getValue().forEach(employee -> System.out.println("-- " + employee));
        });
    }
}
