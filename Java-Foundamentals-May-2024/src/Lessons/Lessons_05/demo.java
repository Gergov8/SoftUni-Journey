package Lessons.Lessons_05;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //List<String> names = new ArrayList<>();
        List<String> names = new ArrayList<>(Arrays.asList("Martin Gergov", "Georgi Tanov", "Teodor Toshkov", "Nikicha"));

        names.add("Martin Gergov"); //{"Martin Gergov"}
        names.add("Georgi Tanov"); //{"Martin Gergov", "Georgi Tanov"}
        names.add("Teodor Toshkov"); //{"Martin Gergov", "Georgi Tanov", "Teodor Toshkov"}
        names.add("Nikicha"); //{"Martin Gergov", "Georgi Tanov", "Teodor Toshkov", "Nikicha"}

        names.add(0, "Krasi"); //dobavq nov element i izbutva ostanalite s 1 nadqsno

        names.remove("Georgi Tanov"); //{"Martin Gergov", "Teodor Toshkov", "Nikicha"}

        List<Double> doubleList = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();

        numbers.add(0);
        numbers.add(1);
        numbers.add(3);
        numbers.add(4);
        numbers.add(2);

        numbers.remove(0); //Maha tova koeto e na nomera
        numbers.remove(Integer.valueOf(3)); //Maha ako ima chislo ravno na 3 ili napisanoto chislo

        System.out.println(names.size()); //poluchavame razmera
        System.out.println(names.size() - 1); //poluchavame nomer na posleden simvol
        System.out.println(names.get(names.size() - 1)); //poluchavame posleden simvol

        for (String name : names) {
            System.out.println(name); //obhozhdame
        }
        for (int position = 0; position < names.size(); position++) {
            System.out.print(names.get(position) + "    ");
        }



    }
}
