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

import com.example.mysweetdream.adapter.MenuItemAdapter;
import com.example.mysweetdream.db.FoodDbHelper;
import com.example.mysweetdream.model.AllMenu;

import java.util.ArrayList;
import java.util.List;

public class AllItemActivity extends AppCompatActivity {

    private RecyclerView recyclerView;

    private MenuItemAdapter allItemAdapter;


   private ImageButton backButton;

   private FoodDbHelper foodDbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_all_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
              Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> {
            finish();
        });

        //initialize SQLite db helper
        foodDbHelper = new FoodDbHelper(this);

//        ArrayList<String> itemNames = new ArrayList<>();
//        itemNames.add("Momo");
//        itemNames.add("Pau");
//        itemNames.add("Milk");
//
//        ArrayList<String> itemPrice = new ArrayList<>();
//        itemPrice.add("$5");
//        itemPrice.add("$4");
//        itemPrice.add("$10");
//
//        ArrayList<Integer> itemImages = new ArrayList<>();
//        itemImages.add(R.drawable.menu1);
//        itemImages.add(R.drawable.menu1);
//        itemImages.add(R.drawable.menu1);


        //Fetch data from SQLite db
        List<AllMenu> foodItems = foodDbHelper.getAllFoodItems();

        //update adapter with fetched data

      allItemAdapter = new MenuItemAdapter(foodItems);





        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

       // allItemAdapter = new MenuItemAdapter(itemNames, itemPrice, itemImages);
        recyclerView.setAdapter(allItemAdapter);


    }
}