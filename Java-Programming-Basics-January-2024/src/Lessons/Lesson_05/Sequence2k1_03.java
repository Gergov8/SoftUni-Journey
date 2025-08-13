package uroci.urok_05;

import java.util.Scanner;

public class Sequence2k1_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());

        int currentNum = 0;
        while (currentNum < number) {
            currentNum = currentNum * 2 + 1;
           if (currentNum > number) {
               break;
           } else {
               System.out.println(currentNum);
           }
        }
    }
}
