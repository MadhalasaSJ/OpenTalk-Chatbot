package com.example.chatbot;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


public class
MainActivity extends AppCompatActivity {


    RecyclerView recyclerView;
    EditText message;
    ImageButton send;
    List<MessageModel> list;
    MessageAdapter adapter;
    FirebaseAuth mAuth;




    public static final MediaType JSON
            = MediaType.get("application/json; charset=utf-8");

    OkHttpClient client = new OkHttpClient();
    private String sentByMe;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        recyclerView = findViewById(R.id.recycleView);
        message = findViewById(R.id.message);
        send = findViewById(R.id.send);
        mAuth=FirebaseAuth.getInstance();

        list = new ArrayList<>();

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true);
        recyclerView.setLayoutManager(layoutManager);

        adapter = new MessageAdapter(list);
        recyclerView.setAdapter(adapter);


        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String question = message.getText().toString().trim();

                if (question.isEmpty()) {

                    Toast.makeText(MainActivity.this, "write something", Toast.LENGTH_SHORT).show();

                } else {

                    addToChat(question, MessageModel.SENT_BY_ME);
                    message.setText("");

                    callAPI(question);
                }
            }
        });
    }


    private void callAPI(String question) {


        list.add(new MessageModel("Typing...", MessageModel.SENT_BY_BOT));

        JSONObject jsonObject = new JSONObject();

        try {
            jsonObject.put("model", "gpt-3.5-turbo");
            JSONArray messageArr = new JSONArray();
            JSONObject obj = new JSONObject();
            obj.put("role", "user");
            obj.put("content", question);
            messageArr.put(obj);

            jsonObject.put("message", messageArr);

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        RequestBody body = RequestBody.create(jsonObject.toString(), JSON);
        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/completions")
                .header("Authorization", "Bearer REMOVED5DlH1HiTSrvD2uNawHFwT3BlbkFJZJ5idSyDkdAZiN1aZn6U")
                .post(body)
                .build();
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {

                addResponse("Failed to load" + e.getMessage());


            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {


                if (response.isSuccessful()) {



                    try {

                       JSONObject jsonObject1 = new JSONObject(response.body().toString());
                        JSONArray jsonArray = null;
                        jsonArray=jsonObject1.getJSONArray("choices");
                        String result = jsonArray.getJSONObject(0)
                                .getJSONObject("message")
                                .getString("content");
                        addResponse(result.trim());

                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }


                } else {


                    addResponse("Failed to load" + response.body().toString());


                }
            }


        });


    }


    private void addResponse(String s) {

        list.remove(list.size()-1);
        addToChat(s, MessageModel.SENT_BY_BOT);
    }


    private void addToChat(String message, String sentByMe) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {


                list.add(new MessageModel(message, sentByMe));
                adapter.notifyDataSetChanged();
                recyclerView.smoothScrollToPosition(adapter.getItemCount());

            }
        });
    }
}



