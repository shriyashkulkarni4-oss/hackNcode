/*package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class Admin_Control {
    private static Firestore db;

    public static void initializeFirebase() throws IOException {
        //FileInputStream serviceAccount = new FileInputStream("src/main/resources/firebase-key.json");
        InputStream serviceAccount = Admin_Control.class.getClassLoader().getResourceAsStream("firebase-key1.json");
        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
        }

        db = FirestoreClient.getFirestore();
    }

    public static void addQuestion(String language, String level, String questionText, List<String> options, String answer)
            throws ExecutionException, InterruptedException {
        Map<String, Object> data = new HashMap<>();
        data.put("question", questionText);
        data.put("options", options);
        data.put("answer", answer);

        db.collection("languages")
                .document(language)
                .collection("levels")
                .document(level)
                .collection("questions")
                .add(data).get();
    }

    public static void createLevel(String language, String level)
            throws ExecutionException, InterruptedException {
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("createdAt", System.currentTimeMillis());

        db.collection("languages")
                .document(language)
                .collection("levels")
                .document(level)
                .set(metadata).get();
    }
} */
/*package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.InputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class Admin_Control {
    private static Firestore db;

    // Initialize Firebase (only once)
    public static void initializeFirebase() throws IOException {
        if (db != null) return; // Already initialized

        InputStream serviceAccount = Admin_Control.class.getClassLoader()
            .getResourceAsStream("firebase-key1.json");

        if (serviceAccount == null) {
            throw new IOException("firebase-key1.json not found in resources");
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
        }

        db = FirestoreClient.getFirestore();
    }

    // Create a new level under a language
    public static void createLevel(String language, String level)
            throws ExecutionException, InterruptedException, IOException {
        initializeFirebase(); // ensure Firestore is ready

        Map<String, Object> metadata = new HashMap<>();
        metadata.put("createdAt", System.currentTimeMillis());

        db.collection("languages")
                .document(language)
                .collection("levels")
                .document(level)
                .set(metadata)
                .get(); // wait for completion
    }

    // Add a question to a specific level
    public static void addQuestion(String language, String level, String questionText,
                                   List<String> options, String answer)
            throws ExecutionException, InterruptedException, IOException {
        initializeFirebase(); // ensure Firestore is ready

        Map<String, Object> data = new HashMap<>();
        data.put("question", questionText);
        data.put("options", options);
        data.put("answer", answer);

        db.collection("languages")
                .document(language)
                .collection("levels")
                .document(level)
                .collection("questions")
                .add(data)
                .get(); // wait for completion
    }
} */

package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.InputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class Admin_Control {
    public static Firestore db;

    // Initialize Firebase (only once)
    public static void initializeFirebase() throws IOException {
        if (db != null) return; // Already initialized

        InputStream serviceAccount = Admin_Control.class.getClassLoader()
                .getResourceAsStream("firebase-key2.json");

        if (serviceAccount == null) {
            throw new IOException("firebase-key2.json not found in resources");
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
        }

        db = FirestoreClient.getFirestore();
    }

    // Accessor for db if needed elsewhere
    public static Firestore getDb() throws IOException {
        initializeFirebase();
        return db;
    }

    // Create a new level under a language
    public static void createLevel(String language, String level)
            throws ExecutionException, InterruptedException, IOException {
        initializeFirebase(); // ensure Firestore is ready

        Map<String, Object> metadata = new HashMap<>();
        metadata.put("createdAt", System.currentTimeMillis());

        db.collection("languages")
                .document(language)
                .collection("levels")
                .document(level)
                .set(metadata)
                .get(); // wait for completion
    }

    // Add a question to a specific level
    public static void addQuestion(String language, String level, String questionText,
                                   List<String> options, String answer)
            throws ExecutionException, InterruptedException, IOException {
        initializeFirebase(); // ensure Firestore is ready

        Map<String, Object> data = new HashMap<>();
        data.put("question", questionText);
        data.put("options", options);
        data.put("answer", answer);

        db.collection("languages")
                .document(language)
                .collection("levels")
                .document(level)
                .collection("questions")
                .add(data)
                .get(); // wait for completion
    }

    // ✅ NEW: Save user profile (character + topic progress)
    public static void saveUserProfile(String userId, String characterColor, Map<String, Boolean> topics)
            throws ExecutionException, InterruptedException, IOException {
        initializeFirebase(); // ensure Firestore is ready

        Map<String, Object> userData = new HashMap<>();
        userData.put("character_color", characterColor);
        userData.put("topics", topics);

        db.collection("users").document(userId)
                .set(userData, SetOptions.merge()) // merge to preserve existing data
                .get();
    }

    // ✅ NEW: Load user profile (returns map with "character_color" and "topics")
    public static Map<String, Object> loadUserProfile(String userId)
            throws ExecutionException, InterruptedException, IOException {
        initializeFirebase(); // ensure Firestore is ready

        DocumentSnapshot doc = db.collection("users").document(userId).get().get();
        if (!doc.exists()) return null;

        Map<String, Object> profileData = new HashMap<>();
        profileData.put("character_color", doc.getString("character_color"));

        Object topicObj = doc.get("topics");
        if (topicObj instanceof Map) {
            profileData.put("topics", (Map<String, Boolean>) topicObj);
        } else {
            profileData.put("topics", new HashMap<String, Boolean>());
        }

        return profileData;
    }
}
