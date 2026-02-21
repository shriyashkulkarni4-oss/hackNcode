package demo.View;

import java.util.Arrays;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class RoomSelectionUI {

    public void startRoomSelectionUI(Stage stage) {
        // Background
        Image backimg = new Image(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm());
        ImageView backview = new ImageView(backimg);
        backview.setFitWidth(1000);
        backview.setFitHeight(800);
        backview.setPreserveRatio(false);

        // Root layout
        StackPane root = new StackPane();
        VBox vbox = new VBox(30);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(40));

        // Title
        Text title = new Text("Multiplayer Room Selection");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setFill(Color.WHITE);
        title.setEffect(new DropShadow(5, Color.BLACK));

        // Buttons
        Button createRoomBtn = new Button("Create Room");
        Button joinRoomBtn = new Button("Join Room");

        // Styling
        List<Button> buttons = Arrays.asList(createRoomBtn, joinRoomBtn);
        for (Button btn : buttons) {
            btn.setPrefWidth(250);
            btn.setPrefHeight(60);
            btn.setStyle("-fx-background-color: linear-gradient(to bottom right, #2196F3, #21CBF3); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;");
            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: linear-gradient(to bottom right, #1E88E5, #00ACC1); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: linear-gradient(to bottom right, #2196F3, #21CBF3); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;"));
        }

        // Button Actions — USE YOUR player1 and player2 UIs
        createRoomBtn.setOnAction(e -> {
            player1 p1 = new player1();
            Scene scene = new Scene(p1.getUI(stage), 1000, 800);
            stage.setScene(scene);
            stage.setTitle("Create Room");
        });

        joinRoomBtn.setOnAction(e -> {
            player2 p2 = new player2();
            Scene scene = new Scene(p2.getUI(stage), 1000, 800);
            stage.setScene(scene);
            stage.setTitle("Join Room");
        });

        Button quitButton = new Button("Back");
        quitButton.setStyle("-fx-font-size: 16px; -fx-background-color: orange; -fx-text-fill: white;");
        quitButton.setStyle("-fx-background-color: linear-gradient(to bottom right, #f39121ff, #e1ba58ff); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;");
            quitButton.setOnMouseEntered(e -> quitButton.setStyle("-fx-background-color: linear-gradient(to bottom right, #eb445aff, #eb431eff); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;"));
            quitButton.setOnMouseExited(e -> quitButton.setStyle("-fx-background-color: linear-gradient(to bottom right, #ec704bff, #ea402dff); " +
              "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;"));
        
        quitButton.setOnAction(e -> {
            try {
                landing_ui landing = new landing_ui();
                landing.startLandingPage(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Add elements
        vbox.getChildren().addAll(title, createRoomBtn, joinRoomBtn,quitButton);
        root.getChildren().addAll(backview, vbox);

        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.setTitle("Room Selection");
        stage.show();
    }
}

