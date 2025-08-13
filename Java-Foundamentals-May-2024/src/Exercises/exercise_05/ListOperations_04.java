package Exercises.exercise_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListOperations_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> integerList = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());


        /*Add {number} - add number at the end
 Insert {number} {index} - insert number at given index
 Remove {index} - remove that index
 Shift left {count} - first number becomes last 'count' times
 Shift right {count} - last number becomes first 'count' times*/
        String command = scanner.nextLine();
        while (!command.equals("End")) {

            String[] commandParts = command.split(" ");
            String commandName = commandParts[0];

            switch (commandName) {
                case "Add":
                    int numToAdd = Integer.parseInt(commandParts[1]);
                    integerList.add(numToAdd);
                    break;
                case "Insert":
                    int numIndex = Integer.parseInt(commandParts[2]);
                    int numToInsert = Integer.parseInt(commandParts[1]);
                    if (numIndex >= 0 && numIndex <= integerList.size() - 1) {
                        integerList.add(numToInsert - 1, numIndex);
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;
                case "Remove":
                    int indexToRemove = Integer.parseInt(commandParts[1]);
                    if (indexToRemove >= 0 && indexToRemove <= integerList.size() - 1) {
                        integerList.remove(indexToRemove);
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;
                case "Shift":
                    String direction = commandParts[1];
                    int count = Integer.parseInt(commandParts[2]);
                    if (direction.equals("left")) {
                        for (int i = 1; i <= count; i++) {
                            //vzimame purvoto chislo ot spisuka
                            int firstNum = integerList.get(0);
                            //mahame go
                            integerList.remove(0);
                            //dobavqme go posledno
                            integerList.add(firstNum);
                        }
                    } else if (direction.equals("right")) {
                        for (int i = 1; i <= count; i++) {
                            //vzimame poslednoto chislo
                            int lastNum = integerList.get(integerList.size() - 1);
                            //mahame go
                            integerList.remove(lastNum);
                            //dobavqme go v nachaloto
                            int index = 0;
                            integerList.add(index, lastNum);

                        }
                    }
                    break;
                }
            command = scanner.nextLine();
            }

        for (int result:integerList) {
            System.out.print(result + " ");
        }

    }
}
