package demo.View;

import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class DefeatPage {

    public void startDefeat(Stage stage) {
        // Background image
        Image backgroundImg = new Image(getClass().getResource("/Assets/Images/defeat_image.png").toExternalForm());
        ImageView background = new ImageView(backgroundImg);
        background.setFitHeight(800);
        background.setFitWidth(1000);
        background.setPreserveRatio(false);

        // Retry button
        ImageView retryButton = createButton("/Assets/Images/retry_box.png", 300, 300);
        retryButton.setTranslateX(300);
        retryButton.setTranslateY(330);

        retryButton.setOnMouseClicked(e -> {
             System.out.println("Retry Clicked!");
           GameWithQuiz game = new GameWithQuiz();
            try {
                game.startGame(stage);
            } catch (Exception e1) {
                
                e1.printStackTrace();
            } 
        });

        // Learn button
        ImageView learnButton = createButton("/Assets/Images/learn.png", 300, 300);
        learnButton.setTranslateX(-300);
        learnButton.setTranslateY(330);

        learnButton.setOnMouseClicked(e -> {
            System.out.println("Learn Clicked!");
            
          new learning_java().startLearningJava(stage);
        });

        
        StackPane root = new StackPane(background, retryButton, learnButton);
        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }

    private ImageView createButton(String path, double width, double height) {
        Image img = new Image(getClass().getResource(path).toExternalForm());
        ImageView btn = new ImageView(img);
        btn.setFitHeight(height);
        btn.setFitWidth(width);

        btn.setOnMouseEntered(e -> {
            btn.setScaleX(1.08);
            btn.setScaleY(1.08);
        });

        btn.setOnMouseExited(e -> {
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
        });

        btn.setOnMousePressed(e -> {
            btn.setEffect(new DropShadow(20, Color.GOLD));
            btn.setScaleX(1.1);
            btn.setScaleY(1.1);
        });

        btn.setOnMouseReleased(e -> {
            btn.setEffect(null);
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
        });

        return btn;
    }
}
