package demo.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;

import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CreateRoomUI {

public void startRoomSelectionUI(Stage primaryStage) {
    // Create VBox with spacing and padding
    VBox vbox = new VBox(20);
    vbox.setAlignment(Pos.CENTER);
    vbox.setPadding(new Insets(30));
    vbox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

    // Optional: Border for debugging visibility
    vbox.setStyle("-fx-border-color: yellow; -fx-border-width: 2px;");

    // Background image
    BackgroundImage bgImg = new BackgroundImage(
        new Image(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm(), 
                  1000, 800, false, true),
        BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
        BackgroundPosition.CENTER, BackgroundSize.DEFAULT);

    vbox.setBackground(new Background(bgImg)); // Apply background to VBox

    // Room ID field
    TextField roomIdField = new TextField();
    roomIdField.setPromptText("Enter Room ID");
    roomIdField.setMaxWidth(200);

    // Buttons
    Button createRoomBtn = new Button("Create Room");
    Button joinRoomBtn = new Button("Join Room");
    Button quitButton = new Button("Quit");

    // Make quit button look clearly visible
    quitButton.setStyle("-fx-font-size: 16px; -fx-background-color: red; -fx-text-fill: white;");
    
    // Actions
    createRoomBtn.setOnAction(e -> {
        player1 p1 = new player1();
        Parent ui = p1.getUI(primaryStage);
        primaryStage.setScene(new Scene(ui));
        primaryStage.setTitle("Player 1 - Create Room");
    });

    joinRoomBtn.setOnAction(e -> {
        player2 p2 = new player2();
        Parent ui = p2.getUI(primaryStage);
        primaryStage.setScene(new Scene(ui));
        primaryStage.setTitle("Player 2 - Join Room");
    });

    quitButton.setOnAction(e -> {
        try {
            landing_ui landing = new landing_ui();
            landing.startLandingPage(primaryStage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    // Add all to VBox
    vbox.getChildren().addAll(roomIdField, createRoomBtn, joinRoomBtn, quitButton);

    // Wrap VBox in a StackPane (if needed)
    StackPane root = new StackPane(vbox);
    Scene scene = new Scene(root, 1000, 800);
    primaryStage.setScene(scene);
    primaryStage.setTitle("Room Selection");
    primaryStage.show();
}
}