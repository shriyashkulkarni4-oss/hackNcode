package demo.View;

import demo.Controller.Admin_Controls;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;

public class AdminPage {
    private final Admin_Controls controller = new Admin_Controls();

    public void show(Stage stage) {
        Label langLabel = new Label("Language:");
        TextField langField = new TextField();

        Label levelLabel = new Label("Level:");
        TextField levelField = new TextField();

        Label questionLabel = new Label("Question:");
        TextArea questionArea = new TextArea();

        Label optionsLabel = new Label("Options (comma-separated):");
        TextField optionsField = new TextField();

        Label answerLabel = new Label("Answer:");
        TextField answerField = new TextField();

        Button submit = new Button("Submit Question");

        submit.setOnAction(e -> {
            String lang = langField.getText();
            String level = levelField.getText();
            String question = questionArea.getText();
            List<String> options = Arrays.asList(optionsField.getText().split(","));
            String answer = answerField.getText();

            controller.addNewQuestion(lang.trim(), level.trim(), question.trim(), options, answer.trim());
            new Alert(Alert.AlertType.INFORMATION, "Question Added!").show();
        });

        GridPane layout = new GridPane();
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(20));

        layout.add(langLabel, 0, 0); layout.add(langField, 1, 0);
        layout.add(levelLabel, 0, 1); layout.add(levelField, 1, 1);
        layout.add(questionLabel, 0, 2); layout.add(questionArea, 1, 2);
        layout.add(optionsLabel, 0, 3); layout.add(optionsField, 1, 3);
        layout.add(answerLabel, 0, 4); layout.add(answerField, 1, 4);
        layout.add(submit, 1, 5);

        stage.setScene(new Scene(layout, 600, 400));
        stage.setTitle("Admin - Add Question");
        stage.show();
    }
}