package com.example.shipmnet.network;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.shipmnet.models.PhotoEvidence;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

import github.chenupt.springindicator.SpringIndicator;

public class Common {

    public static void sendWorkPostRequest(Context context, JSONObject json, String URL) {
        RequestQueue requestQueue;
        try {
            requestQueue = Volley.newRequestQueue(context);
            JsonObjectRequest jsonOblect = new JsonObjectRequest(Request.Method.POST, URL, json, response -> {
                try{
                    System.out.println(response.toString(2));
                }catch(JSONException e){e.printStackTrace();}
            }, error -> {
                if (error == null || error.networkResponse == null) {
                    return;
                }

                String body;
                //get status code here
                final String statusCode = String.valueOf(error.networkResponse.statusCode);
                //get response body and parse with appropriate encoding
                try {
                    body = new String(error.networkResponse.data,"UTF-8");
                    System.out.println(body);
                } catch (UnsupportedEncodingException ignored) {
                    // exception
                }
            }) {
                @Override
                public Map<String, String> getHeaders() {
                    final Map<String, String> headers = new HashMap<>();
                    SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    String toke=sharedPrefLogin.getString("token","default");
                    headers.put("Authorization", "token "+toke);
                    return headers;
                }
            };
            requestQueue.add(jsonOblect);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public static void putBallot(Context context, JSONObject json, String URL) {
        RequestQueue requestQueue;
        try {
            requestQueue = Volley.newRequestQueue(context);
            JsonObjectRequest jsonObject = new JsonObjectRequest(Request.Method.PUT, URL, json,
                    response -> {},
                    error -> {
                        if (error == null || error.networkResponse == null) {
                            return;
                        }

                        String body;
                        //get status code here
                        final String statusCode = String.valueOf(error.networkResponse.statusCode);
                        //get response body and parse with appropriate encoding
                        try {
                            body = new String(error.networkResponse.data,"UTF-8");
                            System.out.println(body);
                        } catch (UnsupportedEncodingException ignored) {
                            // exception
                        }

                    }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    String toke=sharedPrefLogin.getString("token","default");
                    headers.put("Content-Type", "application/json");
                    headers.put("Authorization", "token "+toke);
                    return headers;
                }
            };
            requestQueue.add(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void putShipment(Context context, JSONObject json, String URL) {
        RequestQueue requestQueue;
        try {
            requestQueue = Volley.newRequestQueue(context);
            JsonObjectRequest jsonObject = new JsonObjectRequest(Request.Method.PUT, URL, json, response -> {}, error -> {
                if (error == null || error.networkResponse == null) {
                    return;
                }

                String body;
                //get status code here
                final String statusCode = String.valueOf(error.networkResponse.statusCode);
                //get response body and parse with appropriate encoding
                try {
                    body = new String(error.networkResponse.data,"UTF-8");
                    System.out.println(body);
                } catch (UnsupportedEncodingException ignored) {
                    // exception
                }

            }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    String toke=sharedPrefLogin.getString("token","default");
                    headers.put("Content-Type", "application/json");
                    headers.put("Authorization", "token "+toke);
                    return headers;
                }
            };
            requestQueue.add(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void patchShipment(Context context, JSONObject json, String URL) {
        RequestQueue requestQueue;
        try {
            requestQueue = Volley.newRequestQueue(context);
            JsonObjectRequest jsonObject = new JsonObjectRequest(Request.Method.PATCH, URL, json, response -> {}, error -> {}) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    String toke=sharedPrefLogin.getString("token","default");
                    headers.put("Content-Type", "application/json");
                    headers.put("Authorization", "token "+toke);
                    return headers;
                }
            };
            requestQueue.add(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void postImage(Context context, PhotoEvidence photoEvidence, String URL, String documentKey) {

        SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
        String token = sharedPrefLogin.getString("token","default");

        HashMap<String, String> params = new HashMap<>();
        params.put("label", photoEvidence.getLabel());
        params.put("comment", photoEvidence.getComment());
        params.put("gps_longitude", Math.round(Double.parseDouble(photoEvidence.getGps_longitude())*10000000000.0)/10000000000.0+"");
        params.put("gps_latitude", Math.round(Double.parseDouble(photoEvidence.getGps_latitude())*10000000000.0)/10000000000.0+"");
        params.put("datetime", photoEvidence.getDatetime());
        params.put(documentKey,  photoEvidence.getDocument());


        File filesDir = context.getFilesDir();
        File imageFile = new File(filesDir, "temp_file_" + photoEvidence.getDatetime() +".jpg");

        OutputStream os;
        try {
            os = new FileOutputStream(imageFile);
            photoEvidence.getImage().compress(Bitmap.CompressFormat.JPEG, 100, os);
            os.flush();
            os.close();
        } catch (Exception ignored) { }

        MultipartRequest mr = new MultipartRequest(
                URL,
                response -> {},
                error -> {},
                imageFile,
                params,
                token
        );

        Volley.newRequestQueue(context).add(mr);
    }

}

