package NORMAL_ADVANCED.LESSONS.StreamsFilesAndDirectories_04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class SortLines_06 {
    public static void main(String[] args) throws IOException {

        Path path = Path.of("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\input.txt");
        List<String> lines = Files.readAllLines(path);

        Collections.sort(lines);

        for (String line : lines) {
            System.out.println(line);
        }
    }
}
