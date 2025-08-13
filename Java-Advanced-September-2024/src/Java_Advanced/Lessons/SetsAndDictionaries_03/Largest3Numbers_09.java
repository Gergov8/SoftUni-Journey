package NORMAL_ADVANCED.LESSONS.SetsAndDictionaries_03;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Largest3Numbers_09 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Arrays.stream(scanner.nextLine().split("\\s+"))
                .map(Integer::parseInt)
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(n -> System.out.print(n + " "));
    }
}
