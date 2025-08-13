package uprajneniq.Upr_06;

import java.util.Scanner;

public class SumPrimeNonPrime_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String num = scanner.nextLine();

        int primeSum = 0;
        int nonPPrimeSum = 0;
        while (!num.equals("stop")) {

            int number = Integer.parseInt(num);

            if(number < 0) {
                System.out.println("Number is negative.");
            } else {
                boolean isPrime = true;

                for (int deviser = 2; deviser <= number - 1; deviser++) {
                    if (number % deviser == 0) {
                        isPrime = false;
                        break;
                    }
                }
                
                

                if (isPrime) {
                    primeSum += number;
                } else {
                    nonPPrimeSum += number;
                }
            }

            num = scanner.nextLine();
        }

        System.out.printf("Sum of all prime numbers is: %d%n", primeSum);
        System.out.printf("Sum of all non prime numbers is: %d", nonPPrimeSum);
    }
}
