package NORMAL_ADVANCED.LESSONS.StreamsFilesAndDirectories_04;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExtractIntegers_04 {
    public static void main(String[] args) throws FileNotFoundException {

        String path = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\input.txt";
        FileInputStream fileInputStream = new FileInputStream(path);

        Scanner scanner = new Scanner(fileInputStream);

        while (scanner.hasNext()){
            if (scanner.hasNextInt()) {
                int nextInt = scanner.nextInt();
                System.out.println(nextInt);
            }
            scanner.next();
        }


    }
}
