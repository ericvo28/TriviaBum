package com.example.androidapp;


import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class powerUp {

    /**
     * how many freeze powerups there is.
     */
    public static int freezeCount = 0;

    /**
     * how many x2 powerups there is.
     */
    public static int timesTwoCount = 0;

    /**
     * how many troll powerups there is.
     */
    public static int trollCount = 0;

    static String url1 = "http://coms-309-041.class.las.iastate.edu:8080/powerup/";

    static String url = "http://coms-309-041.class.las.iastate.edu:8080/powerups/";

    public static String powerUpCounts;

    public static int[] powerUpAmounts;

    /**
     * sends server the amount of each powerup the user already has
     *
     * @param username
     * @return
     */
    public static int[] getUserPowerups(Context context, String username){

       String listen = url + "/" + username;

        //powerUpCounts = timesTwoCount + "%3A" +  freezeCount + "%3A" +  trollCount;

        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.GET, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {

                        String[] splitResponse = response.split("%3A");
                        int[] powerupAmounts = new int[splitResponse.length];

                        try {
                            for (int i = 0; i < splitResponse.length; i++) {
                                powerupAmounts[i] = Integer.parseInt(splitResponse[i].trim()); // Convert to integer and add to array
                            }
                            // Now you have an integer array of powerups. You can use this array as needed.
                        } catch (NumberFormatException e) {
                            e.printStackTrace();

                        }
                    }
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
            /**
             * gets the request body by Bytes.
             * @return - returns the bytes of data in request body.
             */
            @Override
            public byte[] getBody() {
                return powerUpCounts.getBytes();
            }

            /**
             * retrieves the body content type.
             * @return - body type data.
             */
            @Override
            public String getBodyContentType() {
                return "application/x-www-form-urlencoded; charset=UTF-8";
            }
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

        return powerUpAmounts;
    }

    /**
     * for user that has never gotten powerups, gives a random one to create a table
     * otherwise gives a powerup
     * @param username - user playing game
     */

    public static void givePowerup(Context context, String username){
        String listen = url1 + "new" + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.POST, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {};

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * manually sets the amount of powerups a user has.
     * @param username
     */

    public static void editPowerups(Context context, String username, int freezeCount, int timesTwoCount, int trollCount){

        String listen = url + username + "/" + freezeCount + "/" + timesTwoCount + "/" + trollCount;

        String requestBody = timesTwoCount + "%3A" +  freezeCount + "%3A" +  trollCount;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.PUT, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {};

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public static void deleteUserPowerups(Context context, String username){

        String listen = url + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public static void usefreezePowerup(Context context, String username, int freezeCount){

        String listen = url + freezeCount + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public static void usetwoTimesPowerup(Context context, String username, int timesTwoCount){

        String listen = url + timesTwoCount + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public static void usetrollPowerup(Context context, String username, int trollCount){

        String listen = url + trollCount + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

    }
}
