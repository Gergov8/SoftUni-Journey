package NORMAL_ADVANCED.LESSONS.StreamsFilesAndDirectories_04;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyBytes_03 {
    public static void main(String[] args) throws IOException {

        String path = "C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\input.txt";

        FileInputStream fileInputStream = new FileInputStream(path);

        FileOutputStream fileOutputStream = new FileOutputStream("C:\\Users\\Computer\\IdeaProjects\\JAVA Advanced -_September 2024_-\\src\\NORMAL_ADVANCED.LESSONS\\StreamsFilesAndDirectories_04\\Resources\\03.CopyBytesOutput.txt");

        int oneByte = fileInputStream.read();
        while (oneByte >= 0) {

            String digits = String.valueOf(oneByte);

            char currentChar = (char) oneByte;

            for (int i = 0; i < digits.length(); i++) {
                if (currentChar == ' ') {
                    fileOutputStream.write(currentChar);
                    break;
                } else if (currentChar == '\n') {
                    fileOutputStream.write(currentChar);
                    break;
                } else {
                    fileOutputStream.write(digits.charAt(i));
                }
            }
            oneByte = fileInputStream.read();
        }
    }
}
