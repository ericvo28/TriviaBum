package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class JsonObjReqActivity extends AppCompatActivity {

    private Button btnJsonObjReq, answer1, answer2, answer3, answer4;
    private TextView question, response;
    private JSONObject questionObject;

    private static final String URL_JSON_OBJECT = "https://923bdc21-5875-4761-97d4-8fecbeb66693.mock.pstmn.io/imagequestion";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_obj_req);

        btnJsonObjReq = findViewById(R.id.btnJsonObj);
        question = findViewById(R.id.question);
        answer1 = findViewById(R.id.answer1);
        answer2 = findViewById(R.id.answer2);
        answer3 = findViewById(R.id.answer3);
        answer4 = findViewById(R.id.answer4);
        response = findViewById(R.id.answermessage);

        btnJsonObjReq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeJsonObjReq();
            }
        });
        answer1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if(questionObject.getInt("correctanswer") == 1){
                        response.setText("Correct");
                    }
                    else{
                        response.setText("Incorrect");
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        answer2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if(questionObject.getInt("correctanswer") == 2){
                        response.setText("Correct");
                    }
                    else{
                        response.setText("Incorrect");
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        answer3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if(questionObject.getInt("correctanswer") == 3){
                        response.setText("Correct");
                    }
                    else{
                        response.setText("Incorrect");
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        answer4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if(questionObject.getInt("correctanswer") == 4){
                        response.setText("Correct");
                    }
                    else{
                        response.setText("Incorrect");
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    /**
     * Making json object request
     */
    private void makeJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_JSON_OBJECT,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String questionS = response.getString("question");
                            String answer1S = response.getString("answer1");
                            String answer2S = response.getString("answer2");
                            String answer3S = response.getString("answer1");
                            String answer4S = response.getString("answer2");

                            // Populate text views with the parsed data
                            question.setText(questionS);
                            answer1.setText(answer1S);
                            answer2.setText(answer2S);
                            answer3.setText(answer3S);
                            answer4.setText(answer4S);

                            questionObject = response;

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}