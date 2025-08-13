package uroci.urok_03;

import java.util.Scanner;

public class NumberInRange_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a = Integer.parseInt(scanner.nextLine());

        boolean isValid = a >= -100 && a <= 100 && a != 0;

        if(isValid) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
