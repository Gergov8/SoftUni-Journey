package uroci.urok_04;

import java.util.Scanner;

public class CharacterSequence_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        int a = input.length();
        int b = input.charAt(0);

        for (int i = 0; i < a; i++) {
            char letter = input.charAt(i);
            System.out.println(letter);
        }
    }
}
