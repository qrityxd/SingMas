package com.example.piosenkisklep;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final CartManager INSTANCE = new CartManager();
    private final List<Song> cartItems = new ArrayList<>();

    public static CartManager getInstance() {
        return INSTANCE;
    }

    public List<Song> getCartItems() {
        return cartItems;
    }

    public void addSong(Song song) {
        if (!cartItems.contains(song)) {
            cartItems.add(song);
        }
    }

    public void removeSong(Song song) {
        cartItems.remove(song);
    }

    public void clear() {
        cartItems.clear();
    }

    public double getTotalPrice() {
        double total = 0;
        for (Song song : cartItems) {
            total += song.price;
        }
        return total;
    }
}
