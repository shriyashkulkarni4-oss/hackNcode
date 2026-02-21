// package demo.Model;

// import java.io.FileNotFoundException;
// import java.io.IOException;
// import java.io.InputStream;
// import java.util.concurrent.ExecutionException;

// import com.google.auth.oauth2.GoogleCredentials;
// import com.google.cloud.firestore.Firestore;
// import com.google.firebase.FirebaseApp;
// import com.google.firebase.FirebaseOptions;
// import com.google.firebase.cloud.FirestoreClient;

// public class FirebaseMultiplayer {

//     public static Firestore getFireStore()  throws FileNotFoundException , IOException, InterruptedException,ExecutionException{
//         InputStream serviceAccount = FirebaseMultiplayer.class.getResourceAsStream("/firebase-key2.json");
//         // FileInputStream serviceAccount = new FileInputStream("path/to/serviceAccountKey.json");
//         FirebaseOptions options = FirebaseOptions.builder()
//         .setCredentials(GoogleCredentials.fromStream(serviceAccount))
//         .build();

//         FirebaseApp.initializeApp(options);
//         Firestore db = FirestoreClient.getFirestore();
        
//         return db;
//     }
// }

package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.cloud.firestore.Firestore;

import java.io.FileInputStream;
import java.io.IOException;

public class FirebaseMultiplayer {
    private static Firestore db;

    public static Firestore getFireStore() {
        if (db == null) {
            try {
                if (FirebaseApp.getApps().isEmpty()) {
                    FileInputStream serviceAccount = new FileInputStream("D:\\Super-X\\fire\\demo\\src\\main\\resources\\firebase-key2.json");

                    FirebaseOptions options = FirebaseOptions.builder()
                            .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                            .setDatabaseUrl("https://test-38a40.firebaseio.com")
                            .build();

                    FirebaseApp.initializeApp(options);
                }

                db = FirestoreClient.getFirestore();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return db;
    }
}
