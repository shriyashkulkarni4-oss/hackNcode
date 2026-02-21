package demo.View;

import javafx.application.Application;
import javafx.stage.Stage;

public class QuestionViewerApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        QuestionViewer viewer = new QuestionViewer();
        viewer.showQuestionUI(primaryStage, "Java", "FirstSteps");  // ← Update language/level here
    }

    public static void main(String[] args) {
        launch(args);
    }
}

