package com.example.campusmarketplace;

import android.net.Uri;

public class Item {

    private String title;
    private String price;
    private String description;
    private String contact;
    private Uri imageUri;
    private boolean isUserAdded;
    private String category;

    public Item(String title, String price, String description, String contact, Uri imageUri, boolean isUserAdded, String category) {
        this.title = title;
        this.price = price;
        this.description = description;
        this.contact = contact;
        this.imageUri = imageUri;
        this.isUserAdded = isUserAdded;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getContact() {
        return contact;
    }

    public Uri getImageUri() {
        return imageUri;
    }

    public boolean isUserAdded() {
        return isUserAdded;
    }

    public String getCategory() {
        return category;
    }
}