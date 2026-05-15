package com.mikeshaggy.task1;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ShoppingListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping_list);

        Button btnBack = findViewById(R.id.btnBackShopping);
        btnBack.setOnClickListener(v -> finish());

        List<ShoppingItem> items = new ArrayList<>(Arrays.asList(
                new ShoppingItem("Płatki owsiane"),
                new ShoppingItem("Banan"),
                new ShoppingItem("Jogurt grecki"),
                new ShoppingItem("Jagody"),
                new ShoppingItem("Masło orzechowe"),
                new ShoppingItem("Miód")
        ));

        RecyclerView recyclerView = findViewById(R.id.rvShoppingList);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.addItemDecoration(
                new DividerItemDecoration(this, layoutManager.getOrientation()));
        recyclerView.setAdapter(new ShoppingAdapter(items));
    }
}
