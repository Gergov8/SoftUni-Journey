package uprajneniq.upr_04;

import java.util.Scanner;

public class Salary_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());
        int salary = Integer.parseInt(scanner.nextLine());

        int fine = 0;
        for (int i = 1; i <= n; i++) {
            String website = scanner.nextLine();

            switch (website)
            {
                case "Facebook" :
                    fine += 150;
                    break;
                case "Instagram" :
                    fine += 100;
                    break;
                case "Reddit" :
                    fine += 50;
                    break;
            }
            int diff = Math.abs(salary - fine);

            if (salary <= fine) {
                System.out.println("You have lost your salary.");
                break;
        }
        }
        int diff = Math.abs(salary - fine);
        if(salary > fine) {
            System.out.println(diff);
        }

    }
}
