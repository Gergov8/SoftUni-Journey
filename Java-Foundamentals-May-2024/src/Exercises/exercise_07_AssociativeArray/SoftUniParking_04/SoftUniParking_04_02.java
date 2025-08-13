package Exercises.exercise_07_AssociativeArray.SoftUniParking_04;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class SoftUniParking_04_02 {
        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            int parkingCount = Integer.parseInt(scanner.nextLine());

            Map<String, String> currentlyRegisteredUsers = new LinkedHashMap<>();


            for (int i = 1; i <= parkingCount; i++) {
                String[] data = scanner.nextLine().split(" ");
                String command = data[0];
                String userName = data[1];


                    if (command.equals("register")) {
                        String licensePlate = data[2];
                        if (!currentlyRegisteredUsers.containsKey(userName)) {
                            currentlyRegisteredUsers.put(userName, licensePlate);
                            System.out.printf("%s registered %s successfully%n", userName, licensePlate);
                        } else {
                            String olderLicensePlate = currentlyRegisteredUsers.get(userName);
                            System.out.printf("ERROR: already registered with plate number %s%n", olderLicensePlate);
                        }
                    }
                    if (command.equals("unregister")) {
                        if (currentlyRegisteredUsers.containsKey(userName)) {
                            currentlyRegisteredUsers.remove(userName);
                            System.out.printf("%s unregistered successfully%n", userName);
                        } else {
                            System.out.printf("ERROR: user %s not found%n", userName);
                        }
                    }
            }
            for (Map.Entry<String, String> entry: currentlyRegisteredUsers.entrySet()) {
                System.out.printf("%s => %s%n", entry.getKey(), entry.getValue());
            }
        }
    }

