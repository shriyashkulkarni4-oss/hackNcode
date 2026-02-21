package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import demo.Controller.CurrentUser;
import demo.Controller.Fire_Update_User;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

import org.json.JSONObject;

public class Login_Page_Control {

    String API_Key = "AIzaSyD3o36s4QXdfnSI1GF1RfEgTzPaoJk-tjw"; // Keep this secure!
    public static Firestore db ;
    // Initialize Firebase Admin SDK once
    public Login_Page_Control() {
        try {
            FileInputStream serviceAccount = new FileInputStream("D:\\Super-X\\all_proj\\demo\\src\\main\\resources\\firebase-key2.json");
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();
            
                FirebaseApp.initializeApp(options);
                db =  FirestoreClient.getFirestore();
        } catch (Exception e) {
            System.err.println("Firebase init error: " + e.getMessage());
        }
    }

        public boolean signUp(String name, String username, String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_Key);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payload = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);
            conn.getOutputStream().write(payload.getBytes());

            int responseCode = conn.getResponseCode();
            StringBuilder response = new StringBuilder();

            try (BufferedReader br = new BufferedReader(new InputStreamReader(
                    responseCode == 200 ? conn.getInputStream() : conn.getErrorStream()))) {
                String line;
                while ((line = br.readLine()) != null) response.append(line);
            }
            System.out.println(response.toString());
            if (responseCode == 200) {
                JSONObject obj = new JSONObject(response.toString());
                String uid = obj.getString("localId");
                if (uid == null || uid.isEmpty()) {
                    System.err.println("UID not found in Firebase response.");
                    return false;
                }

                Map<String, Object> userData = new HashMap<>();
                userData.put("name", name);
                userData.put("username", username);
                userData.put("email", email);
                userData.put("role", "user");
                userData.put("level", 0);
                userData.put("topicsLearned", new HashMap<String, Boolean>());
                
                db.collection("users").document(uid).set(userData);
                return true;
            } else {
                System.err.println("Signup failed: " + response.toString());
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean signIn(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_Key);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payload = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);
            conn.getOutputStream().write(payload.getBytes());
            String str= conn.getResponseMessage();
            System.out.println(str);
            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                StringBuilder response = new StringBuilder();
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) response.append(line);
                }
                JSONObject obj = new JSONObject(response.toString());
                String uid = obj.getString("localId");
                CurrentUser.uid = uid;
                Fire_Update_User obj2User = new Fire_Update_User();
                obj2User.getLevel();
                System.out.println("Stars " + obj2User.getStars(1));// Store it for later use
                return true;
            } else {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }
                }
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
