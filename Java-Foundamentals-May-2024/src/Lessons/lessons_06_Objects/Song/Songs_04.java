package Lessons.lessons_06_Objects.Song;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Songs_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        List<Songs> songs = new ArrayList<>();

        for (int i = 1; i <= n; i++) {

            String[] data = scanner.nextLine().split("_");

            String typeList = data[0];
            String name = data[1];
            String time = data[2];

            Songs currentSong = new Songs();

            currentSong.setTypeList(typeList);
            currentSong.setName(name);
            currentSong.setTime(time);

            songs.add(currentSong);

        }

        String typeListToShow = scanner.nextLine();

        if (typeListToShow.equals("all")) {
            for (Songs names:songs) {
                System.out.println(names.getName());
            }
        } else {
            for (Songs someSongs:songs) {
                if (someSongs.getTypeList().equals(typeListToShow)) {
                    System.out.println(someSongs.getName());
                }
            }
        }

    }
}
