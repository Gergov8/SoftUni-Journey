package Lessons.Lessons_01;

import java.util.Scanner;

public class foreignLanguages_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String country = scanner.nextLine();

        switch (country) {
            case "USA", "England":
                System.out.println("English");
                break;
            case "Spain", "Argentina", "Mexico":
                System.out.println("Spanish");
                break;
            default:
                System.out.println("unknown");
                break;
        }
    }
}
