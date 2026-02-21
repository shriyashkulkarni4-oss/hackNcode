
// package demo.View;

// import com.google.cloud.firestore.DocumentReference;
// import com.google.cloud.firestore.Firestore;
// import demo.Model.FirebaseMultiplayer;
// import javafx.application.Platform;
// import javafx.scene.Parent;

// import javafx.scene.control.Button;
// import javafx.scene.control.TextField;
// import javafx.scene.layout.StackPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class player2 {

//     public Parent getUI(Stage stage) {
//         TextField roomField = new TextField();
//         roomField.setPromptText("Enter Room ID");

//         Button joinBtn = new Button("Request to Join");
//         Text status = new Text();

//         joinBtn.setOnAction(e -> {
//             String roomId = roomField.getText();
//             Firestore db = FirebaseMultiplayer.getFireStore();

//             // Update Firestore
//             db.collection("rooms").document(roomId).update("player2", "Player2");

//             // Listen for approval
//             DocumentReference ref = db.collection("rooms").document(roomId);
//             ref.addSnapshotListener((snap, err) -> {
//                 if (snap != null && snap.exists()) {
//                     Boolean approved = snap.getBoolean("approved");
//                     if (approved != null && approved) {
//                         Platform.runLater(() -> {
//                             try {
//                                 GamePage.startGame(stage, roomId, "player2");
//                             } catch (Exception e1) {
                                
//                                 e1.printStackTrace();
//                             }
//                         });
//                     }
//                 }
//             });

//             status.setText("Join request sent. Waiting for approval...");
//         });

//         VBox layout = new VBox(12, roomField, joinBtn, status);
//         layout.setPrefSize(400, 300);
//         layout.setStyle("-fx-padding: 30; -fx-alignment: center; -fx-font-size: 14px;");

//         // 🔽 Add background image
//         StackPane root = new StackPane();
//         javafx.scene.image.ImageView bg = new javafx.scene.image.ImageView("\\Assets\\Images\\back.png"); 
//         bg.setFitWidth(800);
//         bg.setFitHeight(600);
//         bg.setPreserveRatio(false);

//         root.getChildren().addAll(bg, layout);

//         return root;
//     }
// }
package demo.View;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import demo.Model.FirebaseMultiplayer;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class player2 {

    public Parent getUI(Stage stage) {
        TextField roomField = new TextField();
        roomField.setPromptText("Enter Room ID");

        Button joinBtn = new Button("Request to Join");
        Text status = new Text();

        joinBtn.setOnAction(e -> {
            String roomId = roomField.getText();
            Firestore db = FirebaseMultiplayer.getFireStore();

            db.collection("rooms").document(roomId).update("player2", "Player2");

            DocumentReference ref = db.collection("rooms").document(roomId);
            ref.addSnapshotListener((snap, err) -> {
                if (snap != null && snap.exists()) {
                    Boolean approved = snap.getBoolean("approved");
                    if (approved != null && approved) {
                        Platform.runLater(() -> {
                            try {
                                GamePage.startGame(stage, roomId, "player2");
                            } catch (Exception e1) {
                                e1.printStackTrace();
                            }
                        });
                    }
                }
            });

            status.setText("Join request sent. Waiting for approval...");
        });

        VBox layout = new VBox(12, roomField, joinBtn, status);
        layout.setStyle("-fx-padding: 30; -fx-alignment: center; -fx-font-size: 14px;");

        StackPane wrapper = new StackPane(layout);
        wrapper.setStyle("-fx-background-color: linear-gradient(to bottom right, #74ebd5, #9face6);");

        return wrapper;
    }
}
