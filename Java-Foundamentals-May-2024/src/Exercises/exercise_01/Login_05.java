package Exercises.exercise_01;

import java.util.Scanner;

public class Login_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

       String user = scanner.nextLine();
       String password = "";


        for (int position = user.length() - 1; position >= 0 ; position--) {

            char symbol = user.charAt(position);
            password += symbol;
        }

        String enteredPassword = scanner.nextLine();
        int errors = 0;
        while (!enteredPassword.equals(password)) {

            errors++;

            if (errors == 4) {
                System.out.println("User " + user + " blocked!");
                return;
            }

            System.out.println("Incorrect password. Try again.");
            enteredPassword = scanner.nextLine();
        }
        System.out.printf("User %s logged in.", user);
    }
}
