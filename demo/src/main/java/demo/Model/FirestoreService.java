package demo.Model;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;

import java.io.InputStream;
import java.util.concurrent.ExecutionException;

public class FirestoreService {
    private static Firestore db;

    public static void initialize() throws Exception {
        if (db != null) return; // Already initialized

        InputStream serviceAccount = FirestoreService.class.getClassLoader()
                .getResourceAsStream("firebase-key2.json");

        if (serviceAccount == null) {
            throw new RuntimeException("firebase-key.json not found in resources");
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
    public static  void loadNotifications(VBox notificationPane, Label badgeLabel) {
            Firestore db1 = FirebaseMultiplayer.getFireStore();
            CollectionReference notificationsRef = db1.collection("notifications");

            try {
                QuerySnapshot querySnapshot = notificationsRef
                        .orderBy("timestamp", Query.Direction.DESCENDING)
                        .get()
                        .get(); // Blocking call to get data synchronously

                notificationPane.getChildren().removeIf(node -> node instanceof Label && node != badgeLabel); // clear previous

                Timestamp now = Timestamp.now();
                boolean hasNew = false;

                for (DocumentSnapshot doc : querySnapshot.getDocuments()) {
                    String message = doc.getString("message");
                    Timestamp ts = doc.getTimestamp("timestamp");

                    Label msgLabel = new Label("• " + message);
                    if (ts != null && now.toDate().getTime() - ts.toDate().getTime() < 5 * 60 * 1000) {
                        msgLabel.setTextFill(Color.LIMEGREEN);
                        hasNew = true;
                    } else {
                        msgLabel.setTextFill(Color.LIGHTGRAY);
                    }

                    msgLabel.setWrapText(true);
                    notificationPane.getChildren().add(msgLabel);
                }

                badgeLabel.setVisible(hasNew);

            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
    }
}

