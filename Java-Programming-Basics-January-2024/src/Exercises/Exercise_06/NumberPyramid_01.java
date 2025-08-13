package uprajneniq.Upr_06;

import java.util.Scanner;

public class NumberPyramid_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        int count = 1;
        for (int rows = 1; rows <= n; rows++) {
            for (int cols = 1; cols <= rows; cols++) {


                System.out.print(count + " ");


                if (count == n) {
                    return;
                }
                count++;
            }

            System.out.println( );
        }
    }
}
