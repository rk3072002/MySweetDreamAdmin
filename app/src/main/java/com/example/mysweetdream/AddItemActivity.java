package com.example.mysweetdream;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mysweetdream.db.FoodDbHelper;
import com.example.mysweetdream.model.AllMenu;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.IOException;
import java.util.UUID;

public class AddItemActivity extends AppCompatActivity {
private static final int IMAGE_PICK_CODE = 1000;

private ImageButton backButton;
private EditText foodName,foodPrice, foodDescription, foodIngredients;
private TextView selectImage;

private AppCompatButton addItemButton;

private ImageView selectedImage;

//SQLite db used instance
    private FoodDbHelper foodDbHelper;

    private Uri imageUri;

//firebase db only used for all comment box
//private DatabaseReference databaseReference;
//private StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        foodDescription = findViewById(R.id.foodDescription);
        foodIngredients = findViewById(R.id.foodIngredients);
        foodName = findViewById(R.id.foodName);
        foodPrice = findViewById(R.id.foodPrice);
        selectImage = findViewById(R.id.selectImage);
        selectedImage = findViewById(R.id.selectedImage);
        backButton = findViewById(R.id.backButton);
        addItemButton = findViewById(R.id.addItemButton);

        //SQLite db instance initialize
        foodDbHelper = new FoodDbHelper(this);

//        //Initialize firebase database and storage reference
//        databaseReference = FirebaseDatabase.getInstance().getReference("AllMenu");
//        storageReference = FirebaseStorage.getInstance().getReference();


        addItemButton.setOnClickListener(v -> {
            //firebase db use
           // addItemToDatabaseAndStorage();

            //SQLite db use this method
            addItemsSQLiteDatabase();
            finish();
        });


        backButton.setOnClickListener(v -> {
            finish();
        });

        selectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

            try {
                startActivityForResult(intent, IMAGE_PICK_CODE);

            }catch (Exception e){
                e.printStackTrace();
                Toast.makeText(this, "Error accessing recent directory", Toast.LENGTH_SHORT).show();
            }


        });
    }

    private void addItemsSQLiteDatabase() {
        String foodNames = foodName.getText().toString().trim();
        String foodPrices = foodPrice.getText().toString().trim();
        String foodDescriptions = foodDescription.getText().toString().trim();
        String foodIngredient = foodIngredients.getText().toString().trim();

        String foodImage;
        if(imageUri != null){
            foodImage = imageUri.toString();//store the path to the image
        }
        else{
            foodImage = "";//set a default value if no image is selected
        }

        AllMenu foodItem = new AllMenu(0, foodNames, foodPrices, foodDescriptions, foodIngredient, foodImage);

        long rowId = foodDbHelper.addFoodItem(foodItem);
        if(rowId != -1){
            Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show();
            finish();
        }else{
            Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show();
        }


    }

//    private void addItemToDatabaseAndStorage() {
//        String foodNames = foodName.getText().toString().trim();
//        String foodPrices = foodPrice.getText().toString().trim();
//        String foodDescriptions = foodDescription.getText().toString().trim();
//        String foodIngredient = foodIngredients.getText().toString().trim();
//
//        if(imageUri != null){
//            //generate a unique fileName for the image
//            String imageName = UUID.randomUUID().toString() + ".jpg";
//
//            //create a storage reference for the image
//            StorageReference imageRef = storageReference.child("foodImages/" + imageName);
//
//            //upload the image to firebase storage
//            imageRef.putFile(imageUri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//                @Override
//                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//
//                    //get the download url of the uploaded image
//                    imageRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
//                        @Override
//                        public void onSuccess(Uri uri) {
//                            String imageUrl = uri.toString();
//
//                            //create an AllMenu object with the food item and image url
//
//                            AllMenu allMenu = new AllMenu(foodNames, foodPrices,foodDescriptions, foodIngredient, imageUrl);
//
//                            // add the food item to the firebase realtime db
//
//                            databaseReference.push().setValue(allMenu).addOnCompleteListener(new OnCompleteListener<Void>() {
//                                @Override
//                                public void onComplete(@NonNull Task<Void> task) {
//                                    if(task.isSuccessful()){
//                                        Toast.makeText(AddItemActivity.this, "Item added successfully", Toast.LENGTH_SHORT).show();
//                                        finish();
//                                    }
//                                    else{
//                                        Toast.makeText(AddItemActivity.this, "Failed to add item", Toast.LENGTH_SHORT).show();
//                                    }
//                                }
//                            });
//                        }
//                    });
//                }
//            }).addOnFailureListener(new OnFailureListener() {
//                @Override
//                public void onFailure(@NonNull Exception e) {
//                    Toast.makeText(AddItemActivity.this, "Failed to upload image", Toast.LENGTH_SHORT).show();
//
//                }
//
//            });
//
//        }else{
//            Toast.makeText(AddItemActivity.this, "please select an image", Toast.LENGTH_SHORT).show();
//        }
//
//    }
//
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data){
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == IMAGE_PICK_CODE && resultCode == RESULT_OK && data != null){
            imageUri = data.getData();

            try{

                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                selectedImage.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }
}