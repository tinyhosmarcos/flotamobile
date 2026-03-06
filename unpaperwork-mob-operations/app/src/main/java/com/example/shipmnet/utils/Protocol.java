package com.example.shipmnet.utils;

import com.example.shipmnet.config.ConstValue;

import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

/** Use of protocol class is configured to receive tokens we replace
 * the volley and retrofit services because it does not return a status
 * to know if our request was successful**/

public class Protocol {

    public JSONObject postJsonLogin(String url, JSONObject postData){
        BufferedReader reader;
        String result;
        JSONObject objReturn = null;
        HttpsURLConnection httpURLConnection;
        int responseCode = -1;
        try {
            url = ConstValue.BASE_URL + url;
            httpURLConnection = (HttpsURLConnection) new URL(url).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("Accept","application/json");
            httpURLConnection.setHostnameVerifier((hostname, session) -> {
                HostnameVerifier hv = HttpsURLConnection.getDefaultHostnameVerifier();
                return true;
            });
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            DataOutputStream os = new DataOutputStream(httpURLConnection.getOutputStream());
            os.writeBytes(postData.toString());
            os.flush();
            responseCode = httpURLConnection.getResponseCode();
            InputStream stream = httpURLConnection.getInputStream();
            reader = new BufferedReader(new InputStreamReader(stream));
            StringBuilder buffer = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                buffer.append(line).append("\n");
            }
            os.close();
            stream.close();
            result = buffer.toString();
            objReturn = new JSONObject(result);
            httpURLConnection.disconnect();
        } catch(FileNotFoundException e) {
            try {
                if(responseCode == 406) {
                    objReturn = new JSONObject("{\"error\":\"App con versión desactualizada.\"}");
                } else {
                    objReturn = new JSONObject("{\"error\":\"Usuario y/o contraseña incorectos.\"}");
                }
            } catch (JSONException ex) {
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
        return objReturn;
    }

    public String getJson(String url, String token){
        String result="";
        HttpsURLConnection httpURLConnection;
        try {
            url = ConstValue.BASE_URL + url;
            URL u = new URL(url);
            httpURLConnection = (HttpsURLConnection) u.openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Authorization", "token "+token);
            httpURLConnection.setRequestProperty("Content-length", "0");
            httpURLConnection.setHostnameVerifier((hostname, session) -> {
                HostnameVerifier hv = HttpsURLConnection.getDefaultHostnameVerifier();
                return true;
            });
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.connect();
            BufferedReader br = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            br.close();
            result = sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }
}