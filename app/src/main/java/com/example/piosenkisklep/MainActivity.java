package com.example.piosenkisklep;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private SongAdapter adapter;
    private final List<Song> displayedSongs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button toolShopBtn = findViewById(R.id.tool_shopBtn);
        Button toolCartBtn = findViewById(R.id.tool_cartBtn);

        if (toolShopBtn != null) {
            toolShopBtn.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            });
        }

        if (toolCartBtn != null) {
            toolCartBtn.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, CartActivity.class);
                startActivity(intent);
            });
        }

        ListView songListView = findViewById(R.id.song_list);
        RadioGroup filterGroup = findViewById(R.id.shop_filterGroup);
        ImageButton btnFilter = findViewById(R.id.btn_filter);

        displayedSongs.addAll(SongsList.getByCategory(null));
        adapter = new SongAdapter(this, displayedSongs);
        songListView.setAdapter(adapter);

        btnFilter.setOnClickListener(v ->
            filterGroup.setVisibility(filterGroup.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE)
        );

        filterGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String category;
            if (checkedId == R.id.shop_filterCarols) {
                category = Song.CAROL;
            } else if (checkedId == R.id.shop_filterPop) {
                category = Song.POP;
            } else {
                category = null;
            }

            displayedSongs.clear();
            displayedSongs.addAll(SongsList.getByCategory(category));
            adapter.notifyDataSetChanged();
        });
    }
}
