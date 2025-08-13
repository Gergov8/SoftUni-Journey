package uroci.urok_05;

import java.util.Scanner;

public class MaxNumber_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        int number;
        int maxNumber = Integer.MIN_VALUE;

        while (!input.equals("Stop")) {
            number = Integer.parseInt(input);
            input = scanner.nextLine();
            if (number > maxNumber) {
                maxNumber = number;
            }
        }

        System.out.println(maxNumber);

    }
}
