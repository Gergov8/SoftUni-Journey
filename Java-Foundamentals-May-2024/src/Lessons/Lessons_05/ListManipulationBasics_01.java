package Lessons.Lessons_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListManipulationBasics_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());

        List<String> commands = Arrays.stream(scanner.nextLine().split(" ")).collect(Collectors.toList());


        while (!commands.get(0).equals("end")) {

            String firstElement = commands.get(0);
            int secondElement = Integer.parseInt(commands.get(1));

            switch (firstElement) {
                case "Add":
                    numbers.add(secondElement);
                    break;
                case "Remove":
                    numbers.remove(Integer.valueOf(secondElement));
                    break;
                case "RemoveAt":
                    numbers.remove(secondElement);
                    break;
                case "Insert":
                {
                    int index = Integer.parseInt(commands.get(2));
                    numbers.add(index   , secondElement);
                }

                    break;
            }


            commands = Arrays.stream(scanner.nextLine().split(" ")).collect(Collectors.toList());
        }

        for (Integer num:numbers) {
            System.out.print(num + " ");
        }
    }
}
