package com.example.campusmarketplace;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btnAdd, btnLogout;
    CardView cardBooks, cardElectronics, cardAccessories, cardStudyTools;

    public static ArrayList<Item> itemList = new ArrayList<>();
    ActivityResultLauncher<Intent> addItemLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdd = findViewById(R.id.btnAdd);
        btnLogout = findViewById(R.id.btnLogout);
        cardBooks = findViewById(R.id.cardBooks);
        cardElectronics = findViewById(R.id.cardElectronics);
        cardAccessories = findViewById(R.id.cardAccessories);
        cardStudyTools = findViewById(R.id.cardStudyTools);

        loadItems(this);

        if (itemList.isEmpty()) {
            itemList.add(new Item("Calculus Book", "$10", "Used calculus textbook", "03 123 456", getUri("book0"), false, "Books"));
            itemList.add(new Item("Physics Book", "$12", "University physics book", "03 123 457", getUri("book1"), false, "Books"));
            itemList.add(new Item("Chemistry Notes", "$5", "Handwritten notes", "03 123 458", getUri("book2"), false, "Books"));
            itemList.add(new Item("English Grammar", "$8", "Grammar guide", "03 123 459", getUri("book3"), false, "Books"));
            itemList.add(new Item("Math Workbook", "$7", "Practice book", "03 123 460", getUri("book4"), false, "Books"));
            itemList.add(new Item("History Book", "$9", "World history", "03 123 461", getUri("book5"), false, "Books"));
            itemList.add(new Item("Programming Book", "$15", "Java basics", "03 123 462", getUri("book6"), false, "Books"));
            itemList.add(new Item("Biology Book", "$11", "Cell biology", "03 123 463", getUri("book7"), false, "Books"));
            itemList.add(new Item("Geography Atlas", "$10", "World maps", "03 123 464", getUri("book8"), false, "Books"));
            itemList.add(new Item("Literature Book", "$6", "Classic novels", "03 123 465", getUri("book9"), false, "Books"));
            itemList.add(new Item("Economics Book", "$13", "Microeconomics", "03 123 466", getUri("book10"), false, "Books"));
            itemList.add(new Item("Statistics Book", "$14", "Data analysis", "03 123 467", getUri("book11"), false, "Books"));
            itemList.add(new Item("Philosophy Book", "$9", "Thinking guide", "03 123 468", getUri("book12"), false, "Books"));
            itemList.add(new Item("Art Book", "$10", "Drawing basics", "03 123 469", getUri("book13"), false, "Books"));
            itemList.add(new Item("Law Book", "$20", "Legal studies", "03 123 470", getUri("book14"), false, "Books"));

            itemList.add(new Item("iPhone 11", "$250", "Good condition iPhone", "71 112 223", getUri("iphone"), false, "Electronics"));
            itemList.add(new Item("Samsung Galaxy", "$220", "Used phone", "71 112 224", getUri("used"), false, "Electronics"));
            itemList.add(new Item("Laptop Dell", "$400", "i5 laptop", "71 112 225", getUri("dell"), false, "Electronics"));
            itemList.add(new Item("MacBook Air", "$700", "Light laptop", "71 112 226", getUri("macbook"), false, "Electronics"));
            itemList.add(new Item("Charger Cable", "$5", "Fast charging", "71 112 227", getUri("cable"), false, "Electronics"));
            itemList.add(new Item("Power Bank", "$18", "10000mAh", "71 112 228", getUri("powerbank"), false, "Electronics"));
            itemList.add(new Item("Headphones", "$20", "Bass sound", "71 112 229", getUri("headphones"), false, "Electronics"));
            itemList.add(new Item("Bluetooth Speaker", "$25", "Portable sound", "71 112 230", getUri("speaker"), false, "Electronics"));
            itemList.add(new Item("USB Drive", "$8", "64GB storage", "71 112 231", getUri("usb"), false, "Electronics"));
            itemList.add(new Item("Monitor", "$120", "HD display", "71 112 232", getUri("monitor"), false, "Electronics"));
            itemList.add(new Item("Keyboard", "$15", "Mechanical", "71 112 233", getUri("keyboard"), false, "Electronics"));
            itemList.add(new Item("Mouse", "$10", "Wireless mouse", "71 112 234", getUri("mouse"), false, "Electronics"));
            itemList.add(new Item("Tablet", "$150", "Android tablet", "71 112 235", getUri("tablet1"), false, "Electronics"));
            itemList.add(new Item("Smart Watch", "$80", "Fitness watch", "71 112 236", getUri("watch"), false, "Electronics"));
            itemList.add(new Item("Router", "$30", "WiFi router", "71 112 237", getUri("router"), false, "Electronics"));

            itemList.add(new Item("Backpack", "$20", "Strong backpack", "76 444 555", getUri("backpack1"), false, "Accessories"));
            itemList.add(new Item("Wallet", "$10", "Leather wallet", "76 444 556", getUri("wallet"), false, "Accessories"));
            itemList.add(new Item("Watch", "$25", "Classic watch", "76 444 557", getUri("watch"), false, "Accessories"));
            itemList.add(new Item("Ring", "$12", "Fashion ring", "76 444 558", getUri("ring"), false, "Accessories"));
            itemList.add(new Item("Bracelet", "$8", "Simple bracelet", "76 444 559", getUri("bracelet"), false, "Accessories"));
            itemList.add(new Item("Necklace", "$15", "Gold chain", "76 444 560", getUri("necklace"), false, "Accessories"));
            itemList.add(new Item("Sunglasses", "$18", "UV protection", "76 444 561", getUri("sunglasses"), false, "Accessories"));
            itemList.add(new Item("Keychain", "$3", "Cute keychain", "76 444 562", getUri("keychain"), false, "Accessories"));
            itemList.add(new Item("Hat", "$9", "Summer hat", "76 444 563", getUri("hat"), false, "Accessories"));
            itemList.add(new Item("Bag Strap", "$6", "Replacement strap", "76 444 564", getUri("strap"), false, "Accessories"));
            itemList.add(new Item("Phone Case", "$7", "Shockproof case", "76 444 565", getUri("case"), false, "Accessories"));
            itemList.add(new Item("Earbuds", "$14", "Wireless earbuds", "76 444 566", getUri("earbuds"), false, "Accessories"));
            itemList.add(new Item("Lanyard", "$2", "ID holder", "76 444 567", getUri("lanyard"), false, "Accessories"));
            itemList.add(new Item("Badge", "$4", "Student badge", "76 444 568", getUri("badge"), false, "Accessories"));
            itemList.add(new Item("Coin Purse", "$5", "Mini wallet", "76 444 569", getUri("purse"), false, "Accessories"));

            itemList.add(new Item("Calculator", "$12", "Scientific calculator", "03 303 030", getUri("calculator1"), false, "Study Tools"));
            itemList.add(new Item("Highlighters Set", "$5", "Color set", "03 303 031", getUri("highlighter"), false, "Study Tools"));
            itemList.add(new Item("Ruler Set", "$3", "Geometry tools", "03 303 032", getUri("ruler"), false, "Study Tools"));
            itemList.add(new Item("Compass Tool", "$4", "Drawing compass", "03 303 033", getUri("compass"), false, "Study Tools"));
            itemList.add(new Item("Geometry Kit", "$10", "Full kit", "03 303 034", getUri("geometry"), false, "Study Tools"));
            itemList.add(new Item("Sticky Notes", "$2", "Reminder notes", "03 303 035", getUri("notes"), false, "Study Tools"));
            itemList.add(new Item("Pen Set", "$6", "Blue/black pens", "03 303 036", getUri("pens"), false, "Study Tools"));
            itemList.add(new Item("Pencil Case", "$5", "Storage case", "03 303 037", getUri("case1"), false, "Study Tools"));
            itemList.add(new Item("Whiteboard Marker", "$3", "Dry erase pen", "03 303 038", getUri("marker"), false, "Study Tools"));
            itemList.add(new Item("Notebook Pack", "$5", "5 notebooks", "03 303 039", getUri("notebook"), false, "Study Tools"));
            itemList.add(new Item("Flashcards", "$4", "Study cards", "03 303 040", getUri("flashcards"), false, "Study Tools"));
            itemList.add(new Item("Timer", "$7", "Study timer", "03 303 041", getUri("timer"), false, "Study Tools"));
            itemList.add(new Item("USB Drive", "$10", "64GB storage", "03 303 042", getUri("usb"), false, "Study Tools"));
            itemList.add(new Item("Binder Folder", "$6", "Document holder", "03 303 043", getUri("binder"), false, "Study Tools"));
            itemList.add(new Item("Stapler", "$5", "Paper stapler", "03 303 044", getUri("stapler"), false, "Study Tools"));
            saveItems(this);
        }

        addItemLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String title = data.getStringExtra("title");
                        String price = data.getStringExtra("price");
                        String description = data.getStringExtra("description");
                        String contact = data.getStringExtra("contact");
                        String category = data.getStringExtra("category");
                        String imageUriStr = data.getStringExtra("imageUri");

                        Uri imageUri = (imageUriStr != null) ? Uri.parse(imageUriStr) : null;

                        if (title != null && price != null) {
                            itemList.add(0, new Item(title, price, description, contact, imageUri, true, category));
                            saveItems(this);
                        }
                    }
                }
        );

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddItemActivity.class);
            addItemLauncher.launch(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        cardBooks.setOnClickListener(v -> openCategory("Books"));
        cardElectronics.setOnClickListener(v -> openCategory("Electronics"));
        cardAccessories.setOnClickListener(v -> openCategory("Accessories"));
        cardStudyTools.setOnClickListener(v -> openCategory("Study Tools"));
    }

    private void openCategory(String category) {
        Intent intent = new Intent(this, CategoryActivity.class);
        intent.putExtra("category", category);
        startActivity(intent);
    }

    private Uri getUri(String resourceName) {
        return Uri.parse("android.resource://" + getPackageName() + "/drawable/" + resourceName);
    }

    public static void saveItems(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CampusMarketplace", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        JSONArray jsonArray = new JSONArray();
        for (Item item : itemList) {
            try {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("title", item.getTitle());
                jsonObject.put("price", item.getPrice());
                jsonObject.put("description", item.getDescription());
                jsonObject.put("contact", item.getContact());
                jsonObject.put("imageUri", item.getImageUri() != null ? item.getImageUri().toString() : null);
                jsonObject.put("isUserAdded", item.isUserAdded());
                jsonObject.put("category", item.getCategory());
                jsonArray.put(jsonObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        editor.putString("item_list", jsonArray.toString());
        editor.apply();
    }

    public static void loadItems(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CampusMarketplace", MODE_PRIVATE);
        String json = sharedPreferences.getString("item_list", null);
        if (json != null) {
            itemList.clear();
            try {
                JSONArray jsonArray = new JSONArray(json);
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject jsonObject = jsonArray.getJSONObject(i);
                    String title = jsonObject.getString("title");
                    String price = jsonObject.getString("price");
                    String description = jsonObject.getString("description");
                    String contact = jsonObject.getString("contact");
                    String uriStr = jsonObject.optString("imageUri", null);
                    Uri uri = (uriStr != null && !uriStr.equals("null")) ? Uri.parse(uriStr) : null;
                    boolean isUserAdded = jsonObject.getBoolean("isUserAdded");
                    String category = jsonObject.getString("category");
                    itemList.add(new Item(title, price, description, contact, uri, isUserAdded, category));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
