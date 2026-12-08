package com.example.piosenkisklep;

public class Song {
    public static final String CAROL = "Kolędy";
    public static final String POP = "Pop";

    public final String title;
    public final String artist;
    public final String category;
    public final double price;
    public final String coverArt;

    public Song(String title, String artist, String category, double price, String coverArt) {
        this.title = title;
        this.artist = artist;
        this.category = category;
        this.price = price;
        this.coverArt = coverArt;
    }
}
