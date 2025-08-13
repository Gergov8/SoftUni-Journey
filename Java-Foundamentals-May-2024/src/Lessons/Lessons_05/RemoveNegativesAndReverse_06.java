package Lessons.Lessons_05;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class RemoveNegativesAndReverse_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> FirstListOfNum = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());


        for (int i = 0; i < FirstListOfNum.size(); i++) {

            int currentNum = FirstListOfNum.get(i);
            if (currentNum < 0) {
                FirstListOfNum.remove(Integer.valueOf(currentNum));
                i--;
            }
            if (FirstListOfNum.isEmpty()) {
                System.out.println("empty");
            }
        }
        Collections.reverse(FirstListOfNum);
        System.out.println(FirstListOfNum.toString().replace("[", "").replace("]", ""));

    }
}
