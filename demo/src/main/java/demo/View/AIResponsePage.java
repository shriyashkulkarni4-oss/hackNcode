package demo.View;

import demo.Model.ai_Api;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class AIResponsePage {
    private String selectedTopic;
    private Stage mainStage;
private Scene previousScene;

    public AIResponsePage(String selectedTopic,Stage mainStage, Scene previousScene) {
        this.selectedTopic = selectedTopic;
        this.mainStage = mainStage;
    this.previousScene = previousScene;
         
    }

    public Scene createScene() {
        // Background image
        // Text heading = new Text(selectedTopic);
        // heading.setFont(Font.font("Times New Roman",FontWeight.BOLD, 30));
        // VBox vb = new VBox(heading);
        Image bgImage = new Image(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm());
        ImageView backgroundView = new ImageView(bgImage);
        backgroundView.setFitWidth(1000);
        backgroundView.setFitHeight(800);
        ai_Api call_for_response = new ai_Api();
        // AI response text
        Text heading = new Text(selectedTopic);
        heading.setFont(new Font(40));
        heading.setFill(Color.GOLD);
        heading.setFont(Font.font("Times New Roman",FontWeight.BOLD,40));
        Text responseText = new Text(call_for_response.callGeminiAPI(selectedTopic, "Java"));
        responseText.setFont(Font.font("Consolas", FontWeight.NORMAL, 18));
        responseText.setFill(Color.GOLD);
        responseText.setFont(Font.font("Times New Roman", FontWeight.BOLD, 20));
        responseText.setWrappingWidth(750);

        VBox contentBox = new VBox(10, responseText);
        contentBox.setPadding(new Insets(10));
        contentBox.setAlignment(Pos.TOP_LEFT);
        
        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true); // En
        scrollPane.setPrefSize(800, 600);
        
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent");
        scrollPane.setPadding(new Insets(20));

        VBox responseBox = new VBox(scrollPane);
        responseBox.setAlignment(Pos.CENTER);
        responseBox.setMaxWidth(980);
        responseBox.setMaxHeight(600);
        responseBox.setPadding(new Insets(20));
        responseBox.setStyle(
            "-fx-background-color: rgba(0, 0, 0, 0); " +
            "-fx-border-color: gold; " +
            "-fx-border-radius: 15; " +
            "-fx-background-radius: 15;"
        );
         
        StackPane root = new StackPane(backgroundView, responseBox,heading);
        root.getChildren().add(new Button("← Back") {{
    setStyle("-fx-background-color: #444; -fx-text-fill: white; -fx-font-size: 16px;");
    setTranslateX(-300);
    setTranslateY(330);

    setOnMouseEntered(e -> setStyle("-fx-background-color: #666; -fx-text-fill: white; -fx-font-size: 16px;"));
    setOnMouseExited(e -> setStyle("-fx-background-color: #444; -fx-text-fill: white; -fx-font-size: 16px;"));
    
    setOnAction(e -> mainStage.setScene(previousScene)); // <-- this switches back!
}});
        StackPane.setAlignment(heading, Pos.TOP_CENTER);
        StackPane.setAlignment(responseBox, Pos.CENTER);
        // StackPane.setAlignment(vb, Pos.TOP_CENTER);
        return new Scene(root, 1000, 800);
    }
}

