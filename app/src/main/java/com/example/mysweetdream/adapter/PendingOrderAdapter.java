package com.example.mysweetdream.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mysweetdream.R;

import java.util.ArrayList;

public class PendingOrderAdapter extends RecyclerView.Adapter<PendingOrderAdapter.PendingOrderViewHolder> {


    private ArrayList<String> customerName;
    private ArrayList<String> Quantity;
    private ArrayList<Integer> foodImage;
    public PendingOrderAdapter(ArrayList<String> customerName, ArrayList<String> quantity, ArrayList<Integer> foodImage) {
        this.customerName = customerName;
        this.Quantity = quantity;
        this.foodImage = foodImage;
    }




    @NonNull
    @Override
    public PendingOrderAdapter.PendingOrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.pending_order_item, parent, false);
        return new PendingOrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PendingOrderAdapter.PendingOrderViewHolder holder, int position) {

        holder.customersName.setText(customerName.get(position));
        holder.foodItemsQuantity.setText(Quantity.get(position));
        holder.foodImagesView.setImageResource(foodImage.get(position));

       // Log.d("error", "get error position" + customerName.get(position));

        holder.acceptButton.setOnClickListener(v -> {
            if(holder.acceptButton.getText().toString().equals("Accept")){
                Toast.makeText(v.getContext(), "Item Accepted", Toast.LENGTH_SHORT).show();
                holder.acceptButton.setText("Dispatch");
            } else if (holder.acceptButton.getText().toString().equals("Dispatch")) {
                Toast.makeText(v.getContext(), "Item Dispatched", Toast.LENGTH_SHORT).show();
                removeItem(position);

            }
        });

    }

    private void removeItem(int position) {
        customerName.remove(position);
        foodImage.remove(position);
        Quantity.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, customerName.size());
    }

    @Override
    public int getItemCount() {
        return customerName.size();
    }

    public class PendingOrderViewHolder extends RecyclerView.ViewHolder {

       private TextView customersName, foodItemsQuantity;
       private ImageView foodImagesView;
       private AppCompatButton acceptButton;
        public PendingOrderViewHolder(@NonNull View itemView) {
            super(itemView);
            customersName = itemView.findViewById(R.id.customerName);
            foodItemsQuantity = itemView.findViewById(R.id.foodItemQuantity);
            foodImagesView = itemView.findViewById(R.id.foodImageView);
            acceptButton = itemView.findViewById(R.id.acceptButton);

        }
    }
}
