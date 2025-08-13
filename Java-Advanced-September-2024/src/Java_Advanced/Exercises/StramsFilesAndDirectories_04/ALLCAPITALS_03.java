package NORMAL_ADVANCED.EXERCISES.StramsFilesAndDirectories_04;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ALLCAPITALS_03 {
    public static void main(String[] args) {

        String inputPath = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\input.txt";
        String outputPath = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\output.txt.txt";

        try (
                BufferedReader reader = Files.newBufferedReader(Path.of(inputPath));
                BufferedWriter writer = Files.newBufferedWriter(Path.of(outputPath))
        ) {
            String line = reader.readLine();
            while (line != null) {
                writer.write(line.toUpperCase());
                writer.newLine();
                line = reader.readLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
