package Exercises.exercise_03;

import java.util.Scanner;

public class CommonElements_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] content = scanner.nextLine().split(" ");
        String[] content2 = scanner.nextLine().split(" ");

        for (int i = 0; i < content.length; i++) {

            for (int j = 0; j < content2.length; j++) {
                if (content[i].equals(content2[j])) {
                    System.out.print(content[i] + " ");
                }
            }
        }
    }
}
