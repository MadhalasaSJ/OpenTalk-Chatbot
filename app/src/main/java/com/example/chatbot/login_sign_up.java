package com.example.chatbot;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class login_sign_up extends AppCompatActivity {

    Button login1,signup;

    @Override
    public void onCreate(Bundle savesInstanceState){
        super.onCreate(savesInstanceState);
        setContentView(R.layout.activity_login_sign_up);

        login1=findViewById(R.id.login);
        signup=findViewById(R.id.Signup);

        login1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(login_sign_up.this,login.class);
                startActivity(intent);
                finish();

            }
        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(login_sign_up.this,Signup.class);
                startActivity(intent);
                finish();
            }
        });

    }
}
