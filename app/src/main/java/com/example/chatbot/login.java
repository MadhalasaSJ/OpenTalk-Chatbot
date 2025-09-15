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

public class login extends AppCompatActivity {

    TextView log;
    EditText editTextText;
    Button button2;
    String email,link;
    ProgressBar progressBar;
    String emailpattern ="[a-zA-Z0-9._-]+@a-z]+\\.+[a-z]+";
    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savesInstanceState) {
        super.onCreate(savesInstanceState);
        setContentView(R.layout.loginlayout);

        log=findViewById(R.id.log);
        editTextText=findViewById(R.id.editTextText);
        button2=findViewById(R.id.button2);
        progressBar=findViewById(R.id.progressBar);

        mAuth=FirebaseAuth.getInstance();

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                email=editTextText.getText().toString().trim();

                if (isValidate()){
                    sign();
                }
            }

        });



    }

    private void sign() {
        button2.setVisibility(View.INVISIBLE);
        progressBar.setVisibility(View.VISIBLE);

        mAuth.signInWithEmailLink(email,link )
                .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                    @Override
                    public void onSuccess(AuthResult authResult) {
                        Intent intent=new Intent(login.this,MainActivity.class);
                        startActivity(intent);
                        finish();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(login.this,"Error-",Toast.LENGTH_SHORT).show();
                    }
                });
    }
    private boolean isValidate(){
        if (TextUtils.isEmpty(email)) {
            editTextText.setError(("Email can't be empty!"));
            return false;
        }

        if (editTextText.equals(emailpattern)) {
            editTextText.setError(("Enter a valid email!"));
            return false;
        }

        return true;
    }


}


