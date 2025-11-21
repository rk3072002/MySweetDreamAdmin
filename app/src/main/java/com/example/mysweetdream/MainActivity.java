package com.example.mysweetdream;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout addMenu, AllItemMenu, outForDelivery, profile, createNewUser;
    private TextView pendingOrderTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        pendingOrderTextView = findViewById(R.id.pendingOrderTextView);
        createNewUser = findViewById(R.id.createNewUser);
        profile = findViewById(R.id.profile);
        outForDelivery = findViewById(R.id.outForDelivery);
        AllItemMenu = findViewById(R.id.AllItemMenu);
        addMenu = findViewById(R.id.addMenu);
        
        addMenu.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddItemActivity.class);
            startActivity(intent);
        });
        AllItemMenu.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AllItemActivity.class);
            startActivity(intent);
        });

        outForDelivery.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, OutForDeliveryActivity.class);
            startActivity(intent);
        });
        profile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdminProfileActivity.class);
            startActivity(intent);
        });
        createNewUser.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreateUserActivity.class);
            startActivity(intent);
        });

        pendingOrderTextView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PendingOrderActivity.class);
            startActivity(intent);
        });
    }
}