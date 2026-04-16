package com.example.motionxapp_0629;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class user_reg extends AppCompatActivity {

    CardView numcheck, charcheck, lencheck, reg_Button;
    TextInputEditText editTextEmail, editTextPassword, editTextUsername;
    androidx.appcompat.widget.AppCompatButton buttonReg;
    FirebaseAuth mAuth;
    ProgressBar progressBar;
    TextView textView, signUpText;

    FirebaseDatabase db;
    DatabaseReference reference;

    private boolean isAtleast6 = false, hasUpper = false, hasNumber = false, canReg = false;




    @Override
    public void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @SuppressLint("ResourceType")
    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_reg);
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseDatabase.getInstance();
        reference = db.getReference("users");

        editTextEmail = findViewById(R.id.email);
        editTextPassword = findViewById(R.id.password);
        editTextUsername = findViewById(R.id.username);
        // buttonReg = findViewById(R.id.btn_register);
        progressBar = findViewById(R.id.progressBar);
        textView = findViewById(R.id.loginNow);
        numcheck = findViewById(R.id.numcheck);
        lencheck = findViewById(R.id.sixcharcheck);
        charcheck = findViewById(R.id.uppercasecheck);
        reg_Button = findViewById(R.id.RegBtn);
        signUpText = findViewById(R.id.signUptext);


        reg_Button.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                String email, password, username;
                email = String.valueOf(editTextEmail.getText());
                password = String.valueOf(editTextPassword.getText().toString());
                username = String.valueOf(editTextUsername.getText().toString());
                if (canReg){
                    mAuth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(@NonNull Task<AuthResult> task) {
                                    progressBar.setVisibility(View.GONE);
                                    if (task.isSuccessful()) {
                                        FirebaseUser user = mAuth.getCurrentUser();
                                        if (user != null) {
                                            String userId = user.getUid();

                                            // Save user's username and email to the Realtime Database
                                            UserInformation userInfo = new UserInformation(username, email);
                                            reference.child(userId).setValue(userInfo);

                                            Toast.makeText(user_reg.this, "Account Created",
                                                    Toast.LENGTH_SHORT).show();

                                            Intent intent = new Intent(getApplicationContext(), user_log.class);
                                            startActivity(intent);
                                            finish();
                                        } else {
                                            Toast.makeText(user_reg.this, "Failed to get user information.",
                                                    Toast.LENGTH_SHORT).show();
                                        }
                                    } else {
                                        Toast.makeText(user_reg.this, "Authentication failed.",
                                                Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                }
            }
        });
        inputChange();

//        textView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(getApplicationContext(), user_log.class);
//                startActivity(intent);
//                finish();
//            }
//        });

//        buttonReg.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                progressBar.setVisibility(View.VISIBLE);
//                String email, password, username;
//                email = String.valueOf(editTextEmail.getText());
//                password = String.valueOf(editTextPassword.getText().toString());
//                username = String.valueOf(editTextUsername.getText().toString());
//
//                if (TextUtils.isEmpty(email)) {
//                    Toast.makeText(user_reg.this, "Please enter the Email", Toast.LENGTH_SHORT).show();
//                    return;
//                }
//
//                if (TextUtils.isEmpty(password)) {
//                    Toast.makeText(user_reg.this, "Please enter the Password", Toast.LENGTH_SHORT).show();
//                    return;
//                }
//
//                if (TextUtils.isEmpty(username)) {
//                    Toast.makeText(user_reg.this, "Please enter the UserName", Toast.LENGTH_SHORT).show();
//                    return;
//                }
//
//                mAuth.createUserWithEmailAndPassword(email, password)
//                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
//                            @Override
//                            public void onComplete(@NonNull Task<AuthResult> task) {
//                                progressBar.setVisibility(View.GONE);
//                                if (task.isSuccessful()) {
//                                    FirebaseUser user = mAuth.getCurrentUser();
//                                    if (user != null) {
//                                        String userId = user.getUid();
//
//                                        // Save user's username and email to the Realtime Database
//                                        UserInformation userInfo = new UserInformation(username, email);
//                                        reference.child(userId).setValue(userInfo);
//
//                                        Toast.makeText(user_reg.this, "Account Created",
//                                                Toast.LENGTH_SHORT).show();
//
//                                        Intent intent = new Intent(getApplicationContext(), user_log.class);
//                                        startActivity(intent);
//                                        finish();
//                                    } else {
//                                        Toast.makeText(user_reg.this, "Failed to get user information.",
//                                                Toast.LENGTH_SHORT).show();
//                                    }
//                                } else {
//                                    Toast.makeText(user_reg.this, "Authentication failed.",
//                                            Toast.LENGTH_SHORT).show();
//                                }
//                            }
//                        });
//            }
//        });
    }

    @SuppressLint("ResourceType")
    private void checkAllData(String email){
        if (isAtleast6 && hasNumber && hasUpper && email.length() > 0 && email.contains(".") && email.contains("@")){
            canReg = true;
            reg_Button.setCardBackgroundColor(Color.parseColor(getString(R.color.logoGreen)));;
            signUpText.setTextColor(Color.WHITE);
        } else{
            canReg = false;
            reg_Button.setCardBackgroundColor(Color.parseColor(getString(R.color.colorButtonEnable)));
            signUpText.setTextColor(Color.BLACK);
        }
    }

    @SuppressLint("ResourceType")
    private void pwcheck(){
        String password = editTextPassword.getText().toString();
        String email = editTextEmail.getText().toString();

        if (password.length() >= 6){
            isAtleast6 = true;
            lencheck.setCardBackgroundColor(Color.parseColor(getString(R.color.logoGreen)));
        } else{
            isAtleast6 = false;
            lencheck.setCardBackgroundColor(Color.WHITE);
        }
        if (password.matches("(.*[A-Z].*)")) {
            charcheck.setCardBackgroundColor(Color.parseColor(getString(R.color.logoGreen)));
            hasUpper = true;
        } else{
            hasUpper = false;
            charcheck.setCardBackgroundColor(Color.WHITE);
        }
        if (password.matches("(.*[0-9].*)")) {
            hasNumber = true;
            numcheck.setCardBackgroundColor(Color.parseColor(getString(R.color.logoGreen)));
        } else {
            hasNumber = false;
            numcheck.setCardBackgroundColor(Color.WHITE);
        }
        checkAllData(email);
    }
    private void inputChange() {
        editTextEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                pwcheck();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        editTextPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                pwcheck();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }






}