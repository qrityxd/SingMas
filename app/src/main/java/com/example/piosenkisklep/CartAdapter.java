package com.example.piosenkisklep;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.InputStream;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends ArrayAdapter<Song> {
    private final OnItemRemovedListener listener;

    public interface OnItemRemovedListener {
        void onItemRemoved();
    }

    public CartAdapter(@NonNull Context context, @NonNull List<Song> songs, OnItemRemovedListener listener) {
        super(context, 0, songs);
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View itemView = (convertView != null) ? convertView : LayoutInflater.from(getContext()).inflate(R.layout.cart_item, parent, false);

        Song song = getItem(position);
        if (song != null) {
            TextView titleView = itemView.findViewById(R.id.song_title);
            TextView metaView = itemView.findViewById(R.id.song_meta);
            TextView priceView = itemView.findViewById(R.id.song_price);
            ImageView coverView = itemView.findViewById(R.id.song_cover);
            ImageButton removeBtn = itemView.findViewById(R.id.btn_remove);

            titleView.setText(song.title);
            metaView.setText(String.format("%s • %s", song.artist, song.category));
            priceView.setText(String.format(Locale.getDefault(), "%.2f zł", song.price));

            Drawable coverDrawable = loadFromAssets(song.coverArt);
            if (coverDrawable != null) {
                coverView.setImageDrawable(coverDrawable);
            } else {
                coverView.setImageResource(R.drawable.cover_placeholder);
            }

            removeBtn.setOnClickListener(v -> {
                CartManager.getInstance().removeSong(song);
                notifyDataSetChanged();
                if (listener != null) {
                    listener.onItemRemoved();
                }
            });
        }
        return itemView;
    }

    @Nullable
    private Drawable loadFromAssets(String fileName) {
        if (fileName == null || fileName.isEmpty()) return null;
        try (InputStream is = getContext().getAssets().open("cover_arts/" + fileName)) {
            return Drawable.createFromStream(is, null);
        } catch (Exception e) {
            return null;
        }
    }
}
