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

// import java.util.HashMap;
// import java.util.Map;

// public class player1 {
//     private String player2Name;
//     private final Text statusText = new Text();
//     private final Button approveBtn = new Button("Approve & Start Game");

//     public Parent getUI(Stage stage) {
//         TextField roomField = new TextField();
//         roomField.setPromptText("Enter Room ID");
        
//         Button createBtn = new Button("Create Room");
//         createBtn.setOnAction(e -> {
//             try {
//                 Firestore db = FirebaseMultiplayer.getFireStore();
//                 Map<String, Object> roomData = new HashMap<>();
//                 roomData.put("player1", "Player1");
//                 roomData.put("player2", null);
//                 roomData.put("approved", false);
//                 roomData.put("turnPlayer1",true);
//                 roomData.put("turnPlayer2",false);
//                 roomData.put("turn", 0);
                
//                 db.collection("rooms").document(roomField.getText()).set(roomData);
//                 listenForPlayer2(roomField.getText(), stage);
//                 statusText.setText("Room created. Waiting for Player2...");
//             } catch (Exception ex) {
//                 statusText.setText("Error creating room");
//                 ex.printStackTrace();
//             }
//         });

//         approveBtn.setDisable(true);
//         approveBtn.setOnAction(e -> {
//             Firestore db = FirebaseMultiplayer.getFireStore();
//             db.collection("rooms").document(roomField.getText()).update("approved", true);
//             try {
//                 GamePage.startGame(stage, roomField.getText(), "player1");
//             } catch (Exception e1) {
                
//                 e1.printStackTrace();
//             }
//         });

//         VBox layout = new VBox(10, roomField, createBtn, statusText, approveBtn);
//         layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

//         StackPane root = new StackPane();
//         root.setPrefSize(1000, 800); // Adjust if needed
//         root.getChildren().add(layout);

//         // Add background image
//         root.setStyle(
//             "-fx-background-image: url('\\Assets\\Images\\back.png');" +
//             "-fx-background-size: cover;" +
//             "-fx-background-repeat: no-repeat;" +
//             "-fx-background-position: center center;"
//         );

//         return root;
//     }

//     private void listenForPlayer2(String roomId, Stage stage) {
//         Firestore db = FirebaseMultiplayer.getFireStore();
//         DocumentReference roomRef = db.collection("rooms").document(roomId);
        
//         roomRef.addSnapshotListener((snapshot, error) -> {
//             if (snapshot != null && snapshot.exists()) {
//                 String p2 = snapshot.getString("player2");
//                 if (p2 != null && player2Name == null) {
//                     player2Name = p2;
//                     Platform.runLater(() -> {
//                         statusText.setText(p2 + " wants to join");
//                         approveBtn.setDisable(false);
//                     });
//                 }
//             }
//         });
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

import java.util.HashMap;
import java.util.Map;

public class player1 {
    private String player2Name;
    private final Text statusText = new Text();
    private final Button approveBtn = new Button("Approve & Start Game");

    public Parent getUI(Stage stage) {
        TextField roomField = new TextField();
        roomField.setPromptText("Enter Room ID");

        Button createBtn = new Button("Create Room");
        createBtn.setOnAction(e -> {
            try {
                Firestore db = FirebaseMultiplayer.getFireStore();
                Map<String, Object> roomData = new HashMap<>();
                roomData.put("player1", "Player1");
                roomData.put("player2", null);
                roomData.put("approved", false);
                roomData.put("turnPlayer1", true);
                roomData.put("turnPlayer2", false);
                roomData.put("turn", 0);
                roomData.put("player1score",2);
                roomData.put("player2score",2);

                db.collection("rooms").document(roomField.getText()).set(roomData);
                listenForPlayer2(roomField.getText(), stage);
                statusText.setText("Room created. Waiting for Player2...");
            } catch (Exception ex) {
                statusText.setText("Error creating room");
                ex.printStackTrace();
            }
        });

        approveBtn.setDisable(true);
        approveBtn.setOnAction(e -> {
            Firestore db = FirebaseMultiplayer.getFireStore();
            db.collection("rooms").document(roomField.getText()).update("approved", true);
            try {
                GamePage.startGame(stage, roomField.getText(), "player1");
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        });

        VBox layout = new VBox(10, roomField, createBtn, statusText, approveBtn);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // Wrapper with gradient background
        StackPane wrapper = new StackPane(layout);
        wrapper.setStyle("-fx-background-color: linear-gradient(to bottom right, #74ebd5, #9face6);");

        return wrapper;
    }

    private void listenForPlayer2(String roomId, Stage stage) {
        Firestore db = FirebaseMultiplayer.getFireStore();
        DocumentReference roomRef = db.collection("rooms").document(roomId);

        roomRef.addSnapshotListener((snapshot, error) -> {
            if (snapshot != null && snapshot.exists()) {
                String p2 = snapshot.getString("player2");
                if (p2 != null && player2Name == null) {
                    player2Name = p2;
                    Platform.runLater(() -> {
                        statusText.setText(p2 + " wants to join");
                        approveBtn.setDisable(false);
                    });
                }
            }
        });
    }
}
