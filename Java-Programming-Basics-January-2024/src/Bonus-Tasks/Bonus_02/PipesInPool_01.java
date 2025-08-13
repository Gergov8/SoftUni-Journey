package dop.Dop_02;

import java.util.Scanner;

public class PipesInPool_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int V = Integer.parseInt(scanner.nextLine());
        int P1 = Integer.parseInt(scanner.nextLine());
        int P2 = Integer.parseInt(scanner.nextLine());
        double H = Double.parseDouble(scanner.nextLine());

        double P1Does = H * P1;
        double P2Does = H * P2;
        double allDoes = P1Does + P2Does;

        double percentP1P2 = (P1Does / allDoes) * 100;
        double percentP2P1 = (P2Does / allDoes) * 100;
        double percentFull = (allDoes / V) * 100;

        if(V >= allDoes) {
            System.out.printf("The pool is %.2f full. Pipe 1: %.2f. Pipe 2: %.2f.", percentFull, percentP1P2, percentP2P1);
        } else {
           double diff = Math.abs(V - allDoes);
            System.out.printf("For %.2f hours the pool overflows with %.2f liters.", H, diff);
        }
    }
}
