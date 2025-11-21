package com.example.mysweetdream.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.request.RequestOptions;
import com.example.mysweetdream.R;
import com.example.mysweetdream.model.AllMenu;

import java.util.ArrayList;
import java.util.List;

import com.bumptech.glide.Glide;

public class MenuItemAdapter extends RecyclerView.Adapter<MenuItemAdapter.AddItemViewHolder> {
//    private ArrayList<String> itemNames;
//    private ArrayList<String> itemPrices;
//    private ArrayList<Integer> itemImages;
//

    //// use List of AllMenu objects instead of separate arrays
    private List<AllMenu> foodItems;

    public MenuItemAdapter(List<AllMenu> foodItems){
        this.foodItems = foodItems;
    }

//    public MenuItemAdapter(ArrayList<String> itemNames, ArrayList<String> itemPrices, ArrayList<Integer> itemImages) {
//        this.itemNames = itemNames;
//        this.itemPrices = itemPrices;
//        this.itemImages = itemImages;
//    }




    @NonNull
    @Override
    public MenuItemAdapter.AddItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_item, parent, false);
        return new AddItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddItemViewHolder holder, int position) {
//        holder.foodName.setText(itemNames.get(position));
//        holder.foodPrice.setText(itemPrices.get(position));
//        holder.foodImageView.setImageResource(itemImages.get(position));



        ////get the AllMenu object at the current position
        AllMenu foodItem = foodItems.get(position);

        //set the text and image for the current item
        holder.foodName.setText(foodItem.getFoodName());
        holder.foodPrice.setText(foodItem.getFoodPrice());



        //set the image using or Load image using Glide
        Glide.with(holder.itemView.getContext())
                        .load(foodItem.getFoodImage())
                //Load image from file path
                        .apply(new RequestOptions()
                        .placeholder(R.drawable.menu1)
               //Optional placeholders image
                        .error(R.drawable.error))
               //Optional error image
                       .into(holder.foodImageView);


        holder.plusImageButton.setOnClickListener(v -> {
            int quantity = Integer.parseInt(holder.ItemQuantity.getText().toString());
            quantity++;
            holder.ItemQuantity.setText(String.valueOf(quantity));
        });

        holder.minusImageButton.setOnClickListener(v -> {
            int quantity = Integer.parseInt(holder.ItemQuantity.getText().toString());
            if (quantity > 0) {
                quantity--;
                holder.ItemQuantity.setText(String.valueOf(quantity));
            }
        });
      holder.trashImageButton.setOnClickListener(v -> {
//          itemNames.remove(position);
//          itemPrices.remove(position);
//          itemImages.remove(position);

          foodItems.remove(position);
          notifyItemRemoved(position);
          //notifyItemRangeChanged(position, itemNames.size());
          //notifyDataSetChanged();
          notifyItemRangeChanged(position, foodItems.size());
      });

    }

    @Override
    public int getItemCount() {
        //return itemNames.size();

        return foodItems.size();
    }

    public class AddItemViewHolder extends RecyclerView.ViewHolder {
        private TextView foodName, foodPrice, ItemQuantity;
        private ImageView foodImageView;

        private ImageButton plusImageButton, minusImageButton, trashImageButton;

        public AddItemViewHolder(@NonNull View itemView) {
            super(itemView);

            foodName = itemView.findViewById(R.id.foodName);
            foodPrice = itemView.findViewById(R.id.foodPrice);
            ItemQuantity = itemView.findViewById(R.id.ItemQuantity);
            foodImageView = itemView.findViewById(R.id.foodImageView);
            plusImageButton = itemView.findViewById(R.id.plusImageButton);
            minusImageButton = itemView.findViewById(R.id.minusImageButton);
            trashImageButton = itemView.findViewById(R.id.trashImageButton);

        }
    }
}