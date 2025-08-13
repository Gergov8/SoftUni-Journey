package NORMAL_ADVANCED.LESSONS.StreamsFilesAndDirectories_04;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteToFile_02 {
    public static void main(String[] args) throws IOException {

        String pathToRead = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\input.txt";

        FileInputStream fileStream = new FileInputStream(pathToRead);

        FileOutputStream fileOutputStream = new FileOutputStream("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\02.WriteToFileOutput.txt");

        int oneByte = fileStream.read();
        while (oneByte >= 0) {
            char currentChar = (char) oneByte;

            if (currentChar != ',' && currentChar != '.' && currentChar != '!' && currentChar != '?') {
                fileOutputStream.write(oneByte);
            }
            oneByte = fileStream.read();
        }

        fileStream.close();
    }
}

