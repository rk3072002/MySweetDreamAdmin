package com.example.mysweetdream;



import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mysweetdream.db.UserDbHelper;
import com.example.mysweetdream.model.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


import java.util.Arrays;
import java.util.List;

public class SignUpActivity extends AppCompatActivity {
    private AppCompatButton createAccountBtn;
    private EditText passwordEdtTxt, emailEdtTxt, nameOfRestaurantEdtTxt, nameOfOwnerEdtTxt;
    private TextInputLayout locationInputTxt;
    private AutoCompleteTextView locationList;
    private TextView alreadyHaveAccount;

    //sqlite Database Helper instance
    private UserDbHelper dbHelper;



    //firebase authentication instance

//    private FirebaseAuth mAuth;
//    private DatabaseReference databaseReference;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //initialize ui component
        nameOfOwnerEdtTxt = findViewById(R.id.nameOfOwnerEdtTxt);
        nameOfRestaurantEdtTxt = findViewById(R.id.nameOfRestaurantEdtTxt);
        emailEdtTxt = findViewById(R.id.emailEdtTxt);
        passwordEdtTxt = findViewById(R.id.passwordEdtTxt);
        createAccountBtn = findViewById(R.id.createAccountBtn);
        alreadyHaveAccount = findViewById(R.id.alreadyHaveAccount);
        locationInputTxt = findViewById(R.id.locationInputTxt);
        locationInputTxt.setEndIconDrawable(R.drawable.arrow_circle_down);

        //initialize SQLite Database Helper
        dbHelper = new UserDbHelper(this);


        //initialize firebaseAuth
       // mAuth = FirebaseAuth.getInstance();


        //already account
        alreadyHaveAccount.setOnClickListener(v -> {
            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
            startActivity(intent);
        });

        //list of location
        locationList = findViewById(R.id.locationList);
        List<String> location = Arrays.asList("Jaipur", "Delhi", "Kolkata", "Mumbai");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, location);
        locationList.setAdapter(adapter);


        //store data in firebase, we can create account
        createAccountBtn.setOnClickListener(v -> {

            //SQLite use db
            createUserAccount();


            //firebase account crate

            //registerUser();

        });
    }

    private void createUserAccount() {
        String location = locationList.getText().toString().trim();
        String ownerName = nameOfOwnerEdtTxt.getText().toString().trim();
        String restaurantName = nameOfRestaurantEdtTxt.getText().toString().trim();
        String email = emailEdtTxt.getText().toString().trim();
        String password = passwordEdtTxt.getText().toString().trim();

        //Validate input fields
        if(TextUtils.isEmpty(ownerName) || TextUtils.isEmpty(restaurantName) || TextUtils.isEmpty(email) || TextUtils.isEmpty(password)){
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        //check if the user already exists
        if(dbHelper.isUserExists(email)){
            Toast.makeText(this, "Your account is already registered", Toast.LENGTH_SHORT).show();
        }else {

            //Add User to the database

            long rowId = dbHelper.addUser(location, ownerName, restaurantName, email, password);

            if (rowId != -1) {

                //message
                Toast.makeText(this, "User Created Successfully", Toast.LENGTH_SHORT).show();

                //redirect to login page
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this, "Failed to create account", Toast.LENGTH_SHORT).show();

                //log
                Log.d("database", "Failed to create account");
            }
        }
    }
//firebase code

//    private void registerUser() {
//
//        String email = emailEdtTxt.getText().toString().trim();
//        String password = passwordEdtTxt.getText().toString().trim();
//        String nameOfRestaurant = nameOfRestaurantEdtTxt.getText().toString().trim();
//        String nameOfOwner = nameOfOwnerEdtTxt.getText().toString().trim();
//        //String location = locationList.getText().toString().trim();
//
//        if (TextUtils.isEmpty(email)) {
//            emailEdtTxt.setError("Email is required!");
//            return;
//        }
//        if (TextUtils.isEmpty(password)) {
//            passwordEdtTxt.setError("password is required!");
//            return;
//        }
//        if (password.length() < 6) {
//            passwordEdtTxt.setError("password must be at least 6 characters!");
//            return;
//        }
//        if (TextUtils.isEmpty(nameOfRestaurant) || TextUtils.isEmpty(nameOfOwner)) {
//            Toast.makeText(SignUpActivity.this, "All filed must be fill!", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        //create user in firebase authentication
////        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
////            if (task.isSuccessful()){
////
////
////                //present user obtain uid
////
////                String UserId = mAuth.getCurrentUser().getUid();
////
////                // Save additional user details to Realtime Database
////                User user  = new User(nameOfOwner, nameOfRestaurant, email, password);
////
////                //data save in Real time database
////
////                databaseReference.push().child(UserId).setValue(user).addOnCompleteListener(dbTask -> {
////
////                    if(dbTask.isSuccessful()){
////                        Toast.makeText(SignUpActivity.this, "Account Create Successfully", Toast.LENGTH_SHORT).show();
////
////                        // Redirect to LoginActivity
////                        Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
////                        startActivity(intent);
////
////                        finish();
////                    }
////                    else {
////                        Toast.makeText(SignUpActivity.this, "Failed to save user data!", Toast.LENGTH_SHORT).show();
////                    }
////                });
////            }
////            else {
////                Toast.makeText(SignUpActivity.this, "Registration Failed!", Toast.LENGTH_SHORT).show();
////
////                Log.d("Account", "Create Account Fail", task.getException());
////            }
////        });
////    }
//
//        //copy new Register page create
//
//        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
//            @Override
//            public void onComplete(@NonNull Task<AuthResult> task) {
//
//
//                {
//                    if (task.isSuccessful()) {
//
//
//                        FirebaseUser user = mAuth.getCurrentUser();
//                        if (user != null) {
//
//                            savedUserToDatabase(user, nameOfRestaurant, nameOfOwner);
//                            navigateToMainActivity(nameOfOwner);
//                        } else {
//                            Toast.makeText(SignUpActivity.this, "Registration Failed!", Toast.LENGTH_SHORT).show();
//
//                            Log.d("Account", "Create Account Fail", task.getException());
//                        }
//
//                    } else {
//                        Toast.makeText(SignUpActivity.this, "Registration Failed!", Toast.LENGTH_SHORT).show();
//
//                        Log.d("Account", "Create Account Fail", task.getException());
//                    }
//                }
//            }
//        });
//
//    }
//        private void savedUserToDatabase (FirebaseUser user, String restaurantName, String ownerName)
//        {
//            //Create new User object with the required details
//           // User newUser = new User(user.getDisplayName(), "Restaurant Name", user.getEmail(), "password");
//           User newUser = new User(restaurantName, ownerName, user.getEmail());
//            //initialize databaseReference
//
//            databaseReference = FirebaseDatabase.getInstance().getReference("Users");
//            databaseReference.child(user.getUid()).setValue(newUser).addOnCompleteListener(task -> {//.child("user")
//
//                if (task.isSuccessful()) {
//                    Log.d("Database", "User saved successfully");
//                } else {
//                    Log.e("Database", "Error saving user", task.getException());
//                }
//
//            });
//
//        }
//        private void navigateToMainActivity (String ownerName){
//            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
//            intent.putExtra("owner_name", ownerName);
//            startActivity(intent);
//            finish();
//        }
    }
