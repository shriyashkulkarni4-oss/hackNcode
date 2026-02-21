package demo.View;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import javafx.animation.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.InputStream;
import java.util.*;

public class GameWithQuiz {
    private Stage gamStage;

    private final List<Image> walkFrames = new ArrayList<>();
    private final List<Image> slashFrames = new ArrayList<>();
    private final List<Image> deathFrames = new ArrayList<>();
    private final List<Image> victoryFrames = new ArrayList<>();
    private final List<Image> enemySlashFrames = new ArrayList<>();
    private final List<Image> enemyDeathFrames = new ArrayList<>();
    private final List<Image> enemyVictoryFrames = new ArrayList<>();

    private int playerLives = 5;
    private int enemyLives = 5;
    private List<QueryDocumentSnapshot> questions;
    private int currentQuestion = 0;

    private final ImageView character = new ImageView();
    private final ImageView enemy = new ImageView();
    private final ImageView bg1 = new ImageView(), bg2 = new ImageView();
    private final VBox quizBox = new VBox(10);
    private final Label questionLabel = new Label();
    private final ToggleGroup optionGroup = new ToggleGroup();
    private final VBox optionButtons = new VBox(5);
    private final Label livesLabel = new Label();
    private boolean questionLocked = false;

    public void startGame(Stage stage) throws Exception {
        this.gamStage=stage;
        initializeFirebase();
        loadFrames("/Assets/output_frames1", walkFrames);
        loadFrames("/Assets/output_frames_sword", slashFrames);
        loadFrames("/Assets/output_frames_death", deathFrames);
        loadFrames("/Assets/output_winning_victory", victoryFrames);
        loadFrames("/Assets/swrd", enemySlashFrames);
        loadFrames("/Assets/ended", enemyDeathFrames);
        loadFrames("/Assets/swrd", enemyVictoryFrames);

        loadQuestionsFromFirestore("Java", "FirstSteps");

        Image bgImage = new Image(getClass().getResource("/Assets/Images/back1.png").toExternalForm());
        bg1.setImage(bgImage); bg2.setImage(bgImage);
        bg1.setFitWidth(1200); bg2.setFitWidth(1200);
        bg1.setFitHeight(800); bg2.setFitHeight(800);
        bg2.setLayoutX(1200);

        character.setFitWidth(1000);
        character.setPreserveRatio(true);
        character.setLayoutX(-100);
        character.setLayoutY(250);

        //enemy.setFitWidth(1100);
        enemy.setFitWidth(1100);
        enemy.setPreserveRatio(true);
        enemy.setLayoutX(150);
        enemy.setLayoutY(200);
        character.setImage(slashFrames.get(0));
        enemy.setImage(enemySlashFrames.get(0));

        Pane world = new Pane(bg1, bg2, character, enemy);
        
        quizBox.setPadding(new Insets(10));
        quizBox.setAlignment(Pos.CENTER);
        quizBox.setStyle("-fx-background-color: rgba(166, 241, 244, 0.86); -fx-padding: 20; -fx-border-radius: 10;");
        quizBox.setLayoutX(250);
        quizBox.setLayoutY(50);
        quizBox.setMinWidth(500);

        livesLabel.setText("❤️ You: 5   💀 Enemy: 5");
        Button submit = new Button("Submit");
        submit.setOnAction(e -> handleAnswer());

        quizBox.getChildren().addAll(questionLabel, optionButtons, submit, livesLabel);
        world.getChildren().add(quizBox);

        Scene scene = new Scene(world, 1000, 800);
        stage.setScene(scene);
        stage.setTitle("🔥 Quiz Battle Game");
        stage.show();

        showNextQuestion();
    }

    private void handleAnswer() {
        if (questionLocked) return;
        RadioButton selected = (RadioButton) optionGroup.getSelectedToggle();
        if (selected == null) return;

        String userAns = selected.getText();
        String correctAns = questions.get(currentQuestion).getString("answer");

        questionLocked = true;
        if (userAns.equals(correctAns)) {
            enemyLives--;
            playSlashAnimation(true);
            animateColorGlowRight();
            animateCharacterHit(enemy);
        } else {
            playerLives--;
            playSlashAnimation(false);
            animateColorGlowWrong();
            animateCharacterHit(character);
        }

        updateLivesLabel();

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(e -> {
            currentQuestion++;
            if (playerLives == 0 || enemyLives == 0 || currentQuestion >= questions.size()) {
                endGame();
            } else {
                showNextQuestion();
                questionLocked = false;
            }
        });
        pause.play();
    }

    private void updateLivesLabel() {
        livesLabel.setText("❤️ You: " + playerLives + "   💀 Enemy: " + enemyLives);
    }

   private void endGame() {
    boolean playerWon = playerLives > 0;
    questionLabel.setText(playerWon ? "🎉 You Win!" : "☠️ You Died!");
    optionButtons.getChildren().clear();

    playEndAnimation(playerWon, () -> {
        if (playerWon) {
            VictoryPage vp =new VictoryPage();
            vp.startVictoryPage(gamStage);
        } else {
            new DefeatPage().startDefeat(gamStage);
        }
    });
}


    private void playSlashAnimation(boolean playerAttacking) {
        Timeline slash = new Timeline();
        List<Image> frames = playerAttacking ? slashFrames : enemySlashFrames;
        ImageView attacker = playerAttacking ? character : enemy;

        for (int i = 0; i < frames.size(); i++) {
            int idx = i;
            slash.getKeyFrames().add(new KeyFrame(Duration.millis(i * 100), e -> attacker.setImage(frames.get(idx))));
        }

        slash.setOnFinished(e -> {
            if (playerAttacking && !slashFrames.isEmpty()) {
                character.setImage(slashFrames.get(0));
            } else if (!playerAttacking && !enemySlashFrames.isEmpty()) {
                enemy.setImage(enemySlashFrames.get(0));
            }
        });

        slash.play();
    }

    private void playEndAnimation(boolean playerWon, Runnable onFinish) {
    List<Image> winnerFrames = playerWon ? victoryFrames : enemyVictoryFrames;
    List<Image> loserFrames = playerWon ? enemyDeathFrames : deathFrames;

    ImageView winner = playerWon ? character : enemy;
    ImageView loser = playerWon ? enemy : character;

    Timeline winnerAnim = new Timeline();
    Timeline loserAnim = new Timeline();

    for (int i = 0; i < winnerFrames.size(); i++) {
        int idx = i;
        winnerAnim.getKeyFrames().add(new KeyFrame(Duration.millis(i * 100), e -> winner.setImage(winnerFrames.get(idx))));
    }

    for (int i = 0; i < loserFrames.size(); i++) {
        int idx = i;
        loserAnim.getKeyFrames().add(new KeyFrame(Duration.millis(i * 100), e -> loser.setImage(loserFrames.get(idx))));
    }

    winnerAnim.setOnFinished(e -> onFinish.run()); // 🔥 run next page logic after win animation
    winnerAnim.play();
    loserAnim.play();
}


    private void showNextQuestion() {
        QueryDocumentSnapshot doc = questions.get(currentQuestion);
        questionLabel.setText((currentQuestion + 1) + ". " + doc.getString("question"));
        optionButtons.getChildren().clear();
        optionGroup.getToggles().clear();

        List<String> options = (List<String>) doc.get("options");
        for (String opt : options) {
            RadioButton btn = new RadioButton(opt);
            btn.setToggleGroup(optionGroup);
            optionButtons.getChildren().add(btn);
        }
        animateColorGlow(); 
        slideInQuizBox();
    }

    private void loadFrames(String path, List<Image> target) throws Exception {
        File dir = new File(getClass().getResource(path).toURI());
        File[] imgs = dir.listFiles((d, name) -> name.endsWith(".png"));
        Arrays.sort(imgs, Comparator.comparing(File::getName));
        for (File f : imgs) target.add(new Image(f.toURI().toString()));
    }
    


    private void initializeFirebase() throws Exception {
        InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("firebase-key1.json");
        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();
        if (FirebaseApp.getApps().isEmpty()) FirebaseApp.initializeApp(options);
    }

    private void loadQuestionsFromFirestore(String language, String level) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        CollectionReference ref = db.collection("languages").document(language)
                .collection("levels").document(level).collection("questions");
        questions = new ArrayList<>(ref.get().get().getDocuments());
        Collections.shuffle(questions);
    }
    private void goToVictoryPage() {
    gamStage.close(); // Close current stage
    VictoryPage vp = new VictoryPage();
    Stage victoryStage = new Stage();
    vp.startVictoryPage(victoryStage); // Reuse your existing method
   
}
 private void goToGameOverPage() {
    gamStage.close(); // Close current stage
    DefeatPage dp = new DefeatPage();
    Stage defeatStage = new Stage();
    dp.startDefeat(defeatStage); // Reuse your existing method
}
private void slideInQuizBox() {
    quizBox.setTranslateY(-100); // start above
    TranslateTransition slide = new TranslateTransition(Duration.millis(500), quizBox);
    slide.setToY(0); // move to original position
    slide.play();
}
private void animateColorGlow() {
    DropShadow glow = new DropShadow(20, Color.CYAN);
    glow.setSpread(0.6);
    quizBox.setEffect(glow);

    Timeline colorCycle = new Timeline(
        new KeyFrame(Duration.seconds(0),     new KeyValue(glow.colorProperty(), Color.RED)),
        new KeyFrame(Duration.seconds(1),     new KeyValue(glow.colorProperty(), Color.MAGENTA)),
        new KeyFrame(Duration.seconds(2),     new KeyValue(glow.colorProperty(), Color.YELLOW)),
        new KeyFrame(Duration.seconds(3),     new KeyValue(glow.colorProperty(), Color.LIME)),
        new KeyFrame(Duration.seconds(4),     new KeyValue(glow.colorProperty(), Color.CYAN))
    );
    colorCycle.setCycleCount(Timeline.INDEFINITE);
    colorCycle.setAutoReverse(true);
    colorCycle.play();
}
private void animateColorGlowWrong() {
    DropShadow glow = new DropShadow(20, Color.CYAN);
    glow.setSpread(0.6);
    quizBox.setEffect(glow);

    Timeline colorCycle = new Timeline(
        new KeyFrame(Duration.seconds(0),     new KeyValue(glow.colorProperty(), Color.RED)),
        new KeyFrame(Duration.seconds(1),     new KeyValue(glow.colorProperty(), Color.RED)),
        new KeyFrame(Duration.seconds(2),     new KeyValue(glow.colorProperty(), Color.RED)),
        new KeyFrame(Duration.seconds(3),     new KeyValue(glow.colorProperty(), Color.RED)),
        new KeyFrame(Duration.seconds(4),     new KeyValue(glow.colorProperty(), Color.RED))
    );
    colorCycle.setCycleCount(Timeline.INDEFINITE);
    colorCycle.setAutoReverse(true);
    colorCycle.play();
}
private void animateColorGlowRight() {
    DropShadow glow = new DropShadow(20, Color.CYAN);
    glow.setSpread(0.6);
    quizBox.setEffect(glow);

    Timeline colorCycle = new Timeline(
        new KeyFrame(Duration.seconds(0),     new KeyValue(glow.colorProperty(), Color.GREEN)),
        new KeyFrame(Duration.seconds(1),     new KeyValue(glow.colorProperty(), Color.GOLD)),
        new KeyFrame(Duration.seconds(2),     new KeyValue(glow.colorProperty(), Color.ROYALBLUE)),
        new KeyFrame(Duration.seconds(3),     new KeyValue(glow.colorProperty(), Color.PALETURQUOISE)),
        new KeyFrame(Duration.seconds(4),     new KeyValue(glow.colorProperty(), Color.GREEN))
    );
    colorCycle.setCycleCount(Timeline.INDEFINITE);
    colorCycle.setAutoReverse(true);
    colorCycle.play();
}
private void animateCharacterHit(ImageView target) {
    DropShadow redGlow = new DropShadow(40, Color.RED);
    redGlow.setSpread(0.8);
    target.setEffect(redGlow);

    Timeline blink = new Timeline(
        new KeyFrame(Duration.seconds(0), new KeyValue(redGlow.colorProperty(), Color.RED)),
        new KeyFrame(Duration.seconds(0.5), new KeyValue(redGlow.colorProperty(), Color.TRANSPARENT))
    );

    blink.setCycleCount(2);  // blink twice
    blink.setAutoReverse(true);
    blink.setOnFinished(e -> target.setEffect(null)); // remove glow after animation
    blink.play();
}
}
