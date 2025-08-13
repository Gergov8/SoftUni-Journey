package Exercises.exercise_04;

import java.util.Scanner;

public class PasswordValidator_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String password = scanner.nextLine();

        boolean length = length(password);
        boolean Letters = lettersAndNumbers(password);
        boolean digits = digits2(password);

        if (length == false) {
            System.out.println("Password must be between 6 and 10 characters");
        } if (Letters == false) {
            System.out.println("Password must consist only of letters and digits");
        } if (digits == false) {
            System.out.println("Password must have at least 2 digits");
        }
        if (length == true && Letters == true && digits == true) {
            System.out.println("Password is valid");
        }
    }

    public static boolean length(String password) {
        boolean length = true;
        int length1 = password.length();
        if (length1 >= 6 && length1 <= 10) {
            length = true;
        } else {
            length = false;
        }
        return length;
    }

    public static boolean lettersAndNumbers(String password) {
        boolean Letter = true;
        for (int i = 0; i <= password.length() - 1; i++) {
            if (Character.isLetterOrDigit(password.charAt(i))) {
                Letter = true;
            } else if (!Character.isLetterOrDigit(password.charAt(i))) {
                Letter = false;
                return Letter;
            }
        }
        return Letter;
    }

    public static boolean digits2(String password) {
        boolean digits = true;
        int count = 0;
        for (int i = 0; i <= password.length() - 1; i++) {
            if (Character.isDigit(password.charAt(i))) {
                count++;
            }
        }
        if (count < 2) {
            digits = false;
        } else {
            digits = true;

        }
        return digits;
    }
}
