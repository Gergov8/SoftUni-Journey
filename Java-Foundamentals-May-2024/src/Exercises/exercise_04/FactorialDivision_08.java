package Exercises.exercise_04;

import java.util.Scanner;

public class FactorialDivision_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int firstNum = Integer.parseInt(scanner.nextLine());
        int secondNum = Integer.parseInt(scanner.nextLine());

        //Faktoriel na purvo chislo
        long firstFact = calculateFactorial(firstNum);
        //Faktoriel na vtoro chislo
        long secondFact = calculateFactorial(secondNum);

        //result
        double result = firstFact * 1.0 / secondFact;

        System.out.printf("%.2f", result);
    }

    public static long calculateFactorial(int number) {

        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact = fact * i;
        }
        return fact;
    }

}

