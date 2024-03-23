package com.example.androidapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class HelpChatActivity extends AppCompatActivity implements WebSocketListener {
    private JSONObject playerObject;
    private static RequestQueue requestQueue;
    private Button backButton, connectButton, sendButton;
    private static TextView txChat;
    private static ScrollView scrollView;
    private WebSocketManager webSocketManager;

    private String username;
    private static String nextUsername;
    private EditText socketMessage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_helpchat);
        // Retrieve the JSONObject from the Intent
        Intent intent = getIntent();
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);
                username = playerObject.getString("playerUsername");

                // Now you can use the receivedJsonObject as needed

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        backButton = (Button) findViewById(R.id.backButton);
        connectButton = (Button) findViewById(R.id.connectButton);
        sendButton = (Button) findViewById(R.id.sendButton);
        txChat = findViewById(R.id.socketText);
        scrollView = findViewById(R.id.scrollView);
        socketMessage = findViewById(R.id.socketMessage);

        // Initialize WebSocketManager
        webSocketManager = WebSocketManager.getInstance();

        // Set WebSocketListener
        webSocketManager.setWebSocketListener(this);
        try {
            if(playerObject.getBoolean("isAdmin")){
                //get the string of the username of next in queue
                connectButton.setText("Connect/Next");
            }
            else{
                connectButton.setText("Connect");
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HelpChatActivity.this, GameMenuActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        connectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Connect to WebSocket server
                String serverUrl = null;
                try {
                    if(playerObject.getBoolean("isAdmin")){
                        //get the string of the username of next in queue
                        getQueue();
                        serverUrl = "ws://coms-309-041.class.las.iastate.edu:8080/help/" + nextUsername;
                    }
                    else {
                        serverUrl = "ws://coms-309-041.class.las.iastate.edu:8080/help/" + username;
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                webSocketManager.connectWebSocket(serverUrl);
            }
        });

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Send message
                String message = socketMessage.getText().toString().trim();
                if (!message.isEmpty()) {
                    webSocketManager.sendMessage(message);
                    socketMessage.getText().clear();
                }
            }
        });

        requestQueue = Volley.newRequestQueue(this);

    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {

    }

    @Override
    public void onWebSocketMessage(String message) {
        runOnUiThread(() -> {
            txChat.append(message + "\n");
            scrollView.fullScroll(View.FOCUS_DOWN);
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {

    }

    @Override
    public void onWebSocketError(Exception ex) {

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Disconnect WebSocket when activity is destroyed
        webSocketManager.disconnectWebSocket();
    }
    private static void getQueue(){
        String url = "http://coms-309-041.class.las.iastate.edu:8080/helpqueue/";

        StringRequest stringRequest = new StringRequest(
                Request.Method.GET,
                url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        nextUsername = response;
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        txChat.append(error + "\n");
                        scrollView.fullScroll(View.FOCUS_DOWN);
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(stringRequest);
    }
}
