package com.example.campusmarketplace;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ItemAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Item> items;

    public ItemAdapter(Context context, ArrayList<Item> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private class ViewHolder {
        TextView title, price;
        ImageView image;
        Button btnDelete;
        ImageButton btnShare;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_row, parent, false);

            holder = new ViewHolder();
            holder.title = convertView.findViewById(R.id.itemTitle);
            holder.price = convertView.findViewById(R.id.itemPrice);
            holder.image = convertView.findViewById(R.id.itemImage);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);
            holder.btnShare = convertView.findViewById(R.id.btnShare);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Item item = items.get(position);

        holder.title.setText(item.getTitle());
        holder.price.setText("Price: " + item.getPrice());

        if (item.getImageUri() != null) {
            holder.image.setImageURI(item.getImageUri());
        } else {
            holder.image.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        convertView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ItemDetailActivity.class);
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
            context.startActivity(intent);
        });

        holder.btnShare.setOnClickListener(v -> {
            String shareText = "Check out this item on Campus Marketplace:\n\n" +
                    "Item: " + item.getTitle() + "\n" +
                    "Price: " + item.getPrice() + "\n" +
                    "Contact Seller: " + item.getContact();

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            context.startActivity(Intent.createChooser(shareIntent, "Share Item via"));
        });

        if (item.isUserAdded()) {
            holder.btnDelete.setVisibility(View.VISIBLE);
            holder.btnDelete.setOnClickListener(v -> {
                MainActivity.itemList.remove(item);
                items.remove(item);
                MainActivity.saveItems(context);
                notifyDataSetChanged();
            });
        } else {
            holder.btnDelete.setVisibility(View.GONE);
        }
        return convertView;
    }
}