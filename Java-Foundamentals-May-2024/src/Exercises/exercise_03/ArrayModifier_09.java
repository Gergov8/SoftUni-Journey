package Exercises.exercise_03;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayModifier_09 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        String cmd = scanner.nextLine();
        while (!cmd.equals("end")) {

            if (cmd.contains("swap")) {
                int posFirst = Integer.parseInt(cmd.split(" ")[1]);
                int posSecond = Integer.parseInt(cmd.split(" ")[2]);

                int firstNum = numbers[posFirst];
                int secondNum = numbers[posSecond];

                numbers[posFirst] = secondNum;
                numbers[posSecond] = firstNum;
            } else if (cmd.contains("multiply")) {

                int place1 = Integer.parseInt(cmd.split(" ")[1]);
                int place2 = Integer.parseInt(cmd.split(" ")[2]);

                int multi = numbers[place1] * numbers[place2];

                numbers[place1] = multi;
            } else if (cmd.equals("decrease")) {
                for (int i = 0; i < numbers.length; i++) {
                    numbers[i]--;
                }
            }

            cmd = scanner.nextLine();
        }
        System.out.println();

        for (int i = 0; i < numbers.length; i++) {
            int currentNum = numbers[i];
           if (i != numbers.length - 1) {
               System.out.print(currentNum + ", ");
           }else {
               System.out.print(currentNum);
           }

        }


    }
}
