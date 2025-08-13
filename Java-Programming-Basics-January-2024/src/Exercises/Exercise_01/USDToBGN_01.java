package uprajneniq.Upr_01;

import java.util.Scanner;

public class USDToBGN_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double USD = Double.parseDouble(scanner.nextLine());
        double BGN = USD * 1.79549;

        System.out.println(BGN);
    }
}
