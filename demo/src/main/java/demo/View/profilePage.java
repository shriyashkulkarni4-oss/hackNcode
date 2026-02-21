/*package demo.View;

import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class profilePage {

    public void startProfilePage(Stage stage) {

        HBox progressBox = new HBox(10);
        progressBox.setPadding(new Insets(10));
        progressBox.setAlignment(Pos.CENTER);
        progressBox.setMaxWidth(800);
        progressBox.setMaxHeight(650);
        progressBox.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: #4b2e0f;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 40;" +
                "-fx-border-radius:50");

        ImageView background = new ImageView(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm());
        background.setFitHeight(800);
        background.setFitWidth(1000);

        Label profile = new Label("PROFILE");
        profile.setFont(Font.font("Times New Roman", 50));
        profile.setTextFill(Color.GOLD);

        ImageView profileImage = new ImageView(getClass().getResource("/Assets/Images/profile_image-removebg-preview.png").toExternalForm());
        profileImage.setFitWidth(150);
        profileImage.setFitHeight(150);
        profileImage.setTranslateX(-250);

        Label profileName = new Label("@KnightCoder");
        profileName.setFont(Font.font("Times New Roman", 30));
        profileName.setTextFill(Color.GOLD);
        profileName.setTranslateX(-255);

        VBox vb1 = new VBox();
        vb1.setAlignment(Pos.CENTER_LEFT);
        vb1.setPrefHeight(120);
        vb1.setPrefWidth(240);
        vb1.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: #4b2e0f;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 40;" +
                "-fx-border-radius:5");
        vb1.setTranslateX(-260);
        vb1.setTranslateY(20);

        ImageView coin = new ImageView(getClass().getResource("/Assets/Images/coin-removebg-preview.png").toExternalForm());
        coin.setFitHeight(30);
        coin.setFitWidth(30);
        coin.setTranslateX(10);
        coin.setTranslateY(-10);

        Label userName = new Label("UserName");
        userName.setTextFill(Color.GOLD);
        userName.setFont(Font.font("Times New Roman", 23));
        userName.setTranslateX(20);
        userName.setTranslateY(-10);

        Label userNameNo = new Label("12");
        userNameNo.setFont(new Font(25));
        userNameNo.setTranslateX(50);
        userNameNo.setTranslateY(-13);
        userNameNo.setTextFill(Color.GOLD);

        ImageView coinPouch = new ImageView(getClass().getResource("/Assets/Images/coinPouch-removebg-preview.png").toExternalForm());
        coinPouch.setFitHeight(40);
        coinPouch.setFitWidth(40);
        coinPouch.setTranslateX(10);

        Label coinsLabel = new Label("Coins");
        coinsLabel.setTextFill(Color.GOLD);
        coinsLabel.setTranslateX(20);
        coinsLabel.setTranslateY(5);
        coinsLabel.setFont(Font.font("Times New Roman", 23));

        Label Coincollect = new Label("4200");
        Coincollect.setFont(new Font(25));
        Coincollect.setTranslateX(60);
        Coincollect.setTextFill(Color.GOLD);

        HBox data1 = new HBox(coin, userName, userNameNo);
        HBox data2 = new HBox(coinPouch, coinsLabel, Coincollect);
        vb1.getChildren().addAll(data1, data2);

        ImageView beginner = new ImageView(getClass().getResource("/Assets/Images/beginner-removebg-preview.png").toExternalForm());
        beginner.setFitHeight(170);
        beginner.setFitWidth(230);
        beginner.setTranslateY(140);
        beginner.setTranslateX(-270);

        ImageView backbtn = new ImageView(getClass().getResource("/Assets/Images/back-removebg-preview.png").toExternalForm());
        backbtn.setFitHeight(200);
        backbtn.setFitWidth(200);
        backbtn.setTranslateY(100);
        backbtn.setTranslateX(-250);

        DropShadow glow1 = new DropShadow(0, Color.ORANGE);
        glow1.setRadius(20);

        backbtn.setOnMousePressed(e -> {
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100), backbtn);
            up.setByY(-3);
            up.play();
            backbtn.setEffect(glow1);
        });

        backbtn.setOnMouseReleased(e -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), backbtn);
            down.setByY(3);
            down.play();
            backbtn.setEffect(null);
        });

        backbtn.setOnMouseEntered(e -> {
            backbtn.setScaleX(1.05);
            backbtn.setScaleY(1.05);
        });

        backbtn.setOnMouseExited(e -> {
            backbtn.setScaleX(1);
            backbtn.setScaleY(1);
        });

        VBox vb = new VBox(profile, profileImage, profileName, vb1, backbtn);
        progressBox.getChildren().addAll(vb);

        ImageView UpdateProgressbtn = new ImageView(getClass().getResource("/Assets/Images/updatepr-removebg-preview.png").toExternalForm());
        UpdateProgressbtn.setFitHeight(200);
        UpdateProgressbtn.setFitWidth(300);
        UpdateProgressbtn.setTranslateY(250);
        UpdateProgressbtn.setTranslateX(-30);

        DropShadow glow2 = new DropShadow(0, Color.ORANGE);
        glow2.setRadius(20);

        UpdateProgressbtn.setOnMousePressed(e -> {
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100), UpdateProgressbtn);
            up.setByY(-3);
            up.play();
            UpdateProgressbtn.setEffect(glow2);
        });

        UpdateProgressbtn.setOnMouseReleased(e -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), UpdateProgressbtn);
            down.setByY(3);
            down.play();
            UpdateProgressbtn.setEffect(null);
        });

        UpdateProgressbtn.setOnMouseEntered(e -> {
            UpdateProgressbtn.setScaleX(1.05);
            UpdateProgressbtn.setScaleY(1.05);
        });

        UpdateProgressbtn.setOnMouseExited(e -> {
            UpdateProgressbtn.setScaleX(1);
            UpdateProgressbtn.setScaleY(1);
        });

        ImageView SaveProfilebtn = new ImageView(getClass().getResource("/Assets/Images/saveProfile-removebg-preview.png").toExternalForm());
        SaveProfilebtn.setFitHeight(200);
        SaveProfilebtn.setFitWidth(350);
        SaveProfilebtn.setTranslateY(250);
        SaveProfilebtn.setTranslateX(250);

        SaveProfilebtn.setOnMousePressed(e -> {
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100), SaveProfilebtn);
            up.setByY(-3);
            up.play();
            SaveProfilebtn.setEffect(glow2);
        });

        SaveProfilebtn.setOnMouseReleased(e -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), SaveProfilebtn);
            down.setByY(3);
            down.play();
            SaveProfilebtn.setEffect(null);
        });

        SaveProfilebtn.setOnMouseEntered(e -> {
            SaveProfilebtn.setScaleX(1.05);
            SaveProfilebtn.setScaleY(1.05);
        });

        SaveProfilebtn.setOnMouseExited(e -> {
            SaveProfilebtn.setScaleX(1);
            SaveProfilebtn.setScaleY(1);
        });

        VBox conceptBox = new VBox();
        conceptBox.setPadding(new Insets(10));
        conceptBox.setAlignment(Pos.CENTER);
        conceptBox.setMaxWidth(470);
        conceptBox.setMaxHeight(320);
        conceptBox.setTranslateX(125);
        conceptBox.setTranslateY(40);
        conceptBox.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: #4b2e0f;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 0;" +
                "-fx-border-radius:10");

        Label concepts = new Label("Concepts");
        concepts.setTranslateY(-57);
        concepts.setTranslateX(-150);
        concepts.setTextFill(Color.GOLD);
        concepts.setFont(Font.font("Times New Roman", 28));

        CheckBox control = new CheckBox("Control");
        control.setTextFill(Color.GOLD);
        control.setTranslateX(-150);
        control.setTranslateY(-40);
        control.setStyle("-fx-font-size:20px;");

        CheckBox ArrayString = new CheckBox("Array+String");
        ArrayString.setTextFill(Color.GOLD);
        ArrayString.setTranslateX(-127);
        ArrayString.setTranslateY(-20);
        ArrayString.setStyle("-fx-font-size:20px;");

        CheckBox classObj = new CheckBox("Classes & Objects");
        classObj.setTextFill(Color.GOLD);
        classObj.setTranslateX(-105);
        classObj.setTranslateY(0);
        classObj.setStyle("-fx-font-size:20px;");

        CheckBox Inheritance = new CheckBox("Inheritance");
        Inheritance.setTextFill(Color.GOLD);
        Inheritance.setTranslateX(-135);
        Inheritance.setTranslateY(20);
        Inheritance.setStyle("-fx-font-size:20px;");

        CheckBox Polymorphism = new CheckBox("Polymorphism");
        Polymorphism.setTextFill(Color.GOLD);
        Polymorphism.setTranslateX(250);
        Polymorphism.setTranslateY(-60);
        Polymorphism.setStyle("-fx-font-size:20px;");

        CheckBox Abstraction = new CheckBox("Abstraction");
        Abstraction.setTextFill(Color.GOLD);
        Abstraction.setTranslateX(238);
        Abstraction.setTranslateY(-5);
        Abstraction.setStyle("-fx-font-size:20px;");

        CheckBox Exception = new CheckBox("Exceptions");
        Exception.setTextFill(Color.GOLD);
        Exception.setTranslateX(235);
        Exception.setTranslateY(45);
        Exception.setStyle("-fx-font-size:20px;");

        CheckBox JVM = new CheckBox("JVM");
        JVM.setTextFill(Color.GOLD);
        JVM.setTranslateX(208);
        JVM.setTranslateY(100);
        JVM.setStyle("-fx-font-size:20px;");

        Label mastery = new Label("Java Mastry");
        mastery.setFont(Font.font("Times New Roman", 25));
        mastery.setTextFill(Color.GOLD);
        mastery.setTranslateY(30);
        mastery.setTranslateX(-140);

        ProgressBar progressBar = new ProgressBar(0.6);
        progressBar.setStyle("-fx-accent:#4CAF50;");
        progressBar.getStyleClass().add("custom-progress-bar");
        progressBar.setMinWidth(350);
        progressBar.setPrefHeight(20);
        progressBar.setTranslateY(40);
        progressBar.setTranslateX(-30);

        Label percentage = new Label("60%");
        percentage.setFont(Font.font(20));
        percentage.setTextFill(Color.GOLD);
        percentage.setTranslateX(300);
        percentage.setTranslateY(170);

        conceptBox.getChildren().addAll(concepts, control, ArrayString, classObj, Inheritance, mastery, progressBar);

        ImageView bulb = new ImageView(getClass().getResource("/Assets/Images/bulb1-removebg-preview.png").toExternalForm());
        bulb.setFitWidth(100);
        bulb.setFitHeight(100);
        bulb.setTranslateY(-200);

        Label bulbtext = new Label("Logic Master");
        bulbtext.setFont(Font.font("Times New Roman", 20));
        bulbtext.setTextFill(Color.GOLD);
        bulbtext.setTranslateY(-150);

        ImageView Streak = new ImageView(getClass().getResource("/Assets/Images/streak1-removebg-preview.png").toExternalForm());
        Streak.setFitWidth(160);
        Streak.setFitHeight(160);
        Streak.setTranslateY(-190);
        Streak.setTranslateX(140);

        Label Streaktext = new Label("5-Day Streak");
        Streaktext.setFont(Font.font("Times New Roman", 20));
        Streaktext.setTextFill(Color.GOLD);
        Streaktext.setTranslateY(-150);
        Streaktext.setTranslateX(135);

        StackPane stackPane = new StackPane(background, progressBox, beginner, UpdateProgressbtn, SaveProfilebtn, conceptBox, percentage, Polymorphism, Abstraction, Exception, JVM, bulb, bulbtext, Streak, Streaktext);
        Scene scene = new Scene(stackPane, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }
}*/
package demo.View;

import com.google.cloud.firestore.*;
import demo.Model.Admin_Control;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.HashMap;
import java.util.Map;

public class profilePage{

    private final Firestore db = Admin_Control.db;
    private final String userId = "test"; // Replace with dynamic user ID

    public void startProfilePage(Stage primaryStage) {
        StackPane root = new StackPane();
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        Text title = new Text("PROFILE");
        title.setFont(Font.font("Verdana", 40));
        title.setFill(Color.WHITE);
        title.setEffect(new DropShadow());

        ImageView character = new ImageView();
        character.setFitHeight(200);
        character.setPreserveRatio(true);

        // Load character image
       /*  db.collection("users").document(userId).get().addListener(future -> {
            try {
                DocumentSnapshot doc = future.get();
                if (doc.exists()) {
                    String color = doc.getString("character_color");
                    if (color != null) {
                        character.setImage(new Image("/Assets/Images/" + color + "img.png"));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, Runnable::run);*/
        new Thread(() -> {
    try {
        Admin_Control.initializeFirebase();
        DocumentSnapshot doc = db.collection("users").document(userId).get().get();
        if (doc.exists()) {
            String color = doc.getString("character_color");
            if (color != null) {
                Image characterImage = new Image("/Assets/Images/" + color + "img.png");
                javafx.application.Platform.runLater(() -> {
                    character.setImage(characterImage);
                });
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}).start();


        ProgressBar progressBar = new ProgressBar(0.0);
        progressBar.setStyle("-fx-accent: #00ff00;");
        progressBar.setPrefWidth(300);
        Label percentage = new Label("0%");
        percentage.setTextFill(Color.WHITE);
        percentage.setFont(Font.font(18));
        HBox progressBox = new HBox(10, progressBar, percentage);
        progressBox.setAlignment(Pos.CENTER);

        // Checkboxes
        CheckBox[] allTopics = {
            new CheckBox("Control Statements"),
            new CheckBox("Arrays & Strings"),
            new CheckBox("Class & Objects"),
            new CheckBox("Inheritance"),
            new CheckBox("Polymorphism"),
            new CheckBox("Abstraction"),
            new CheckBox("Exception Handling"),
            new CheckBox("JVM")
        };

        VBox checkboxContainer = new VBox(10);
        checkboxContainer.setAlignment(Pos.CENTER);
        for (CheckBox cb : allTopics) {
            cb.setTextFill(Color.WHITE);
            cb.setFont(Font.font(16));
            cb.setOnAction(e -> updateProgressBar(allTopics, progressBar, percentage));
            checkboxContainer.getChildren().add(cb);
        }

        // Load checkboxes from Firestore
        /*db.collection("users").document(userId).get().addListener(future -> {
            try {
                DocumentSnapshot doc = future.get();
                if (doc.exists()) {
                    Map<String, Object> topics = (Map<String, Object>) doc.get("topics");
                    if (topics != null) {
                        for (CheckBox cb : allTopics) {
                            Boolean value = (Boolean) topics.get(cb.getText());
                            cb.setSelected(value != null && value);
                        }
                        updateProgressBar(allTopics, progressBar, percentage);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, Runnable::run);*/
        new Thread(() -> {
    try {
        Admin_Control.initializeFirebase();
        DocumentSnapshot doc = db.collection("users").document(userId).get().get();
        if (doc.exists()) {
            Map<String, Object> topics = (Map<String, Object>) doc.get("topics");
            if (topics != null) {
                javafx.application.Platform.runLater(() -> {
                    for (CheckBox cb : allTopics) {
                        Boolean value = (Boolean) topics.get(cb.getText());
                        cb.setSelected(value != null && value);
                    }
                    updateProgressBar(allTopics, progressBar, percentage);
                });
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}).start();


        // Save button
        Button saveBtn = new Button("Save Profile");
        saveBtn.setStyle("-fx-background-color: #32cd32; -fx-text-fill: white;");
        saveBtn.setOnAction(e -> {
            Map<String, Object> topicData = new HashMap<>();
            for (CheckBox cb : allTopics) {
                topicData.put(cb.getText(), cb.isSelected());
            }
            Map<String, Object> userData = new HashMap<>();
            userData.put("topics", topicData);
            db.collection("users").document(userId).set(userData, SetOptions.merge());
        });

        // Back button
        Button back = new Button("Back");
        back.setStyle("-fx-background-color: #ff6347; -fx-text-fill: white;");
        back.setTranslateX(20);
        back.setTranslateY(20);
        back.setOnAction(e -> {
        landing_ui lp = new landing_ui();
            lp.startLandingPage(new Stage());
            primaryStage.close();
        });
       

        vbox.getChildren().addAll(title, character, progressBox, checkboxContainer, saveBtn,back);
        root.getChildren().addAll(vbox);

        // Animate
        TranslateTransition tt = new TranslateTransition(Duration.millis(1000), vbox);
        tt.setFromY(-800);
        tt.setToY(0);
        tt.play();

        BackgroundImage bg = new BackgroundImage(new Image("/Assets/Images/Background_Image.png", 1300, 800, false, true),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        root.setBackground(new Background(bg));

        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Profile Page");
        primaryStage.show();
    }

    private void updateProgressBar(CheckBox[] checkboxes, ProgressBar bar, Label label) {
        long count = 0;
        for (CheckBox cb : checkboxes) {
            if (cb.isSelected()) count++;
        }
        double progress = count / (double) checkboxes.length;
        bar.setProgress(progress);
        label.setText((int)(progress * 100) + "%");
    }
}


