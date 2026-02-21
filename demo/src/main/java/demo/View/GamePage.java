
package demo.View;

import java.util.HashMap;
import java.util.Map;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.SetOptions;

import demo.Model.FirebaseMultiplayer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GamePage {

    static int[] player1LivesF = new int[1];
    static int[] player2LivesF = new int[1];

    public static void startGame(Stage stage, String roomId, String role) throws Exception {
        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);

        BackgroundImage backgroundImage = new BackgroundImage(new Image("\\Assets\\Images\\back.png"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
                new BackgroundSize(100, 100, true, true, true, false));
        root.setBackground(new Background(backgroundImage));

        Firestore db = FirebaseMultiplayer.getFireStore();
        DocumentReference docRef = db.collection("rooms").document(roomId);
        Boolean turn1Pl = docRef.get().get().getBoolean("turnPlayer1");
        Boolean turn2Pl = docRef.get().get().getBoolean("turnPlayer2");
        if ((turn1Pl == null || turn1Pl == false) && (turn2Pl == null || turn2Pl == false)) {
            if (role.equals("player1")) {
                db.collection("rooms").document(roomId).update("turnPlayer1", true);
                db.collection("rooms").document(roomId).update("turnPlayer2", false);
            }
        }
        if ((turn1Pl == null || turn1Pl == true) && (turn2Pl == null || turn2Pl == true)) {
            if (role.equals("player1")) {
                db.collection("rooms").document(roomId).update("turnPlayer1", true);
                db.collection("rooms").document(roomId).update("turnPlayer2", false);
            }
        }
        Map<String, Object> roomData = docRef.get().get().getData();
        if (roomData != null) {
            player1LivesF[0] = ((Long) roomData.getOrDefault("player1score", 2L)).intValue();
            player2LivesF[0] = ((Long) roomData.getOrDefault("player2score", 2L)).intValue();
        }
        Label info = new Label("Game Started as " + role);
        info.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label livesInfo = new Label();
        livesInfo.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
        updateLivesLabel(livesInfo, player1LivesF[0], player2LivesF[0]);

        ImageView player1 = new ImageView(new Image("\\Assets\\output_frames_sword\\frame_0_0.png"));
        ImageView player2 = new ImageView(new Image("\\Assets\\swrd\\frame_0_0.png"));
        player1.setFitWidth(400);
        player1.setFitHeight(200);
        player2.setFitWidth(400);
        player2.setFitHeight(200);
        HBox characters = new HBox(100, player1, player2);
        characters.setAlignment(Pos.CENTER);

        VBox questionBox = new VBox(10);
        questionBox.setMaxWidth(500);
        questionBox.setAlignment(Pos.CENTER);

        if ((turn1Pl && role.equals("player1")) || (turn2Pl && role.equals("player2"))) {
            TextField questionField = new TextField();
            questionField.setPromptText("Enter question");

            TextField optA = new TextField("A");
            TextField optB = new TextField("B");
            TextField optC = new TextField("C");
            TextField optD = new TextField("D");
            TextField answer = new TextField("Correct Option (A/B/C/D)");

            Button send = new Button("Send Question");

            send.setOnAction(e -> {
                Map<String, Object> questionMap = new HashMap<>();
                questionMap.put("question", questionField.getText());
                questionMap.put("A", optA.getText());
                questionMap.put("B", optB.getText());
                questionMap.put("C", optC.getText());
                questionMap.put("D", optD.getText());
                questionMap.put("correctAnswer", answer.getText());
                questionMap.put("answered", false);
                questionMap.put("selectedAnswer", "");

                Map<String, Object> questionData = new HashMap<>();
                questionData.put(role, questionMap);

                db.collection("rooms").document(roomId).set(Map.of("questions", questionData), SetOptions.merge());

                Alert a = new Alert(Alert.AlertType.INFORMATION, "Question sent. Waiting for answer...");
                a.show();

                try {
                    db.collection("rooms").document(roomId).update(
                            role.equals("player1") ? "turnPlayer1" : "turnPlayer2", false);
                    startGame(stage, roomId, role);
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            });

            questionBox.getChildren().addAll(questionField, optA, optB, optC, optD, answer, send);
        } else {
            Label waitLabel = new Label("Waiting for question...");
            waitLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #FFD700;");

            Label questionText = new Label();
            questionText.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");

            ToggleGroup optionsGroup = new ToggleGroup();
            RadioButton a = new RadioButton();
            a.setStyle(
                    "-fx-text-fill: white;" + // Text color
                            "-fx-font-size: 16px;" + // Font size
                            "-fx-font-weight: bold;" + // Bold text
                            "-fx-padding: 5 10 5 10;" + // Padding around the text
                            "-fx-background-color: transparent;" // Transparent background
            );
            RadioButton b = new RadioButton();
            b.setStyle(
                    "-fx-text-fill: white;" + // Text color
                            "-fx-font-size: 16px;" + // Font size
                            "-fx-font-weight: bold;" + // Bold text
                            "-fx-padding: 5 10 5 10;" + // Padding around the text
                            "-fx-background-color: transparent;" // Transparent background
            );
            RadioButton c = new RadioButton();
            c.setStyle(
                    "-fx-text-fill: white;" + // Text color
                            "-fx-font-size: 16px;" + // Font size
                            "-fx-font-weight: bold;" + // Bold text
                            "-fx-padding: 5 10 5 10;" + // Padding around the text
                            "-fx-background-color: transparent;" // Transparent background
            );
            RadioButton d = new RadioButton();
            d.setStyle(
                    "-fx-text-fill: white;" + // Text color
                            "-fx-font-size: 16px;" + // Font size
                            "-fx-font-weight: bold;" + // Bold text
                            "-fx-padding: 5 10 5 10;" + // Padding around the text
                            "-fx-background-color: transparent;" // Transparent background
            );
            a.setToggleGroup(optionsGroup);
            b.setToggleGroup(optionsGroup);
            c.setToggleGroup(optionsGroup);
            d.setToggleGroup(optionsGroup);
            Button submit = new Button("Submit Answer");
            submit.setDisable(true);

            DocumentReference dref = db.collection("rooms").document(roomId);
            dref.addSnapshotListener((snapshot, error) -> {
                if (snapshot != null && snapshot.exists()) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> questionsMap = (Map<String, Object>) snapshot.get("questions");
                    if (questionsMap != null) {
                        String opponent = role.equals("player1") ? "player2" : "player1";
                        @SuppressWarnings("unchecked")
                        Map<String, Object> questionData = (Map<String, Object>) questionsMap.get(opponent);

                        if (questionData != null && !(Boolean) questionData.getOrDefault("answered", false)) {
                            String q = (String) questionData.get("question");
                            String opA = (String) questionData.get("A");
                            String opB = (String) questionData.get("B");
                            String opC = (String) questionData.get("C");
                            String opD = (String) questionData.get("D");
                            String correctAns = (String) questionData.get("correctAnswer");

                            Platform.runLater(() -> {
                                questionText.setText(q);
                                a.setText("A: " + opA);
                                b.setText("B: " + opB);
                                c.setText("C: " + opC);
                                d.setText("D: " + opD);
                                submit.setDisable(false);
                                questionBox.getChildren().setAll(questionText, a, b, c, d, submit);
                            });

                            submit.setOnAction(ev -> {
                                RadioButton selected = (RadioButton) optionsGroup.getSelectedToggle();
                                if (selected != null) {
                                    String selectedAns = selected.getText().substring(0, 1);
                                    boolean isCorrect = selectedAns.equalsIgnoreCase(correctAns);

                                    Alert result = new Alert(Alert.AlertType.INFORMATION,
                                            isCorrect ? "Correct Answer!" : "Wrong Answer! Correct: " + correctAns);
                                    result.show();

                                    questionData.put("answered", true);
                                    questionData.put("selectedAnswer", selectedAns);
                                    questionsMap.put(opponent, questionData);

                                    Map<String, Object> update = new HashMap<>();
                                    update.put("questions", questionsMap);

                                    if (!isCorrect) {
                                        if (opponent.equals("player1")) {
                                            player1LivesF[0]--;
                                            db.collection("rooms").document(roomId).update("player1score",
                                                    player1LivesF[0]);
                                            animateSword(player1);
                                        } else {
                                            player2LivesF[0]--;
                                            db.collection("rooms").document(roomId).update("player2score",
                                                    player2LivesF[0]);
                                            animateSword(player2);
                                        }
                                    }

                                    updateLivesLabel(livesInfo, player1LivesF[0], player2LivesF[0]);

                                    if (player1LivesF[0] <= 0 || player2LivesF[0] <= 0) {
                                        showWinScreen(stage, player1LivesF[0], player2LivesF[0]);
                                        return;
                                    }

                                    db.collection("rooms").document(roomId).set(update, SetOptions.merge());
                                    db.collection("rooms").document(roomId).update(
                                            role.equals("player1") ? "turnPlayer1" : "turnPlayer2", true);

                                    try {
                                        startGame(stage, roomId, role);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            });
                        }
                    }
                }
            });

            questionBox.getChildren().addAll(waitLabel);
        }
        Button quitButton = new Button("Quit");
        quitButton.setStyle("-fx-font-size: 16px; -fx-background-color: red; -fx-text-fill: white;");
        quitButton.setOnAction(e -> {
            try {
                landing_ui landing = new landing_ui();
                landing.startLandingPage(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        root.getChildren().addAll(info, livesInfo, characters, questionBox, quitButton);
        Scene sc = new Scene(root, 1000, 800);
        Platform.runLater(() -> stage.setScene(sc));
    }

    private static void animateSword(ImageView player) {
        Timeline timeline = new Timeline();
        int frameCount = 4; // 4 rows and 4 columns

        int frameIndex = 0;
        for (int i = 0; i < frameCount; i++) {
            for (int j = 0; j < frameCount; j++) {
                final int row = i;
                final int col = j;
                final int delay = 100 * frameIndex;

                timeline.getKeyFrames().add(new KeyFrame(Duration.millis(delay), e -> {
                    try {
                        Image image = new Image(player.getClass()
                                .getResource("/Assets/output_frames_sword/frame_" + row + "_" + col + ".png")
                                .toExternalForm());
                        player.setImage(image);
                    } catch (Exception ex) {
                        System.out.println("Could not load frame: " + row + "_" + col);
                    }
                }));

                frameIndex++;
            }
        }

        timeline.setOnFinished(e -> {
            // Reset to idle image or first frame
            try {
                Image idle = new Image(
                        player.getClass().getResource("/Assets/output_frames_sword/frame_0_0.png").toExternalForm());
                player.setImage(idle);
            } catch (Exception ex) {
                System.out.println("Could not load idle frame.");
            }
        });

        timeline.play();
    }

    private static void updateLivesLabel(Label label, int p1Lives, int p2Lives) {
        label.setText("Player1 Lives: " + p1Lives + " | Player2 Lives: " + p2Lives);
    }

    private static void showWinScreen(Stage stage, int player1Lives, int player2Lives) {
        String winner = player1Lives > 0 ? "Player 1 Wins!" : "Player 2 Wins!";
        VBox winRoot = new VBox(20);
        winRoot.setAlignment(Pos.CENTER);
        winRoot.setStyle("-fx-background-color: black;");
        Label winLabel = new Label(winner);
        winLabel.setStyle("-fx-font-size: 28px; -fx-text-fill: lime;");
        winRoot.getChildren().add(winLabel);
        Scene winScene = new Scene(winRoot, 1000, 800);
        Platform.runLater(() -> stage.setScene(winScene));
    }

}
