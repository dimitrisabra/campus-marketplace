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

public class EditItemActivity extends AppCompatActivity {

    ImageView imgItem;
    Button btnPickImage, btnTakePhoto, btnUpdate;
    EditText etTitle, etPrice, etDescription, etContact;
    Spinner spinnerCategory;

    Uri selectedImageUri;
    String[] categories = {"Books", "Electronics", "Accessories", "Study Tools"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_item);

        imgItem = findViewById(R.id.imgItemEdit);
        btnPickImage = findViewById(R.id.btnPickImageEdit);
        btnTakePhoto = findViewById(R.id.btnTakePhotoEdit);
        btnUpdate = findViewById(R.id.btnUpdate);

        etTitle = findViewById(R.id.etTitleEdit);
        etPrice = findViewById(R.id.etPriceEdit);
        etDescription = findViewById(R.id.etDescriptionEdit);
        etContact = findViewById(R.id.etContactEdit);
        spinnerCategory = findViewById(R.id.spinnerCategoryEdit);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        Intent intent = getIntent();
        etTitle.setText(intent.getStringExtra("title"));
        String price = intent.getStringExtra("price");
        if (price != null && price.startsWith("$")) price = price.substring(1);
        etPrice.setText(price);
        etDescription.setText(intent.getStringExtra("description"));
        etContact.setText(intent.getStringExtra("contact"));

        String category = intent.getStringExtra("category");
        for (int i = 0; i < categories.length; i++) {
            if (categories[i].equals(category)) {
                spinnerCategory.setSelection(i);
                break;
            }
        }

        String imageUriStr = intent.getStringExtra("imageUri");
        if (imageUriStr != null) {
            selectedImageUri = Uri.parse(imageUriStr);
            imgItem.setImageURI(selectedImageUri);
        }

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

        btnUpdate.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String p = etPrice.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String contact = etContact.getText().toString().trim();
            String cat = spinnerCategory.getSelectedItem().toString();

            if (title.isEmpty() || p.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!p.startsWith("$")) {
                p = "$" + p;
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("title", title);
            resultIntent.putExtra("price", p);
            resultIntent.putExtra("description", description);
            resultIntent.putExtra("contact", contact);
            resultIntent.putExtra("category", cat);
            if (selectedImageUri != null) {
                resultIntent.putExtra("imageUri", selectedImageUri.toString());
            }

            Toast.makeText(this, "Item updated", Toast.LENGTH_SHORT).show();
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
                        getContentResolver().takePersistableUriPermission(selectedImageUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION);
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
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, image);
            return Uri.fromFile(file);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}