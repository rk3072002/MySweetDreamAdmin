package com.example.mysweetdream;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
import com.facebook.CallbackManager;
import com.facebook.FacebookSdk;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;

import com.example.mysweetdream.model.User;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class LoginActivity extends AppCompatActivity {
    private EditText emailEdtTxt,passwordEdtTxt;
    private AppCompatButton googleBtn,facebookBtn,loginBtn;

    // facebook sign in
   // private CallBackManager callBackManager;


    //google sign in

    private static final int RC_SIGN_IN = 9001;
    private GoogleSignInClient mGoogleSignInClient;


    private TextView don_tHaveAccountBtn;

    //firebase authentication instance

    //private FirebaseAuth mAuth;

    //SQLite Authentication instance
    private UserDbHelper dbHelper;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        //initialize firebaseAuth
        //mAuth = FirebaseAuth.getInstance();

        //Initialize SQLite Database Helper
        dbHelper = new UserDbHelper(this);



        //initialize ui component
        emailEdtTxt = findViewById(R.id.emailEdtTxt);
        passwordEdtTxt = findViewById(R.id.passwordEdtTxt);
        loginBtn = findViewById(R.id.loginBtn);
        googleBtn = findViewById(R.id.googleBtn);
        facebookBtn = findViewById(R.id.facebookBtn);
        don_tHaveAccountBtn = findViewById(R.id.don_tHaveAccountBtn);

        don_tHaveAccountBtn.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(intent);
        });


        facebookBtn.setOnClickListener(v -> signInWithFacebook());

        //Google sign in option
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
               // .requestIdToken(getString(R.string.default_web_client_id))//<string name="default_web_client_id">YOUR_WEB_CLIENT_ID</string> 0r .requestIdToken("default_web_client_id")

                .requestIdToken("default_web_client_id")
                .requestEmail()
                .build();
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        Log.d("GoogleSignIn", "Client ID: " + "default_web_client_id");


        //google sign in button click

        googleBtn.setOnClickListener(v -> signInWithGoogle());




        loginBtn.setOnClickListener(v -> {

        //firebase and SQLite db function call will be here

            loginUser();


        });
    }

    private void signInWithFacebook() {
    }
    //SQLite Database function

    private void loginUser() {
        String email = emailEdtTxt.getText().toString().trim();
        String password = passwordEdtTxt.getText().toString().trim();

        if(dbHelper.isUserExists(email)){
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }
        else{
            long rowId = dbHelper.addUser("", "", "", email, password);
            if(rowId != -1){
                Toast.makeText(this, "Account created Successfully", Toast.LENGTH_SHORT).show();
                //navigate to MainActivity
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
            else{
                Toast.makeText(this, "Failed to create account", Toast.LENGTH_SHORT).show();
            }
            Log.d("database", "Failed to create account");
        }
    }







    // google sign in function in firebase and SQLite

    private void signInWithGoogle() {
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        startActivityForResult(signInIntent, RC_SIGN_IN);
    }




        @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode, resultCode, data);



        // Google sign in result

        if(requestCode == RC_SIGN_IN){
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);

            try{
                GoogleSignInAccount account = task.getResult(ApiException.class);
                if(account != null){
                    firebaseAuthWithGoogle(account.getIdToken());
                }
            } catch (ApiException e) {
                Toast.makeText(this, "Google Sign In Failed", Toast.LENGTH_SHORT).show();

                Log.e("Google Sign In", "Error:"+e.getMessage());
            }
        }
    }


    private void firebaseAuthWithGoogle(String idToken) {


        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);

        //SQLite Authentication method call will be here
        Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(getIntent());

        try{
            GoogleSignInAccount account = task.getResult(ApiException.class);
            String email = account.getEmail();

            if(dbHelper.isUserExists(email)){
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
                //Optional : finish LoginActivity to prevent going back to it

            }
            else{
                long rowId = dbHelper.addUser("", "", "", email, "");
                //Empty password for now
                if(rowId != -1){
                    Toast.makeText(this, "Account Create Successfully", Toast.LENGTH_SHORT).show();
                    //Navigate to MainActivity after successful account creation
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }
                else{
                    Toast.makeText(this, "Failed to create account", Toast.LENGTH_SHORT).show();
                }
            }
        }catch (ApiException e){
            Log.w("LoginActivity", "Google Sign in failed", e);
        }

    }


        //// firebase authentication google sign in method
//        mAuth.signInWithCredential(credential).addOnCompleteListener(this, task -> {
////If you're using Firebase Authentication
//
//
//            if(task.isSuccessful()){
//                FirebaseUser user = mAuth.getCurrentUser();
//
//                savedUserToDatabase(user);
//
//                navigateToMainActivity(user.getEmail());
//
//            }else {
//                Toast.makeText(LoginActivity.this, "Authentication Failed", Toast.LENGTH_SHORT).show();
//
//                Log.d("Database", "Error:", task.getException());
//            }
//        });
//    }

        //// Login user method  with firebase

//    private void loginUser() {
//        String email = emailEdtTxt.getText().toString().trim();
//        String password = passwordEdtTxt.getText().toString().trim();
//
//        if(email.isEmpty()){
//            emailEdtTxt.setError("Email is required!");
//            emailEdtTxt.requestFocus();
//            return;
//        }
//
//        if(password.isEmpty()){
//            passwordEdtTxt.setError("Password is required!");
//            passwordEdtTxt.requestFocus();
//            return;
//        }
//
//        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
//            if(task.isSuccessful()){
//
//                Toast.makeText(LoginActivity.this, "Login Successfully", Toast.LENGTH_SHORT).show();
//
//              //  Intent intent = new Intent(LoginActivity.this, MainActivity.class);
//              //  startActivity(intent);
//                navigateToMainActivity(email);
//
//            }
//            else{
//               // Toast.makeText(LoginActivity.this, "Login Failed", Toast.LENGTH_SHORT).show();
//
//                registerUser(email, password);
//               // Log.d("Login Account", "Login Account Failed", task.getException());
//            }
//        });
//    }
//
//    private void registerUser(String email, String password) {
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
//                            savedUserToDatabase(user);
//                            Toast.makeText(LoginActivity.this, "Registration successfully", Toast.LENGTH_SHORT).show();
//                            navigateToMainActivity(email);
//
//                        } else {
//
//
//                            Toast.makeText(LoginActivity.this, "Registration Failed!", Toast.LENGTH_SHORT).show();
//
//
//                            Log.d("Account", "Create Account Fail", task.getException());
//                        }
//
//                    } else {
//                        Toast.makeText(LoginActivity.this, "Registration Failed!", Toast.LENGTH_SHORT).show();
//
//                        Log.d("Account", "Create Account Fail", task.getException());
//                    }
//                }
//            }
//        });
//
//    }
//    private void savedUserToDatabase (FirebaseUser user)
//    {
//        //initialize databaseReference
//        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("Users");
//
//        User newUser = new User(user.getDisplayName(), "Restaurant Name", user.getEmail(), "password");
//
//
//
////        databaseReference.child(user.getUid()).child("user").setValue(newUser).addOnCompleteListener(task -> {
////
////        });
//
//       // databaseReference.child(user.getUid()).setValue(newUser);
//
//        databaseReference.child(user.getUid()).setValue(newUser).addOnCompleteListener(task -> {
//            if(task.isSuccessful()){
//                Log.d("Database", "user saved successfully");
//            }
//            else{
//                Log.d("Database", "Error saving, user", task.getException());
//            }
//
//        });
//
//    }
//    private void navigateToMainActivity (String email){
//        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
//        intent.putExtra("email", email);
//        startActivity(intent);
//        finish();
//    }


    }