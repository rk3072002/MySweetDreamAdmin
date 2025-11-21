package com.example.mysweetdream;



import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminProfileActivity extends AppCompatActivity {

    private ImageButton backButton;

    private TextView click_Here_To_EditTxt;

    private EditText adminName, adminAddress, adminEmail, adminPhone, adminPassword;

    private boolean isEditable = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        click_Here_To_EditTxt = findViewById(R.id.click_Here_To_EditTxt);
        backButton = findViewById(R.id.backButton);
        adminName = findViewById(R.id.adminName);
        adminAddress = findViewById(R.id.adminAddress);
        adminEmail = findViewById(R.id.adminEmail);
        adminPhone = findViewById(R.id.adminPhone);
        adminPassword = findViewById(R.id.adminPassword);


        //Initially EditText non Editable;
        setEditTextEnable(false);


        backButton.setOnClickListener(v -> {
            finish();
        });


        //we can first click Text after that make Enable
        click_Here_To_EditTxt.setOnClickListener(v -> {
            isEditable = !isEditable; //toggle the state
            setEditTextEnable(isEditable);
        });


    }

    private void setEditTextEnable(boolean enable) {
        adminName.setEnabled(enable);
        adminAddress.setEnabled(enable);
        adminEmail.setEnabled(enable);
        adminPhone.setEnabled(enable);
        adminPassword.setEnabled(enable);

        if(enable){
            adminName.requestFocus();
            showKeyboard(adminName);
        }else{
            hideKeyboard();
        }

    }
    private void showKeyboard(EditText editText){
        InputMethodManager inn = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        inn.showSoftInput(editText, InputMethodManager.SHOW_IMPLICIT);
    }
    private void hideKeyboard() {
        InputMethodManager inn = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (getCurrentFocus() != null) {
            inn.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }
}