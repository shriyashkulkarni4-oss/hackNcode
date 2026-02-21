package demo.View;

import demo.Model.GameModelHL;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GameViewHL {
    private final GameModelHL model;
    private StackPane root;
    private VBox gameScreen;
    private Label currentTermLabel;
    private Label nextTermLabel;
    private Label currentVolumeLabel;
    public Label nextVolumeLabel;
    private ImageView leftImageView;
    private ImageView rightImageView;
    private Circle vsCircle;
    private Label scoreLabel;
    private Label highScoreLabel;
    private Label vsLabel;
    private Button higherBtn;
    private Button lowerBtn;
    private VBox gameOverScreen;
    private Stage Pstage;

    public GameViewHL(GameModelHL model) {
        this.model = model;
    }
    
    public void setupUI(Stage stage) {
        Pstage = stage;
        root = new StackPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0f2027, #203a43, #2c5364);");
        Scene scene = new Scene(root, 1000, 800);  // Reduced window size
        stage.setScene(scene);
        stage.setTitle("Higher or Lower: Search Volume Game");
    }
    
    public void createGameScreen() {
        gameScreen = new VBox(20);  // Reduced spacing
        gameScreen.setAlignment(Pos.CENTER);
        gameScreen.setPadding(new Insets(15));  // Reduced padding
        gameScreen.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08); -fx-background-radius: 15;");
        
        // Score display
        HBox scoreBox = new HBox(20);  // Reduced spacing
        scoreBox.setAlignment(Pos.TOP_RIGHT);
        scoreBox.setPadding(new Insets(10));  // Reduced padding
        
        highScoreLabel = new Label("High Score: " + model.getHighScore());
        highScoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));  // Smaller font
        highScoreLabel.setTextFill(Color.GOLD);
        highScoreLabel.setEffect(new DropShadow(5, Color.BLACK));
        
        scoreLabel = new Label("Score: " + model.getCurrentScore());
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Smaller font
        scoreLabel.setTextFill(Color.WHITE);
        scoreLabel.setEffect(new DropShadow(5, Color.BLACK));
        
        scoreBox.getChildren().addAll(highScoreLabel, scoreLabel);
        
        // Game area
        HBox gameArea = new HBox(30);  // Reduced spacing
        gameArea.setAlignment(Pos.CENTER);
        
        // Left card
        VBox leftCard = createTermCard(true);
        
        // VS circle (smaller)
        vsCircle = new Circle(40);  // Reduced size
        vsCircle.setFill(new RadialGradient(0, 0, 0.5, 0.5, 0.5, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.WHITE), new Stop(1, Color.LIGHTGRAY)));
        vsCircle.setEffect(new DropShadow(10, Color.BLACK));
        
        vsLabel = new Label("VS");
        vsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));  // Smaller font
        vsLabel.setTextFill(Color.BLACK);
        
        StackPane vsPane = new StackPane(vsCircle, vsLabel);
        vsPane.setAlignment(Pos.CENTER);
        
        // Right card
        VBox rightCard = createTermCard(false);
        
        gameArea.getChildren().addAll(leftCard, vsPane, rightCard);
        
        // Buttons
        HBox buttonBox = new HBox(30);  // Reduced spacing
        buttonBox.setAlignment(Pos.CENTER);
        
        higherBtn = createGameButton("HIGHER", true);
        lowerBtn = createGameButton("LOWER", false);
        
        buttonBox.getChildren().addAll(higherBtn, lowerBtn);
        
        // Question label
        Label questionLabel = new Label("Has more monthly searches?");
        questionLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));  // Smaller font
        questionLabel.setTextFill(Color.WHITE);
        questionLabel.setEffect(new DropShadow(5, Color.BLACK));
        
        gameScreen.getChildren().addAll(scoreBox, gameArea, questionLabel, buttonBox);
        
        root.getChildren().clear();
        root.getChildren().add(gameScreen);
    }
    
    private VBox createTermCard(boolean isLeft) {
        VBox card = new VBox(15);  // Reduced spacing
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));  // Reduced padding
        card.setStyle("-fx-background-color: rgba(255, 255, 255, 0.12); -fx-background-radius: 15;");
        card.setMinSize(300, 350);  // Reduced card size
        
        Label termLabel = new Label("?");
        termLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));  // Smaller font
        termLabel.setTextFill(Color.WHITE);
        termLabel.setEffect(new DropShadow(5, Color.BLACK));
        
        ImageView imageView = new ImageView();
        imageView.setFitWidth(180);  // Smaller image
        imageView.setFitHeight(180);  // Smaller image
        imageView.setPreserveRatio(true);
        imageView.setEffect(new Glow(0.3));
        
        Image placeholder = new Image("https://cdn-icons-png.flaticon.com/512/1178/1178479.png");
        imageView.setImage(placeholder);
        
        Label volumeLabel = new Label("??? searches/month");
        volumeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));  // Smaller font
        volumeLabel.setTextFill(Color.LIGHTGRAY);
        
        card.getChildren().addAll(termLabel, imageView, volumeLabel);
        
        if (isLeft) {
            currentTermLabel = termLabel;
            currentVolumeLabel = volumeLabel;
            leftImageView = imageView;
        } else {
            nextTermLabel = termLabel;
            nextVolumeLabel = volumeLabel;
            rightImageView = imageView;
        }
        
        return card;
    }
    
    private Button createGameButton(String text, boolean isHigher) {
        Button btn = new Button(text);
        btn.setPrefSize(180, 50);  // Smaller buttons
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Smaller font
        
        LinearGradient gradient = isHigher ? 
            new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.LIMEGREEN), new Stop(1, Color.DARKGREEN)) :
            new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.ORANGERED), new Stop(1, Color.DARKRED));
        
        btn.setBackground(new Background(new BackgroundFill(gradient, new CornerRadii(25), Insets.EMPTY)));
        btn.setTextFill(Color.WHITE);
        btn.setEffect(new DropShadow(10, Color.BLACK));
        
        // Hover animation
        btn.setOnMouseEntered(event -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(200), btn);
            st.setToX(1.05);  // Less scaling
            st.setToY(1.05);  // Less scaling
            st.play();
            btn.setEffect(new DropShadow(15, Color.WHITE));
        });
        
        btn.setOnMouseExited(event -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(200), btn);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
            btn.setEffect(new DropShadow(10, Color.BLACK));
        });
        
        return btn;
    }
    
    public void updateTermDisplays() {
        currentTermLabel.setText(model.getCurrentTerm().term());
        nextTermLabel.setText(model.getNextTerm().term());
        
        animateVolumeCounter(currentVolumeLabel, model.getCurrentTerm().volume());
        nextVolumeLabel.setText("??? searches/month");
        
        loadImageForTerm(model.getCurrentTerm().term(), leftImageView);
        loadImageForTerm(model.getNextTerm().term(), rightImageView);
    }
    
    public void animateVolumeCounter(Label label, int targetVolume) {
        final int DURATION = 1000;  // Shorter duration
        final int STEPS = 30;       // Fewer steps
        final int step = targetVolume / STEPS;
        
        Timeline timeline = new Timeline();
        for (int i = 0; i <= STEPS; i++) {
            int currentValue = i * step;
            KeyFrame keyFrame = new KeyFrame(
                Duration.millis(i * DURATION / STEPS),
                e -> label.setText(String.format("%,d searches/month", currentValue))
            );
            timeline.getKeyFrames().add(keyFrame);
        }
        timeline.play();
    }
    
    private void loadImageForTerm(String term, ImageView imageView) {
        String imageUrl = model.getTermImages().getOrDefault(term, 
                "https://cdn-icons-png.flaticon.com/512/1178/1178479.png");
        
        try {
            Image image = new Image(imageUrl, true);
            imageView.setImage(image);
        } catch (Exception e) {
            Image defaultImage = new Image("https://cdn-icons-png.flaticon.com/512/1178/1178479.png");
            imageView.setImage(defaultImage);
        }
    }
    
    public void showResultFeedback(boolean correct) {
        Color color = correct ? Color.LIMEGREEN : Color.RED;
        vsCircle.setFill(new RadialGradient(0, 0, 0.5, 0.5, 0.5, true, CycleMethod.NO_CYCLE,
                new Stop(0, color.brighter()), new Stop(1, color.darker())));
        vsLabel.setTextFill(Color.WHITE);
        
        FadeTransition ft = new FadeTransition(Duration.millis(300), vsCircle);
        ft.setFromValue(0.7);
        ft.setToValue(1.0);
        ft.setCycleCount(4);
        ft.setAutoReverse(true);
        ft.play();
    }
    
    public void resetVSCircle() {
        vsCircle.setFill(new RadialGradient(0, 0, 0.5, 0.5, 0.5, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.WHITE), new Stop(1, Color.LIGHTGRAY)));
        vsLabel.setTextFill(Color.BLACK);
    }
    
    public Button showGameOver() {
        gameOverScreen = new VBox(30);  // Reduced spacing
        gameOverScreen.setAlignment(Pos.CENTER);
        gameOverScreen.setPadding(new Insets(30));  // Reduced padding
        gameOverScreen.setStyle("-fx-background-color: rgba(0, 0, 0, 0.85); -fx-background-radius: 20;");
        gameOverScreen.setMaxWidth(500);  // Smaller game over screen
        
        Label gameOverLabel = new Label("GAME OVER");
        gameOverLabel.setFont(Font.font("Arial", FontWeight.BOLD, 48));  // Smaller font
        gameOverLabel.setTextFill(Color.WHITE);
        gameOverLabel.setEffect(new DropShadow(10, Color.BLACK));
        
        Label scoreLabel = new Label("Your Score: " + model.getCurrentScore());
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));  // Smaller font
        scoreLabel.setTextFill(Color.WHITE);
        
        Label highScoreLabel = new Label("High Score: " + model.getHighScore());
        highScoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));  // Smaller font
        highScoreLabel.setTextFill(Color.GOLD);
        highScoreLabel.setEffect(new DropShadow(8, Color.BLACK));
        
        Button restartBtn = new Button("PLAY AGAIN");
        restartBtn.setPrefSize(250, 60);  // Smaller button
        restartBtn.setFont(Font.font("Arial", FontWeight.BOLD, 24));  // Smaller font
        restartBtn.setStyle("-fx-background-color: linear-gradient(to right, #00c9ff, #92fe9d); " +
                           "-fx-text-fill: #1a2a6c; -fx-background-radius: 30;");
        restartBtn.setEffect(new DropShadow(10, Color.BLACK));
        
        // Hover animation
        restartBtn.setOnMouseEntered(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(200), restartBtn);
            st.setToX(1.05);  // Less scaling
            st.setToY(1.05);  // Less scaling
            st.play();
        });
        
        restartBtn.setOnMouseExited(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(200), restartBtn);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });
        Button quitButton = new Button("Back");
        quitButton.setStyle("-fx-font-size: 16px; -fx-background-color: orange; -fx-text-fill: white;");
        quitButton.setStyle("-fx-background-color: linear-gradient(to bottom right, #f39121ff, #e1ba58ff); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;");
            quitButton.setOnMouseEntered(e -> quitButton.setStyle("-fx-background-color: linear-gradient(to bottom right, #e773d9ff, #c53defff); " +
                    "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;"));
            quitButton.setOnMouseExited(e -> quitButton.setStyle("-fx-background-color: linear-gradient(to bottom right, #4bd1ecff, #2d69eaff); " +
              "-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 12;"));
        
        quitButton.setOnAction(e -> {
            try {
                landing_ui landing = new landing_ui();
                landing.startLandingPage(Pstage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        gameOverScreen.getChildren().addAll(gameOverLabel, scoreLabel, highScoreLabel, restartBtn,quitButton);
        
        // Add to root with fade animation
        FadeTransition ft = new FadeTransition(Duration.seconds(1), gameOverScreen);
        ft.setFromValue(0);
        ft.setToValue(1);
        
        root.getChildren().add(gameOverScreen);
        ft.play();
        
        return restartBtn;
    }
    
    // Getters for controller
    public Button getHigherBtn() { return higherBtn; }
    public Button getLowerBtn() { return lowerBtn; }
    public StackPane getRoot() { return root; }
    public VBox getGameOverScreen() { return gameOverScreen; }
}