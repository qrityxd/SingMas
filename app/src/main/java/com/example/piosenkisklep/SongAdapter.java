package com.example.piosenkisklep;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.InputStream;
import java.util.List;
import java.util.Locale;

public class SongAdapter extends ArrayAdapter<Song> {

    private int expandedPosition = -1;
    private int playingPosition = -1;
    private final PreviewPlayer previewPlayer = new PreviewPlayer();

    public SongAdapter(@NonNull Context context, @NonNull List<Song> songs) {
        super(context, 0, songs);
    }

    public void setExpandedPosition(int position) {
        if (expandedPosition == position) {
            expandedPosition = -1;
            if (playingPosition == position) {
                previewPlayer.stop();
                playingPosition = -1;
            }
        } else {
            expandedPosition = position;
            if (playingPosition != -1 && playingPosition != position) {
                previewPlayer.stop();
                playingPosition = -1;
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View itemView = (convertView != null) ? convertView : LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);

        itemView.setOnClickListener(v -> setExpandedPosition(position));

        Song song = getItem(position);
        if (song != null) {
            TextView titleView = itemView.findViewById(R.id.song_title);
            TextView metaView = itemView.findViewById(R.id.song_meta);
            TextView priceView = itemView.findViewById(R.id.song_price);
            ImageView coverView = itemView.findViewById(R.id.song_cover);
            ImageView playView = itemView.findViewById(R.id.song_play);
            ImageView stopView = itemView.findViewById(R.id.song_stop);
            Button addCartButton = itemView.findViewById(R.id.song_addCart);

            titleView.setText(song.title);
            metaView.setText(String.format("%s • %s", song.artist, song.category));
            priceView.setText(String.format(Locale.getDefault(), "%.2f zł", song.price));

            Drawable coverDrawable = loadFromAssets(song.coverArt);
            if (coverDrawable != null) {
                coverView.setImageDrawable(coverDrawable);
            } else {
                coverView.setImageResource(R.drawable.cover_placeholder);
            }

            boolean isExpanded = (position == expandedPosition);
            boolean isPlaying = (position == playingPosition);

            if (isExpanded) {
                coverView.setVisibility(View.GONE);
                priceView.setVisibility(View.GONE);
                addCartButton.setVisibility(View.VISIBLE);

                if (isPlaying) {
                    playView.setVisibility(View.GONE);
                    stopView.setVisibility(View.VISIBLE);
                } else {
                    playView.setVisibility(View.VISIBLE);
                    stopView.setVisibility(View.GONE);
                }
            } else {
                coverView.setVisibility(View.VISIBLE);
                priceView.setVisibility(View.VISIBLE);
                addCartButton.setVisibility(View.GONE);
                playView.setVisibility(View.GONE);
                stopView.setVisibility(View.GONE);
            }

            playView.setOnClickListener(v -> {
                playingPosition = position;
                previewPlayer.play(getContext(), "sample-10s.mp3", new PreviewPlayer.OnStateChangedListener() {
                    @Override
                    public void onPlaying() {
                        notifyDataSetChanged();
                    }

                    @Override
                    public void onStopped() {
                        if (playingPosition == position) {
                            playingPosition = -1;
                        }
                        notifyDataSetChanged();
                    }
                });
            });

            stopView.setOnClickListener(v -> {
                previewPlayer.stop();
                playingPosition = -1;
                notifyDataSetChanged();
            });

            addCartButton.setOnClickListener(v -> {
                CartManager.getInstance().addSong(song);
                android.widget.Toast.makeText(getContext(), "Dodano do koszyka: " + song.title, android.widget.Toast.LENGTH_SHORT).show();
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
