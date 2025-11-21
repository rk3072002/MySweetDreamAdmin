package com.example.mysweetdream;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mysweetdream.adapter.PendingOrderAdapter;

import java.util.ArrayList;

public class PendingOrderActivity extends AppCompatActivity {

    private RecyclerView pendingOrderItemRecyclerView;
    private PendingOrderAdapter pendingOrderAdapter;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pending_order);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        backButton = findViewById(R.id.backButton);

        //back to another activity
        backButton.setOnClickListener(v -> finish());

        ArrayList<String> customerName = new ArrayList<>();
        customerName.add("Mohit");
        customerName.add("Hemant");
        customerName.add("Suman");
        customerName.add("Neeraj");
        customerName.add("Bipul");

        ArrayList<String> foodQuantity = new ArrayList<>();
        foodQuantity.add("5");
        foodQuantity.add("8");
        foodQuantity.add("3");
        foodQuantity.add("4");
        foodQuantity.add("9");

        ArrayList<Integer>  foodImage = new ArrayList<>();

        foodImage.add(R.drawable.menu1);
        foodImage.add(R.drawable.menu1);
        foodImage.add(R.drawable.menu1);
        foodImage.add(R.drawable.menu1);
        foodImage.add(R.drawable.menu1);

        pendingOrderItemRecyclerView = findViewById(R.id.pendingOrderItemRecyclerView);
        pendingOrderItemRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        pendingOrderAdapter = new PendingOrderAdapter(customerName, foodQuantity, foodImage);
        pendingOrderItemRecyclerView.setAdapter(pendingOrderAdapter);

    }
}