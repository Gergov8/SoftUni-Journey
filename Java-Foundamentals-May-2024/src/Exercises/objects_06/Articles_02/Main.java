package Exercises.objects_06.Articles_02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Article> articleList = new ArrayList<>();
        String article = scanner.nextLine();

        int n = Integer.parseInt(scanner.nextLine());


            String[] articleParts = article.split(", ");
            String title = articleParts[0];
            String content = articleParts[1];
            String author = articleParts[2];

            Article articleData = new Article(title, content, author);

            articleList.add(articleData);

        for (int i = 1; i <= n; i++) {
            String command = scanner.nextLine();
            String[] commandParts = command.split(": ");
            String commandName = commandParts[0];
            String commandWork = commandParts[1];

            switch (commandName) {
                case "Edit" :
                    articleData.edit(commandWork);
                    break;
                case "ChangeAuthor" :
                    articleData.changeAuthor(commandWork);
                    break;
                case "Rename" :
                    articleData.rename(commandWork);
                    break;
            }
        }
        System.out.println(articleData);
    }
}
