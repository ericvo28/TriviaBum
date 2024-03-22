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
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;

public class GlobalChatActivity extends AppCompatActivity implements WebSocketListener {

    private EditText etMessage;
    private Button btnConnect;
    private Button btnSend;
    private TextView txChat;

    private Button btnExit;
    private ScrollView scrollView;
    private JSONObject playerObject;

    private String username;

    private WebSocketManager webSocketManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_globalchat);

        Intent intent = getIntent();
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);
                username = playerObject.getString("playerUsername");

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        etMessage = findViewById(R.id.et2);
        btnConnect = findViewById(R.id.bt1);
        btnSend = findViewById(R.id.bt2);
        btnExit = findViewById(R.id.bt3);
        txChat = findViewById(R.id.tx1);
        scrollView = findViewById(R.id.scrollView);

        // Initialize WebSocketManager
        webSocketManager = WebSocketManager.getInstance();

        // Set WebSocketListener
        webSocketManager.setWebSocketListener(this);

        btnConnect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Connect to WebSocket server
                String serverUrl = "ws://coms-309-041.class.las.iastate.edu:8080/chat/" + username;
                webSocketManager.connectWebSocket(serverUrl);
            }
        });

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                webSocketManager.disconnectWebSocket();
                Intent intent = new Intent(GlobalChatActivity.this, GameMenuActivity.class);
                startActivity(intent);
            }
        });

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Send message
                String message = etMessage.getText().toString().trim();
                if (!message.isEmpty()) {
                    webSocketManager.sendMessage(message);
                    etMessage.getText().clear();
                }
            }
        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {
        // WebSocket connection opened
        Log.d("WebSocket", "Connected");
    }

    @Override
    public void onWebSocketMessage(String message) {
        // Received a message from WebSocket server
        Log.d("WebSocket", "Received message: " + message);
        runOnUiThread(() -> {
            txChat.append(message + "\n");
            scrollView.fullScroll(View.FOCUS_DOWN);
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        // WebSocket connection closed
        Log.d("WebSocket", "Closed");
    }

    @Override
    public void onWebSocketError(Exception ex) {
        // WebSocket error occurred
        Log.e("WebSocket", "Error: " + ex.getMessage());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Disconnect WebSocket when activity is destroyed
        webSocketManager.disconnectWebSocket();
    }
}
