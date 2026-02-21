package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.cloud.firestore.Firestore;

import java.io.InputStream;

public class fireservice2 {
    private static Firestore db;

    public static void initialize() throws Exception {
        if (db != null) return; // Already initialized

        InputStream serviceAccount = FirestoreService.class.getClassLoader()
                .getResourceAsStream("firebase-key2.json");

        if (serviceAccount == null) {
            throw new RuntimeException("firebase-key2.json not found in resources");
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        FirebaseApp.initializeApp(options);
        db = FirestoreClient.getFirestore();
    }

    public static Firestore getDB() {
        return db;
    }
}
