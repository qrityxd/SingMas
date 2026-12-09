package com.example.piosenkisklep;

import java.util.ArrayList;
import java.util.List;

public class SongsList {
    private static final List<Song> SONGS = new ArrayList<>();

    static {
        SONGS.add(new Song("Cicha noc", "Piotr Rubik", Song.CAROL, 2.99, "cicha_noc.png"));
        SONGS.add(new Song("Bóg się rodzi", "Golec uOrkiestra", Song.CAROL, 2.99, "bog_sie_rodzi.jpg"));
        SONGS.add(new Song("Lulajże, Jezuniu", "Studio Accantus", Song.CAROL, 3.49, "lulajze_jezuniu.jpg"));
        SONGS.add(new Song("Wśród nocnej ciszy", "Golec uOrkiestra", Song.CAROL, 2.49, "wsrod_nocnej_ciszy.jpg"));
        SONGS.add(new Song("Last Christmas", "Wham!", Song.POP, 4.99, "last_christmas.jpg"));
        SONGS.add(new Song("All I Want for Christmas", "Mariah Carey", Song.POP, 4.99, "all_i_want.jpg"));
        SONGS.add(new Song("Jingle Bell Rock", "Bobby Helms", Song.POP, 3.99, "jingle_bell_rock.jpg"));
    }

    public static List<Song> getByCategory(String category) {
        List<Song> result = new ArrayList<>();
        for (Song s : SONGS) {
            if (category == null || s.category.equals(category)) {
                result.add(s);
            }
        }
        return result;
    }
}
