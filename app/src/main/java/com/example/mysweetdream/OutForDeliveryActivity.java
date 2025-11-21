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

import com.example.mysweetdream.adapter.DeliveryAdapter;

import java.util.ArrayList;

public class OutForDeliveryActivity extends AppCompatActivity {

    private RecyclerView outForDeliveryRecyclerView;

    private DeliveryAdapter deliveryAdapter;

    private ImageButton backButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_out_for_delivery);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> {
            finish();
        });



        ArrayList<String> customerNames = new ArrayList<>();
        customerNames.add("Hemant");
        customerNames.add("mohit");
        customerNames.add("Neeraj");

        ArrayList<String> customerStatus = new ArrayList<>();
        customerStatus.add("Received");
        customerStatus.add("Not Received");
        customerStatus.add("pending");




        outForDeliveryRecyclerView = findViewById(R.id.outForDeliveryRecyclerView);

        outForDeliveryRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        deliveryAdapter = new DeliveryAdapter(customerNames, customerStatus);
        outForDeliveryRecyclerView.setAdapter(deliveryAdapter);

    }
}