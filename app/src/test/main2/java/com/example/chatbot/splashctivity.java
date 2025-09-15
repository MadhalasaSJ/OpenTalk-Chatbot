package com.example.chatbot;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class splashctivity extends AppCompatActivity {

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splashctivity);

        mAuth=FirebaseAuth.getInstance();


         new Handler().postDelayed(new Runnable() {
            @Override


            public void run() {
               if(mAuth.getCurrentUser()!=null){
                   startActivity(new Intent(splashctivity.this,MainActivity.class ));
               }else {
                   startActivity(new Intent(splashctivity.this, login_sign_up.class));
               }

                finish();

            }

        }, 3000);
    }
}