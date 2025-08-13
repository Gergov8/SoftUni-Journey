package uroci.urok_06;

import java.util.Scanner;

public class SumOfTwoNumbers_04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int startInterval = Integer.parseInt(scanner.nextLine());
        int endInterval = Integer.parseInt(scanner.nextLine());
        int magicalNumber = Integer.parseInt(scanner.nextLine());

        int countValidations = 0;
        boolean flag = false;
        for (int s = startInterval; s <= endInterval; s++) {
            for (int e = startInterval; e <= endInterval; e++) {
                countValidations++;

                int result = s + e;
                if (result == magicalNumber) {
                    System.out.printf("Combination N:%d (%d + %d = %d)", countValidations, s, e, magicalNumber);
                    flag = true;
                    break;
                }
            }
            if (flag) {
                break;
            }
        }
        if(!flag) {
            System.out.printf("%d combinations - neither equals %d", countValidations, magicalNumber);
        }
    }
}
