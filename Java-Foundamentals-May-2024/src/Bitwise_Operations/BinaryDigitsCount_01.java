package Bitwise_Operations;

import java.util.Scanner;

public class BinaryDigitsCount_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int decimal = Integer.parseInt(scanner.nextLine());
        byte binary = Byte.parseByte(scanner.nextLine());


        int count = 0;
        while (decimal != 0) {

            int leftover = decimal % 2;
            if (leftover == binary) {
                count++;
            }
            decimal = decimal / 2;
        }

        System.out.println(count);

    }
}
