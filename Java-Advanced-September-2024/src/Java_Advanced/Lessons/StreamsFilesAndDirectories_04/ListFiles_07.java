package NORMAL_ADVANCED.LESSONS.StreamsFilesAndDirectories_04;

import java.io.File;
import java.nio.file.Files;
import java.util.Scanner;

public class ListFiles_07 {
    public static void main(String[] args) {

        File folder = new File("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04");

        File[] files = folder.listFiles();

        for (File file : files) {
            if (!file.isDirectory()) {
                System.out.printf("%s: [%d]%n", file.getName(), file.length());
            }


        }

    }
}
