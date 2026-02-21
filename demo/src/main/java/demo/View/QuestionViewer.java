package demo.View;

import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import demo.Model.FirestoreService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

public class QuestionViewer {
    private int currentIndex = 0;
    private List<QueryDocumentSnapshot> questions;
    private Label questionLabel;
    private VBox optionsBox;
    private ToggleGroup optionGroup;
    private Button nextButton;
    private String correctAnswer;

    public void showQuestionUI(Stage stage, String language, String level) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        questionLabel = new Label("Loading...");
        questionLabel.setWrapText(true);
        questionLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        optionsBox = new VBox(10);
        optionGroup = new ToggleGroup();

        nextButton = new Button("Next");
        nextButton.setOnAction(e -> handleNextQuestion());

        root.getChildren().addAll(questionLabel, optionsBox, nextButton);

        stage.setScene(new Scene(root, 500, 300));
        stage.setTitle("Quiz Viewer");
        stage.show();

        // Load questions
        loadQuestions(language, level);
    }

    private void loadQuestions(String language, String level) {
        try {
            FirestoreService.initialize();

            Firestore db = FirestoreClient.getFirestore();
            CollectionReference questionsRef = db.collection("languages")
                    .document(language)
                    .collection("levels")
                    .document(level)
                    .collection("questions");

            questions = questionsRef.get().get().getDocuments();

            if (questions.isEmpty()) {
                questionLabel.setText("No questions found.");
                nextButton.setDisable(true);
            } else {
                showCurrentQuestion();
            }
        } catch (Exception e) {
            questionLabel.setText("Error loading questions: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showCurrentQuestion() {
        if (currentIndex >= questions.size()) {
            questionLabel.setText("✅ Quiz completed!");
            optionsBox.getChildren().clear();
            nextButton.setDisable(true);
            return;
        }

        QueryDocumentSnapshot doc = questions.get(currentIndex);
        String questionText = doc.getString("question");
        List<String> options = (List<String>) doc.get("options");
        correctAnswer = doc.getString("answer");

        questionLabel.setText((currentIndex + 1) + ". " + questionText);
        optionsBox.getChildren().clear();
        optionGroup.getToggles().clear();

        for (String option : options) {
            RadioButton rb = new RadioButton(option);
            rb.setToggleGroup(optionGroup);
            optionsBox.getChildren().add(rb);
        }
    }

    private void handleNextQuestion() {
        RadioButton selected = (RadioButton) optionGroup.getSelectedToggle();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select an answer").show();
            return;
        }

        String selectedText = selected.getText();
        if (selectedText.equals(correctAnswer)) {
            new Alert(Alert.AlertType.INFORMATION, "✅ Correct!").showAndWait();
        } else {
            new Alert(Alert.AlertType.ERROR, "❌ Wrong! Correct: " + correctAnswer).showAndWait();
        }

        currentIndex++;
        showCurrentQuestion();
    }
}

