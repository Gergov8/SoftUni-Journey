package Lessons.Lessons_05;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class demo_01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());
        //На ред 1. 23
        //       2. 47
        //       3. 14
        List<Integer> ages = new ArrayList<>();

        for (int i = 1; i <= n; i++) {

            int currentAge = Integer.parseInt(scanner.nextLine());

            ages.add(currentAge);
        }


       /* double[] arrayExample = Arrays.stream(Arrays.stream(scanner.nextLine().split(" ")).toArray())
                .map(Double::parseDouble)
                .toArray();*/

        List<Double> salaries = Arrays.stream(scanner.nextLine().split(" "))
                .map(Double::parseDouble).collect(Collectors.toList());

        //Важни предимства:
        // 1. Можем да преоразмеряваме (няма нужда да знаем колко броя елементи имаме)
        // 2. Списъка е по - функционален и може да бъде модифициран (по-гъвкав е)

        /*
        -->  List<String> names = new ArrayList<>(Arrays.asList("Martin", "Georgi", "Teodor", "Nikicha"));
        - Това горе е статичен списък

        1. Как да намерим дължината на списъка?
            - names.size() -> връща колко елемента има в списъка

        2. Как добавяме елементи?
            - names.add("A") -> добавя елемента "А" на последна позиция
            пример {
                   {
                   {
            List<String> names = new ArrayList<>(Arrays.asList("Martin", "Georgi", "Teodor", "Nikicha"))
            {Martin, Georgi, Teodor, Nikicha} -> така изглежда списъка преди добавянето на "А"

            names.add("A")

            {Martin, Georgi, Teodor, Nikicha, A} -> така изглежда списъка след добавянето на "А"
          }
          }
          }

            - names.add(1, "Georgi") -> добавя елемента "Georgi" позиция номер 2

            пример {
                   {
                   {
            List<String> names = new ArrayList<>(Arrays.asList("Martin", "Ivan"));
            {Martin, Ivan} -> така изглежда списъка преди добавянето на елемента "Georgi"

            names.add(1, "Georgi");
            {Martin, Georgi, Ivan} -> така изглежда списъка след като е добавен елемента "Georgi", като елементите с индекс по - висок от този на "Georgi" се изместват с едно на дясно (index + 1)

            System.out.println(names);
                   {
                   {
                   {

             - names.set(1, "Georgi") -> заменя елемента на индекс 1 с новонаписания
             пример {от {Martin, Ivan} -> {Martin, Georgi}}

         !!!СЪЩОТО ВАЖИ И ЗА INTEGER И DOUBLE!!!

        3. Премахване на елементи

          При метода names.remove() -> премахва първото срещнато число
             - numbers.remove(2) -> премахваме елемента на индекс 2
             - numbers.remove(Integer.ValueOf(3))) -> премахваме елемента, който е равен на 3
             - !!! ValueOf() - Важи само за Integer
             - !!! При Doubles и String приема и точно число или дума без ValueOf()

        4. Отпечатване

          4.1. for loop -> когато имаме задача да работим с позициите
          4.2. for each -> когато имаме задача да преминем през всички позиции от първа(0) до последна
          4.3. for each -> когато имаме задача да преминем през всички позиции от първа(0) до последна
          4.3  System.out.println(numbers.toString()); -> [10, 20, 30]
          4.3  System.out.println(String.join(", ", names)); -> names е списъка, който искаме да се принтира

        5. Други методи
          System.out.println(numbers.contains(100)); -> връща true or false, в зависимост от това дали елемента се съдържа в списъка
          System.out.println(numbers.isEmpty()); -> връща true or false, в зависимост от това дали списъкът е празен
          numbers.clear; -> премахва всички елементи от списъка
          numbers.indexOf(20); -> премахва всички елементи от списъка -> на кой индекс се намира елемента

         */

    }
}
