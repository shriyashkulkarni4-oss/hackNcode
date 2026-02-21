/*package demo.View;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

import java.util.HashMap;

public class learning_java extends Application {
    private final HashMap<String, StackPane> topicPanes = new HashMap<>();
    private String selectedTopic = null;
    Scene learning_java_Scene,ai_responseScene;
    Stage mainStage;

    @Override
    public void start(Stage primaryStage) {
        this.mainStage = primaryStage;

        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);

        Text title = new Text("CHOOSE TOPIC TO LEARN IN JAVA");
        title.setFont(Font.font("Times New Roman", FontWeight.BOLD, 40));
        title.setFill(Color.GOLD);
        title.setTextAlignment(TextAlignment.CENTER);

        String[] topics = {
            "BASIC JAVA", "CONTROL", "ARRAYS+STRINGS",
            "CLASS & OBJ", "INHERITANCE", "POLYMORPHISM",
            "ABSTRACTION", "EXCEPTIONS", "JVM"
        };

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(-40);
        grid.setAlignment(Pos.CENTER);

        int index = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                String topic = topics[index];
                StackPane pane = createTopicPane(topic);
                topicPanes.put(topic, pane);
                grid.add(pane, col, row);
                index++;
            }
        }

        StackPane backBtn = createControlPane("Back", false);
        StackPane continueBtn = createControlPane("Continue", true);

        HBox buttonBox = new HBox(30, backBtn, continueBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(10, title, grid, buttonBox);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));

        Image bgImage = new Image("/assets/bg.png");
        BackgroundImage bg = new BackgroundImage(
            bgImage,
            BackgroundRepeat.NO_REPEAT,
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.CENTER,
            new BackgroundSize(100, 100, true, true, true, true)
        );
        root.setBackground(new Background(bg));

        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Java Learning Menu");
        primaryStage.show();
    }

    private StackPane createTopicPane(String topic) {
        StackPane pane = new StackPane();
        pane.setPrefSize(150, 200);

        Image btnImage = new Image("/assets/image-removebg-preview.png");
        ImageView btnView = new ImageView(btnImage);
        btnView.setFitWidth(280);
        btnView.setFitHeight(200);

        Text label = new Text(topic);
        label.setFill(Color.GOLD);
        label.setFont(Font.font("Times New Roman", FontWeight.BOLD, 20));

        pane.getChildren().addAll(btnView, label);

        btnView.setOnMouseEntered(e -> {
            btnView.setScaleX(1.08);
            btnView.setScaleY(1.08);
        });
        btnView.setOnMouseExited(e -> {
            btnView.setScaleX(1.0);
            btnView.setScaleY(1.0);
        });

        btnView.setOnMouseClicked(e -> {
            if (!topic.equals(selectedTopic)) {
                resetAllTopics();
                selectedTopic = topic;
                btnView.setScaleX(1.1);
                btnView.setScaleY(1.1);
                btnView.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                selectedTopic = null;
                btnView.setScaleX(1.0);
                btnView.setScaleY(1.0);
                btnView.setEffect(null);
            }
        });

        return pane;
    }

    private StackPane createControlPane(String labelText, boolean isContinue) {
        StackPane pane = new StackPane();
        pane.setPrefSize(180, 80);

        Image img = new Image("/assets/image-removebg-preview.png");
        ImageView view = new ImageView(img);
        view.setFitWidth(280);
        view.setFitHeight(200);

        Text label = new Text(labelText);
        label.setFill(Color.GOLD);
        label.setFont(Font.font("Times New Roman", FontWeight.BOLD, 24));

        pane.getChildren().addAll(view, label);

        view.setOnMouseEntered(e -> {
            view.setScaleX(1.08);
            view.setScaleY(1.08);
        });
        view.setOnMouseExited(e -> {
            view.setScaleX(1.0);
            view.setScaleY(1.0);
        });

        view.setOnMouseClicked(e -> {
            if (isContinue && selectedTopic != null) {
                initializeAIPage(selectedTopic);
                view.setEffect(new DropShadow(20, Color.GOLD));
            } else if (!isContinue) {
                resetAllTopics();
                selectedTopic = null;
                view.setEffect(new DropShadow(20, Color.GOLD));
            }
        });

        return pane;
    }

    private void initializeAIPage(String selectedTopic) {
        AIResponsePage responsePage = new AIResponsePage(selectedTopic);
        Scene aiScene = responsePage.createScene();
        mainStage.setScene(aiScene);
    }

    private void resetAllTopics() {
        for (StackPane pane : topicPanes.values()) {
            ImageView view = (ImageView) pane.getChildren().get(0);
            view.setScaleX(1.0);
            view.setScaleY(1.0);
            view.setEffect(null);
        }
    }
}*/
package demo.View;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

import java.util.HashMap;

public class learning_java {
    private final HashMap<String, StackPane> topicPanes = new HashMap<>();
    private String selectedTopic = null;
    Scene learning_java_Scene, ai_responseScene;
    Stage mainStage;

    public void startLearningJava(Stage primaryStage) {
        this.mainStage = primaryStage;

        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);

        Text title = new Text("CHOOSE TOPIC TO LEARN IN JAVA");
        title.setFont(Font.font("Times New Roman", FontWeight.BOLD, 40));
        title.setFill(Color.GOLD);
        title.setTextAlignment(TextAlignment.CENTER);

        String[] topics = {
            "BASIC JAVA", "CONTROL", "ARRAYS+STRINGS",
            "CLASS & OBJ", "INHERITANCE", "POLYMORPHISM",
            "ABSTRACTION", "EXCEPTIONS", "JVM"
        };

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(-40);
        grid.setAlignment(Pos.CENTER);

        int index = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                String topic = topics[index];
                StackPane pane = createTopicPane(topic);
                topicPanes.put(topic, pane);
                grid.add(pane, col, row);
                index++;
            }
        }

        StackPane backBtn = createControlPane("Back", false);
        StackPane continueBtn = createControlPane("Continue", true);

        HBox buttonBox = new HBox(30, backBtn, continueBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(10, title, grid, buttonBox);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));

        Image bgImage = new Image(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm());
        BackgroundImage bg = new BackgroundImage(
            bgImage,
            BackgroundRepeat.NO_REPEAT,
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.CENTER,
            new BackgroundSize(100, 100, true, true, true, true)
        );
        root.setBackground(new Background(bg));
        Scene previousScene = primaryStage.getScene(); // current learning_java scene

AIResponsePage aiResponsePage = new AIResponsePage(selectedTopic, primaryStage, previousScene);
Scene newScene = aiResponsePage.createScene();
primaryStage.setScene(newScene);
        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Java Learning Menu");
        primaryStage.show();
    }

    private StackPane createTopicPane(String topic) {
        StackPane pane = new StackPane();
        pane.setPrefSize(150, 200);

        Image btnImage = new Image(getClass().getResource("/Assets/Images/image-removebg-preview.png").toExternalForm());
        ImageView btnView = new ImageView(btnImage);
        btnView.setFitWidth(280);
        btnView.setFitHeight(200);

        Text label = new Text(topic);
        label.setFill(Color.GOLD);
        label.setFont(Font.font("Times New Roman", FontWeight.BOLD, 20));

        pane.getChildren().addAll(btnView, label);

        btnView.setOnMouseEntered(e -> {
            btnView.setScaleX(1.08);
            btnView.setScaleY(1.08);
        });
        btnView.setOnMouseExited(e -> {
            btnView.setScaleX(1.0);
            btnView.setScaleY(1.0);
        });

        btnView.setOnMouseClicked(e -> {
            if (!topic.equals(selectedTopic)) {
                resetAllTopics();
                selectedTopic = topic;
                btnView.setScaleX(1.1);
                btnView.setScaleY(1.1);
                btnView.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                selectedTopic = null;
                btnView.setScaleX(1.0);
                btnView.setScaleY(1.0);
                btnView.setEffect(null);
            }
        });

        return pane;
    }

    private StackPane createControlPane(String labelText, boolean isContinue) {
        StackPane pane = new StackPane();
        pane.setPrefSize(180, 80);

        Image img = new Image(getClass().getResource("/Assets/Images/image-removebg-preview.png").toExternalForm());
        ImageView view = new ImageView(img);
        view.setFitWidth(280);
        view.setFitHeight(200);

        Text label = new Text(labelText);
        label.setFill(Color.GOLD);
        label.setFont(Font.font("Times New Roman", FontWeight.BOLD, 24));

        pane.getChildren().addAll(view, label);

        view.setOnMouseEntered(e -> {
            view.setScaleX(1.08);
            view.setScaleY(1.08);
        });
        view.setOnMouseExited(e -> {
            view.setScaleX(1.0);
            view.setScaleY(1.0);
        });

        view.setOnMouseClicked(e -> {
            if (isContinue && selectedTopic != null) {
                initializeAIPage(selectedTopic);
                view.setEffect(new DropShadow(20, Color.GOLD));
            } else if (!isContinue) {
                Language_Page languagePage = new Language_Page();
                languagePage.startLanguagePage(mainStage);
            }
        });

        return pane;
    }

    private void initializeAIPage(String selectedTopic) {
        
        Scene currentScene=mainStage.getScene();
        AIResponsePage responsePage = new AIResponsePage(selectedTopic, mainStage,currentScene);
        Scene aiScene = responsePage.createScene();
        mainStage.setScene(aiScene);
    }

    private void resetAllTopics() {
        for (StackPane pane : topicPanes.values()) {
            ImageView view = (ImageView) pane.getChildren().get(0);
            view.setScaleX(1.0);
            view.setScaleY(1.0);
            view.setEffect(null);
        }
    }
}


