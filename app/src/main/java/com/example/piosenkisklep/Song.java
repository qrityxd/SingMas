package com.example.piosenkisklep;

public class Song {
    public static final String CAROL = "Kolędy";
    public static final String POP = "Pop";

    public final String title;
    public final String artist;
    public final String category;
    public final double price;
    public final String coverArt;
    public final String audioFile;

    public Song(String title, String artist, String category, double price, String coverArt, String audioFile) {
        this.title = title;
        this.artist = artist;
        this.category = category;
        this.price = price;
        this.coverArt = coverArt;
        this.audioFile = audioFile;
    }

    public Song(String title, String artist, String category, double price, String coverArt) {
        this(title, artist, category, price, coverArt, coverArt.substring(0, coverArt.lastIndexOf('.')) + ".mp3");
    }
}
