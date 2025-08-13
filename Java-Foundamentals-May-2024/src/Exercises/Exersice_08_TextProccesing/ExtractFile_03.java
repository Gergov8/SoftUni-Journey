package Exercises.Exersice_08_TextProccesing;

import java.util.Scanner;

public class ExtractFile_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String path = scanner.nextLine();

        String[] pathArray = path.split("\\\\");

        String fullFullName = pathArray[pathArray.length - 1];

        String fullname = fullFullName.split("\\.")[0];
        String extension = fullFullName.split("\\.")[1];

        System.out.printf("File name: %s%n", fullname);
        System.out.printf("File extension: %s", extension);
    }
}
