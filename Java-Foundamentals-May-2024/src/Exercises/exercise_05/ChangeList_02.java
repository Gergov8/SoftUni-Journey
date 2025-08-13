package Exercises.exercise_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ChangeList_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());

        String command = scanner.nextLine();
        while (!command.equals("end")) {

            if (command.contains("Delete")) {
                int num = Integer.parseInt(command.split(" ")[1]);
                        numbers.removeAll(Arrays.asList(num));

            } else if (command.contains("Insert")) {
                int index = Integer.parseInt(command.split(" ")[2]);
                int n = Integer.parseInt(command.split(" ")[1]);
                numbers.add(index, n);
            }

            command = scanner.nextLine();
        }
        for (int result:numbers) {
            System.out.print(result + " ");
        }
    }
}
