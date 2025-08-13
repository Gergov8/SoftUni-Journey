package uprajneniq.upr_05;

import java.util.Scanner;

public class Walking_04_MyVersion {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int goal = 10000;
        int steps;
        String input = scanner.nextLine();
        int afterSteps;

        int totalSteps= 0;

        while (!input.equals("Going home")) {
            steps = Integer.parseInt(input);

            totalSteps += steps;

            int diff = Math.abs(goal - totalSteps);

            if (totalSteps >= goal) {
                System.out.printf("Goal reached! Good job!%n");
                System.out.printf("%d steps over the goal!", diff);
                break;
            }

            input = scanner.nextLine();

            if (input.equals("Going home")) {
                afterSteps = Integer.parseInt(scanner.nextLine());
                int diff1 = Math.abs((totalSteps + afterSteps) - goal);
                if (totalSteps + afterSteps >= goal) {
                    System.out.printf("Goal reached! Good job!%n");
                    System.out.printf("%d steps over the goal!", diff1);
                    break;
                } else {
                    System.out.printf("%d more steps to reach goal.", diff1);
                }

            }
        }
    }
}
