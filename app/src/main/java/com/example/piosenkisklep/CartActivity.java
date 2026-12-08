package com.example.piosenkisklep;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private CartAdapter adapter;
    private TextView cartEmptyView;
    private TextView cartTotalView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Button toolShopBtn = findViewById(R.id.tool_shopBtn);
        Button toolCartBtn = findViewById(R.id.tool_cartBtn);

        if (toolShopBtn != null) {
            toolShopBtn.setOnClickListener(v -> {
                Intent intent = new Intent(CartActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            });
        }

        if (toolCartBtn != null) {
            toolCartBtn.setOnClickListener(v -> {
                Intent intent = new Intent(CartActivity.this, CartActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            });
        }

        ListView cartListView = findViewById(R.id.cart_list);
        cartEmptyView = findViewById(R.id.cart_empty);
        cartTotalView = findViewById(R.id.cart_total);
        Button buyButton = findViewById(R.id.cart_buy);

        adapter = new CartAdapter(this, CartManager.getInstance().getCartItems(), this::updateCartUI);
        cartListView.setAdapter(adapter);

        buyButton.setOnClickListener(v -> {
            if (CartManager.getInstance().getCartItems().isEmpty()) {
                Toast.makeText(this, "Koszyk jest pusty", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Zamówienie złożone! Dziękujemy.", Toast.LENGTH_LONG).show();
                CartManager.getInstance().clear();
                adapter.notifyDataSetChanged();
                updateCartUI();
            }
        });

        updateCartUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            updateCartUI();
        }
    }

    private void updateCartUI() {
        double total = CartManager.getInstance().getTotalPrice();
        cartTotalView.setText(String.format(Locale.getDefault(), "Razem: %.2f zł", total));
        if (CartManager.getInstance().getCartItems().isEmpty()) {
            cartEmptyView.setVisibility(View.VISIBLE);
        } else {
            cartEmptyView.setVisibility(View.GONE);
        }
    }
}