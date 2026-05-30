package com.example.campusmarketplace;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ItemDetailActivity extends AppCompatActivity {

    TextView title, price, description, contact;
    ImageView image;
    Button btnContact, btnDelete, btnEdit;
    ImageButton btnShare, btnBack;
    LinearLayout layoutUserActions;

    String contactInfo;
    int position;
    boolean isUserAdded;
    ActivityResultLauncher<Intent> editItemLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail);

        title = findViewById(R.id.detailTitle);
        price = findViewById(R.id.detailPrice);
        contact = findViewById(R.id.detailContact);
        description = findViewById(R.id.detailDescription);
        image = findViewById(R.id.detailImage);
        btnContact = findViewById(R.id.btnContact);
        btnShare = findViewById(R.id.btnShareDetail);
        btnBack = findViewById(R.id.btnBackDetail);
        
        layoutUserActions = findViewById(R.id.layoutUserActions);
        btnDelete = findViewById(R.id.btnDelete);
        btnEdit = findViewById(R.id.btnEdit);

        Intent intent = getIntent();
        updateUI(intent);

        editItemLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String t = data.getStringExtra("title");
                        String p = data.getStringExtra("price");
                        String d = data.getStringExtra("description");
                        String c = data.getStringExtra("contact");
                        String cat = data.getStringExtra("category");
                        String uriStr = data.getStringExtra("imageUri");
                        Uri uri = (uriStr != null) ? Uri.parse(uriStr) : null;

                        if (position != -1 && position < MainActivity.itemList.size()) {
                            Item updatedItem = new Item(t, p, d, c, uri, true, cat);
                            MainActivity.itemList.set(position, updatedItem);
                            MainActivity.saveItems(this);
                            
                            title.setText(t);
                            price.setText(p);
                            contact.setText(c);
                            description.setText(d);
                            contactInfo = c;
                            if (uri != null) {
                                image.setImageURI(uri);
                            } else {
                                image.setImageResource(R.mipmap.ic_launcher);
                            }
                        }
                    }
                }
        );

        if (isUserAdded) {
            layoutUserActions.setVisibility(View.VISIBLE);
            
            btnDelete.setOnClickListener(v -> {
                if (position != -1 && position < MainActivity.itemList.size()) {
                    MainActivity.itemList.remove(position);
                    MainActivity.saveItems(this);
                    Toast.makeText(this, "Item deleted", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });

            btnEdit.setOnClickListener(v -> {
                if (position != -1 && position < MainActivity.itemList.size()) {
                    Item currentItem = MainActivity.itemList.get(position);
                    Intent editIntent = new Intent(this, EditItemActivity.class);
                    editIntent.putExtra("title", currentItem.getTitle());
                    editIntent.putExtra("price", currentItem.getPrice());
                    editIntent.putExtra("description", currentItem.getDescription());
                    editIntent.putExtra("contact", currentItem.getContact());
                    editIntent.putExtra("category", currentItem.getCategory());
                    if (currentItem.getImageUri() != null) {
                        editIntent.putExtra("imageUri", currentItem.getImageUri().toString());
                    }
                    editItemLauncher.launch(editIntent);
                }
            });
        } else {
            layoutUserActions.setVisibility(View.GONE);
        }

        btnContact.setOnClickListener(v -> {
            Intent contactIntent = new Intent(Intent.ACTION_DIAL);
            contactIntent.setData(Uri.parse("tel:" + contactInfo));
            startActivity(contactIntent);
        });

        btnShare.setOnClickListener(v -> {
            String shareText = "Check out this item on Campus Marketplace:\n\n" +
                    "Item: " + title.getText() + "\n" +
                    "Price: " + price.getText() + "\n" +
                    "Description: " + description.getText() + "\n" +
                    "Contact: " + contactInfo;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(shareIntent, "Share Item via"));
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void updateUI(Intent intent) {
        String t = intent.getStringExtra("title");
        String p = intent.getStringExtra("price");
        String d = intent.getStringExtra("description");
        contactInfo = intent.getStringExtra("contact");
        String imageUri = intent.getStringExtra("imageUri");
        isUserAdded = intent.getBooleanExtra("isUserAdded", false);
        position = intent.getIntExtra("position", -1);

        title.setText(t);
        price.setText(p);
        contact.setText(contactInfo);
        description.setText(d);

        if (imageUri != null) {
            image.setImageURI(Uri.parse(imageUri));
        } else {
            image.setImageResource(R.mipmap.ic_launcher);
        }
    }
}