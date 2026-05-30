package com.example.campusmarketplace;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {

    ListView listView;
    TextView title;
    ImageButton btnBack;
    SearchView searchView;
    ArrayList<Item> filteredList = new ArrayList<>();
    ArrayList<Item> allItemsInCategory = new ArrayList<>();
    ItemAdapter adapter;
    String categoryName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        listView = findViewById(R.id.categoryListView);
        title = findViewById(R.id.categoryTitle);
        btnBack = findViewById(R.id.btnBackCategory);
        searchView = findViewById(R.id.searchView);

        categoryName = getIntent().getStringExtra("category");
        title.setText(categoryName);

        updateLists();

        adapter = new ItemAdapter(this, filteredList);
        listView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return false;
            }
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Item item = filteredList.get(position);
            Intent intent = new Intent(CategoryActivity.this, ItemDetailActivity.class);
            intent.putExtra("title", item.getTitle());
            intent.putExtra("price", item.getPrice());
            intent.putExtra("description", item.getDescription());
            intent.putExtra("contact", item.getContact());
            intent.putExtra("isUserAdded", item.isUserAdded());
            
            int actualPosition = MainActivity.itemList.indexOf(item);
            intent.putExtra("position", actualPosition);

            if (item.getImageUri() != null) {
                intent.putExtra("imageUri", item.getImageUri().toString());
            }

            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void updateLists() {
        allItemsInCategory.clear();
        for (Item item : MainActivity.itemList) {
            if (item.getCategory() != null && item.getCategory().equalsIgnoreCase(categoryName)) {
                allItemsInCategory.add(item);
            }
        }
        filteredList.clear();
        filteredList.addAll(allItemsInCategory);
    }

    private void filter(String text) {
        filteredList.clear();
        if (text.isEmpty()) {
            filteredList.addAll(allItemsInCategory);
        } else {
            text = text.toLowerCase();
            for (Item item : allItemsInCategory) {
                if (item.getTitle().toLowerCase().contains(text)) {
                    filteredList.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
    @Override
    protected void onResume() {
        super.onResume();

        updateLists();
        adapter.notifyDataSetChanged();
    }
}