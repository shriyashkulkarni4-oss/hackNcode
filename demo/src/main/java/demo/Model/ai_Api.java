package demo.Model;



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.json.*;

import demo.Controller.gemini_Api_key;

public class ai_Api {
    
    public String callGeminiAPI(String ai_topic,String Language){
        String API_key = gemini_Api_key.api_key;

        StringBuilder ai_response = new StringBuilder();

        try{
            URL ai_url = new URL(
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_key);
            HttpURLConnection ai_Connection = (HttpURLConnection)ai_url.openConnection();
            ai_Connection.setRequestMethod("POST");
            ai_Connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            ai_Connection.setDoOutput(true);
            
            JSONObject ai_jsonrequest = new JSONObject()
                                            .put("contents",
                                            List.of(Map.of(
                                                "parts",List.of(
                                                    Map.of("text","Give information for" + ai_topic + " in"+ Language + ". Give it in detail from Mediocre Level in 50 lines" + "Also Explain each and every subtopic of it")))));

            //Send the JSON request

            OutputStream ai_os = ai_Connection.getOutputStream();
            byte[] input = 
            ai_jsonrequest.toString().getBytes(StandardCharsets.UTF_8);

            ai_os.write(input,0,input.length);

            int responseCode = ai_Connection.getResponseCode();

            InputStream ai_is = (responseCode >= 200 && responseCode<300) 
                                ? ai_Connection.getInputStream()
                                : ai_Connection.getErrorStream();

            BufferedReader reader = new BufferedReader(new InputStreamReader(ai_is,StandardCharsets.UTF_8));

            ai_response = new StringBuilder();
            String line;
            while((line = reader.readLine()) != null){
                ai_response.append(line);
            }
        }catch(IOException e){

            e.printStackTrace();
        }

        JSONObject ai_jsonResponse = new JSONObject(ai_response.toString());

        return ai_jsonResponse.getJSONArray("candidates")
                        .getJSONObject(0).getJSONObject("content")
                        .getJSONArray("parts").getJSONObject(0)
                        .getString("text");
    }
}
