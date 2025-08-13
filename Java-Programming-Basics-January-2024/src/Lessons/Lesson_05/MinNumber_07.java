package uroci.urok_05;

import java.util.Scanner;

public class MinNumber_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        int number;
        int minNumber = Integer.MAX_VALUE;

        while (!input.equals("Stop")) {
            number = Integer.parseInt(input);
            input = scanner.nextLine();

            if (minNumber > number) {
                minNumber = number;
            }
        }

        System.out.println(minNumber);

    }
}
