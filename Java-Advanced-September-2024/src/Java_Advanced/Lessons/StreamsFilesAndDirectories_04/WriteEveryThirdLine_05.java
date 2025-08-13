package NORMAL_ADVANCED.LESSONS.StreamsFilesAndDirectories_04;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;
public class WriteEveryThirdLine_05 {
    public static void main(String[] args) throws FileNotFoundException {

    String pathRead = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\input.txt";
    String pathWrite = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\05.WriteEveryThirdLineOutput.txt";

    FileInputStream inputStream = new FileInputStream(pathRead);
    FileOutputStream outputStream = new FileOutputStream(pathWrite);

    Scanner reader = new Scanner(inputStream);
    PrintWriter writer = new PrintWriter(outputStream);

    int count = 1;
    String line = reader.nextLine();
    while (reader.hasNextLine()) {
        if (count % 3 == 0) {
            writer.println(line);
        }
        count++;
        line = reader.nextLine();
    }

    writer.close();
    reader.close();


    }
}

