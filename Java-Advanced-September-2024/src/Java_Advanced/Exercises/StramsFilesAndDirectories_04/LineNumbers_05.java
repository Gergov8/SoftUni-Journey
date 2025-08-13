package NORMAL_ADVANCED.EXERCISES.StramsFilesAndDirectories_04;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LineNumbers_05 {
    public static void main(String[] args) throws IOException {

        String path = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\inputLineNumbers.txt";

        List<String> lines = Files.readAllLines(Path.of(path));

        PrintWriter writer = new PrintWriter("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\output3.txt");

        int counter = 1;
        for (String line : lines) {
            String output = String.format("%d. %s", counter, line);
            counter++;
            writer.println(output);
        }

        writer.close();
    }
}
