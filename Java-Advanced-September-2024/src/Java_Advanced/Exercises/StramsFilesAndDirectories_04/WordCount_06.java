package NORMAL_ADVANCED.EXERCISES.StramsFilesAndDirectories_04;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class WordCount_06 {
    public static void main(String[] args) throws IOException {

        String[] words = Files.readString(Path.of("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\words.txt")).split("\\s+");
        String text = Files.readString(Path.of("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\text.txt"));

        Map<String, Integer> wordCount = new LinkedHashMap<>();
        for (String word : words) {
            wordCount.put(word, 0);
        }

        for (String word : text.split("\\s+")) {
            if (wordCount.containsKey(word)) {
                int count = wordCount.get(word) + 1;
                wordCount.put(word, count);
            }
        }

        PrintWriter writer = new PrintWriter("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.EXERCISES\\StramsFilesAndDirectories_04\\Resources\\result.txt");
        wordCount.entrySet().forEach(entry -> writer.println(entry.getKey() + " - " + entry.getValue()));
        writer.close();
    }
}
