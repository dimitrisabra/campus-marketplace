package com.example.campusmarketplace;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class AddItemActivity extends AppCompatActivity {

    ImageView imgItem;
    Button btnPickImage, btnTakePhoto, btnSave;
    EditText etTitle, etPrice, etDescription, etContact;
    Spinner spinnerCategory;
    Uri selectedImageUri;
    String[] categories = {"Books", "Electronics", "Accessories", "Study Tools"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        imgItem = findViewById(R.id.imgItem);
        btnPickImage = findViewById(R.id.btnPickImage);
        btnTakePhoto = findViewById(R.id.btnTakePhoto);
        btnSave = findViewById(R.id.btnSave);

        etTitle = findViewById(R.id.etTitle);
        etPrice = findViewById(R.id.etPrice);
        etDescription = findViewById(R.id.etDescription);
        etContact = findViewById(R.id.etContact);
        spinnerCategory = findViewById(R.id.spinnerCategory);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        btnPickImage.setOnClickListener(v -> {
            Intent pickIntent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            pickIntent.addCategory(Intent.CATEGORY_OPENABLE);
            pickIntent.setType("image/*");
            startActivityForResult(pickIntent, 102);
        });

        btnTakePhoto.setOnClickListener(v -> {
            Intent takePhotoIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(takePhotoIntent, 101);
        });

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String price = etPrice.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String contact = etContact.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();

            if (title.isEmpty() || price.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!price.startsWith("$")) {
                price = "$" + price;
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("title", title);
            resultIntent.putExtra("price", price);
            resultIntent.putExtra("description", description);
            resultIntent.putExtra("contact", contact);
            resultIntent.putExtra("category", category);

            if (selectedImageUri != null) {
                resultIntent.putExtra("imageUri", selectedImageUri.toString());
            }

            Toast.makeText(this, "Item saved", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 101 && data != null && data.getExtras() != null) {
                Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                if (bitmap != null) {
                    imgItem.setImageBitmap(bitmap);
                    selectedImageUri = saveImageToInternalStorage(bitmap);
                }
            } else if (requestCode == 102 && data != null) {
                selectedImageUri = data.getData();
                if (selectedImageUri != null) {
                    try {
                        getContentResolver().takePersistableUriPermission(
                                selectedImageUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION
                        );
                    } catch (SecurityException e) {
                        e.printStackTrace();
                    }
                    imgItem.setImageURI(selectedImageUri);
                }
            }
        }
    }
    private Uri saveImageToInternalStorage(Bitmap bitmap) {
        File file = new File(getFilesDir(), "item_" + System.currentTimeMillis() + ".jpg");
        try (FileOutputStream image = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, image);
            return Uri.fromFile(file);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}