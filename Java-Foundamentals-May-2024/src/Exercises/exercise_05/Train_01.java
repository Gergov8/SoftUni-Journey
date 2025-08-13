package Exercises.exercise_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Train_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> wagonsCurrent = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());
        //{5, 4, 3 ,15, 45}


        int maxCapacity = Integer.parseInt(scanner.nextLine());
        //maksimalna vmestimost na vseki vagon

        String commands = scanner.nextLine();
        while (!commands.equals("end")) {

            if (commands.contains("Add")) { //dobavqme nov vagon na kraq na spisuka
                //command = "Add 123".split(" ") -> ["Add", "123"]
                int count = Integer.parseInt(commands.split(" ")[1]); // broqt na horata v noviq vagon
                wagonsCurrent.add(count);
            } else {
               //command = "34" -> 34
                int passengers = Integer.parseInt(commands); //broqt na horata koito da dobavq vuv veche sushtestuvasht vagon

                for (int wagon = 0; wagon < wagonsCurrent.size(); wagon++) {
                    int currentCountPassengers = wagonsCurrent.get(wagon);
                    if ((passengers + currentCountPassengers) <= maxCapacity) {
                        int result = passengers + currentCountPassengers;
                        wagonsCurrent.set(wagon, result);
                        break;
                    }
                }

            }
            commands = scanner.nextLine();
        }

        for (int finalWagons:wagonsCurrent) {
            System.out.print(finalWagons + " ");
        }
    }
}
