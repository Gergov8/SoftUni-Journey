package NORMAL_ADVANCED.EXERCISES.StramsFilesAndDirectories_04;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class GetFolderSize_08 {
    public static void main(String[] args) {

        String path = "D:\\04. Java-Advanced-Files-and-Streams-Exercises-Resources\\Exercises Resources";

        File directory = new File(path);

        int totalSize = 0;
        if (directory.isDirectory()) {
            File[] files = directory.listFiles();

            for (File file : files) {
                if (!file.isDirectory()) {
                    totalSize += file.length();
                }
            }
        }

        System.out.println("Folder size: " + totalSize);
    }
}
