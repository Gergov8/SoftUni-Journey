package NORMAL_ADVANCED.LESSONS.StackAndQueues_01;

import java.util.ArrayDeque;
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Стек - структура от данни, която подрежда своите данни на купчина
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        //добавяне - push
        stack.push(8);
        stack.push(10);
        stack.push(15);
        stack.push(20);

        //премахване - pop
        int removedElement = stack.pop();

        //вземане на последно добавения елемент - peek
        int lastAddedElement = stack.peek();

        //queue
        ArrayDeque<String> queue = new ArrayDeque<>();

        //добавяне - offer
        queue.offer("Marti");
        queue.offer("Desi");
        queue.offer("Vik");
        queue.offer("Ivan");

        //премахване - poll
        String name = queue.poll();

        //взимам първият елемент от опашката - peek
        String firstName = queue.peek();

    }
}
