package com.example.mysweetdream.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mysweetdream.R;

import java.util.ArrayList;

public class DeliveryAdapter extends RecyclerView.Adapter<DeliveryAdapter.OutForDeliveryViewHolder> {

    private ArrayList<String> customerName;
    private ArrayList<String> itemReceived;


    public DeliveryAdapter(ArrayList<String> customerName, ArrayList<String> itemReceived) {
        this.customerName = customerName;
        this.itemReceived = itemReceived;

    }

    @NonNull
    @Override
    public DeliveryAdapter.OutForDeliveryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.delivery_item, parent, false);
        return new OutForDeliveryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DeliveryAdapter.OutForDeliveryViewHolder holder, int position) {

        holder.customersName.setText(customerName.get(position));
        String status = itemReceived.get(position);

        switch (status){
            case "Received":
                holder.itemsReceived.setText(status);
                holder.itemsReceived.setTextColor(Color.GREEN);
                holder.cardsDeliveryColors.setCardBackgroundColor(Color.RED);
                break;

            case "Not Received":
                holder.itemsReceived.setText(status);
                holder.itemsReceived.setTextColor(Color.RED);
                holder.cardsDeliveryColors.setCardBackgroundColor(Color.GREEN);
                break;

            case "Pending":
                holder.itemsReceived.setText(status);
                holder.itemsReceived.setTextColor(Color.YELLOW);
                holder.cardsDeliveryColors.setCardBackgroundColor(Color.YELLOW);
                break;


        }

    }

    @Override
    public int getItemCount() {
        return customerName.size();
    }

    public class OutForDeliveryViewHolder extends RecyclerView.ViewHolder {

        private TextView customersName, itemsReceived;
        private CardView cardsDeliveryColors;

        public OutForDeliveryViewHolder(@NonNull View itemView) {
            super(itemView);

            customersName = itemView.findViewById(R.id.customerName);
            itemsReceived = itemView.findViewById(R.id.itemReceived);
            cardsDeliveryColors = itemView.findViewById(R.id.cardDeliveryColor);

        }
    }
}
