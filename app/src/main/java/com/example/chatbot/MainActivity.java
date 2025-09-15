package com.example.chatbot;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.chatbot.MessageAdapter;
import com.example.chatbot.R;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {

    private ListView messageListView;
    private MessageAdapter messageAdapter;
    private EditText messageEditText;
    private Button sendButton;

    private List<String> chatMessages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_message);

        chatMessages = new ArrayList<>();
        messageListView = findViewById(R.id.messageListView);
        messageAdapter = new MessageAdapter(this, chatMessages);
        messageListView.setAdapter(messageAdapter);

        messageEditText = findViewById(R.id.messageEditText);
        sendButton = findViewById(R.id.sendButton);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = messageEditText.getText().toString().trim();
                if (!message.isEmpty()) {
                    chatMessages.add("You: " + message);
                    messageAdapter.notifyDataSetChanged();
                    messageEditText.setText("");

                    // Send the message to the server
                    SendMessageTask sendMessageTask = new SendMessageTask();
                    sendMessageTask.execute(message);
                }
            }
        });
    }

    private class SendMessageTask extends AsyncTask<String, Void, String> {

        private static final String SERVER_URL = "http://YOUR_SERVER_IP:3000/api/chat"; //Enter the node.js server IP
        private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");

        @Override
        protected String doInBackground(String... params) {
            String userMessage = params[0];
            OkHttpClient client = new OkHttpClient();
            String jsonResponse = "";

            try {
                // Prepare the JSON request
                String jsonRequest = "{\"message\":\"" + userMessage + "\"}";
                RequestBody requestBody = RequestBody.create(jsonRequest, JSON);

                // Create the HTTP request to the server
                Request request = new Request.Builder()
                        .url(SERVER_URL)
                        .post(requestBody)
                        .build();

                // Execute the request and get the response
                Response response = client.newCall(request).execute();
                if (response.isSuccessful()) {
                    jsonResponse = response.body().string();
                } else {
                    // Handle unsuccessful response
                    jsonResponse = "{\"message\":\"ChatGPT: Error processing the message.\"}";
                }
            } catch (IOException e) {
                e.printStackTrace();
                jsonResponse = "{\"message\":\"ChatGPT: Failed to communicate with the server.\"}";
            }

            return jsonResponse;
        }

        @Override
        protected void onPostExecute(String response) {
            chatMessages.add(response);
            messageAdapter.notifyDataSetChanged();
        }
    }
}


