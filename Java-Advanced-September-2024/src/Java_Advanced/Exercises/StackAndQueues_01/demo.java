package NORMAL_ADVANCED.EXERCISES.StackAndQueues_01;

import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        methodA(5);

    }

    private static void methodA(int count) {
        System.out.println("Invoke methodA");
        methodA(count);

    }
}
