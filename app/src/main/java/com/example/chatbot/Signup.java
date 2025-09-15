package com.example.chatbot;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Signup extends AppCompatActivity {

    TextView Sign;
    EditText EmailText, password;
    ProgressBar progressBar;
    Button sign;
    String EmailHead, Password;
    String emailpattern = "[a-zA-Z0-9._-]+@a-z]+\\.+[a-z]+";
    FirebaseAuth mAuth;
    FirebaseFirestore db;


    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savesInstanceState) {
        super.onCreate(savesInstanceState);
        setContentView(R.layout.signuplayout);

        Sign = findViewById(R.id.Sign);
        EmailText = findViewById(R.id.EmailText);
        password = findViewById(R.id.password);
        sign = findViewById(R.id.sign);

        progressBar = findViewById(R.id.progressBar);


        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EmailHead = EmailText.getText().toString().trim();
                Password = password.getText().toString();
                if (isValidate()) {
                    sign();
                }

            }
        });
    }

    private void sign() {

        sign.setVisibility(View.INVISIBLE);
        progressBar.setVisibility(View.VISIBLE);

        mAuth.createUserWithEmailAndPassword(EmailHead, Password).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
            @Override
            public void onSuccess(AuthResult authResult) {
                Map<String, Object> user = new HashMap<>();
                user.put("Email", EmailHead);
                db.collection("Users")
                        .document(EmailHead)
                        .set(user)
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                Intent intent = new Intent(Signup.this, MainActivity.class);
                                startActivity(intent);
                                finish();
                            }
                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(Signup.this, "Error -" + e.getMessage(), Toast.LENGTH_SHORT).show();
                                sign.setVisibility(View.VISIBLE);
                                progressBar.setVisibility(View.INVISIBLE);

                            }
                        });
            }
        });
    }





    private boolean isValidate() {

        if (TextUtils.isEmpty(EmailHead)) {
            EmailText.setError(("Email can't be empty!"));
            return false;
        }

        if (EmailText.equals(emailpattern)) {
            EmailText.setError(("Enter a valid email!"));
            return false;
        }
        if (TextUtils.isEmpty(Password)) {
            password.setError("password cannot be empty");
            return false;
        }


        return true;




    }
}












