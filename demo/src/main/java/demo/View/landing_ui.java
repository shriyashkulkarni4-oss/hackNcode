package demo.View;

import javafx.util.*;

import demo.Controller.GameControllerHL;
import demo.Model.FirestoreService;
import demo.Model.GameModelHL;
import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class landing_ui {
    private GameModelHL model;
    private GameControllerHL controller;
    private GameViewHL view;
    final boolean[] isSelectedstart = {false};
    public boolean isSelectedprof = false;

    public void startLandingPage(Stage landingStage) {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);

        Text title = new Text("HackNCode");
        title.setFont(Font.font("Times New Roman", FontWeight.BOLD, 80));
        title.setFill(Color.GOLD);
        title.setEffect(dropShadow);

        Text subtitle = new Text("MASTER THE CODE, CONQUER THE REALM");
        subtitle.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        subtitle.setFill(Color.GOLD);
        subtitle.setEffect(dropShadow);

        VBox vb = new VBox(20, title, subtitle);
        vb.setAlignment(Pos.TOP_CENTER);
        StackPane.setAlignment(vb, Pos.TOP_CENTER);

        ImageView backview = new ImageView(new Image(getClass().getResource("/Assets/Images/back.png").toExternalForm()));
        backview.setFitWidth(1000);
        backview.setFitHeight(800);

        ImageView btn_view = new ImageView(new Image(getClass().getResource("/Assets/Images/startbtn.png").toExternalForm()));
        btn_view.setFitHeight(180);
        btn_view.setFitWidth(200);
        btn_view.setEffect(dropShadow);
        btn_view.setOnMouseEntered(e -> {
            btn_view.setScaleX(1.08);
            btn_view.setScaleY(1.08);
        });
        btn_view.setOnMouseExited(e -> {
            btn_view.setScaleX(1.0);
            btn_view.setScaleY(1.0);
        });
        btn_view.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                btn_view.setScaleX(1.1);
                btn_view.setScaleY(1.1);
                btn_view.setEffect(new DropShadow(20, Color.GOLD));
                 try {
                //new store().startStorePage(landingStage);
                new Java().startLevelPage(landingStage);
               
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            } else {
                btn_view.setScaleX(1.0);
                btn_view.setScaleY(1.0);
                btn_view.setEffect(null);
            }
        });

        ImageView profile_view = createButton("/Assets/Images/profile.png", dropShadow);
        ImageView settings_view = createButton("/Assets/Images/settings.png", dropShadow);
        ImageView learn_view = createButtonbuttons("/Assets/Images/learn.png", dropShadow);
        ImageView challenges_view = createButtonbuttons("/Assets/Images/multiplayer.png", dropShadow);
        ImageView storage_view = createButtonbuttons("/Assets/Images/store.png", dropShadow);
        ImageView aboutUS = createButton("/Assets/Images/aboutUsBtn-removebg-preview.png", dropShadow);
        ImageView HighorL = createButtonHorL("/Assets/Images/hORlbtn.png", dropShadow);
        ImageView notificationIcon = new ImageView(new Image(("/Assets/Images/noti.png")));
        notificationIcon.setFitWidth(80);
        notificationIcon.setFitHeight(80);
        notificationIcon.setEffect(dropShadow);
        notificationIcon.setTranslateX(-400);
        notificationIcon.setTranslateY(-250);
        Label badgeLabel = new Label("1");
        badgeLabel.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;");
        badgeLabel.setFont(Font.font(14));
        badgeLabel.setVisible(false);
        badgeLabel.setMinSize(20, 20);
        badgeLabel.setAlignment(Pos.CENTER);
        badgeLabel.setTranslateX(-400);  // Offset from icon
        badgeLabel.setTranslateY(-250);

        challenges_view.setOnMouseClicked(e -> {
            try{
                new RoomSelectionUI().startRoomSelectionUI(landingStage);
            }catch(Exception ex){
                ex.printStackTrace();
            }
        });
        storage_view.setOnMouseClicked(e -> {
            try {
                new store().startStorePage(landingStage);
               
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        aboutUS.setOnMouseClicked(e -> {
            try {
                new aboutUsPage().startAboutUsPage(landingStage);
               
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        settings_view.setOnMouseClicked(e -> {
            try {
                new SettingsPage().startSettings(landingStage);
               
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        profile_view.setOnMouseClicked(e -> {
            try {
            new profilePage().startProfilePage(landingStage);
               
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
         learn_view.setOnMouseClicked(e -> {
            try {
                //new store().startStorePage(landingStage);
                new Language_Page().startLanguagePage(landingStage);
               
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        HighorL.setOnMouseClicked(e -> {
            try{
                model = new GameModelHL();
                view = new GameViewHL(model);
                controller = new GameControllerHL(model, view);
                
                view.setupUI(landingStage);
                controller.startNewGame();
                
            }catch(Exception e1){
                e1.printStackTrace();
            }
        });

        ImageView charview = new ImageView(new Image(getClass().getResource("/Assets/Images/ochereimg1.png").toExternalForm()));
        charview.setEffect(dropShadow);
        charview.setTranslateY(79);
        charview.setScaleX(0.8);
        charview.setScaleY(0.8);
        StackPane.setAlignment(charview, Pos.CENTER);

        StackPane sp = new StackPane(backview, charview, vb, btn_view, profile_view, storage_view, learn_view, settings_view, challenges_view,aboutUS,HighorL);
        VBox notificationPane = new VBox(10);
        notificationPane.setStyle("-fx-background-color: #333333; -fx-padding: 20;");
        notificationPane.setPrefWidth(400);
        notificationPane.setAlignment(Pos.TOP_LEFT);
        notificationPane.setTranslateX(2000); // Initially hidden outside view
        notificationPane.setTranslateY(0);
        notificationPane.setMinHeight(800);
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            TranslateTransition hidePane = new TranslateTransition(Duration.millis(300), notificationPane);
            hidePane.setToX(2000);
            hidePane.play();
        });
        notificationPane.getChildren().add(backButton);

        notificationIcon.setOnMouseClicked(e -> {
            TranslateTransition showPane = new TranslateTransition(Duration.millis(300), notificationPane);
            showPane.setToX(600);  // Slide in (adjust to fit your UI)
            showPane.play();

            badgeLabel.setVisible(false);  // Hide once clicked
            FirestoreService.loadNotifications(notificationPane, badgeLabel); // Load fresh notifications
        });
        notificationIcon.setTranslateX(-420);
        notificationIcon.setTranslateY(-200);
        sp.getChildren().addAll(notificationIcon, badgeLabel, notificationPane);

        // Positioning
        btn_view.setTranslateX(370); btn_view.setTranslateY(300);
        profile_view.setTranslateX(-420); profile_view.setTranslateY(-320);
        settings_view.setTranslateX(420); settings_view.setTranslateY(-320);
        learn_view.setTranslateX(-370); learn_view.setTranslateY(180);
        challenges_view.setTranslateX(370); challenges_view.setTranslateY(180);
        storage_view.setTranslateX(-370); storage_view.setTranslateY(300);
        HighorL.setTranslateX(340);HighorL.setTranslateY(-100);
        aboutUS.setFitHeight(150);
        aboutUS.setFitWidth(250);
        aboutUS.setTranslateY(380); // lower than START button
        aboutUS.setTranslateX(0); 

        Scene sc = new Scene(sp, 1000, 800);
        landingStage.setScene(sc);
        landingStage.setTitle("HackNCode");
        landingStage.show();
    }

    private ImageView createButton(String path, DropShadow dropShadow) {
        ImageView view = new ImageView(new Image(getClass().getResource(path).toExternalForm()));
        view.setFitHeight(130);
        view.setFitWidth(130);
        view.setEffect(dropShadow);
        view.setOnMouseEntered(e -> {
            view.setScaleX(1.08);
            view.setScaleY(1.08);
        });
        view.setOnMouseExited(e -> {
            view.setScaleX(1.0);
            view.setScaleY(1.0);
        });
        view.setOnMouseClicked(e -> {
            isSelectedprof = !isSelectedprof;
            if (isSelectedprof) {
                view.setScaleX(1.1);
                view.setScaleY(1.1);
                view.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                view.setScaleX(1.0);
                view.setScaleY(1.0);
                view.setEffect(null);
            }
        });
        return view;
    }
    private ImageView createButtonHorL(String path, DropShadow dropShadow) {
        ImageView view = new ImageView(new Image(getClass().getResource(path).toExternalForm()));
        view.setFitHeight(200);
        view.setFitWidth(200);
        view.setEffect(dropShadow);
        view.setOnMouseEntered(e -> {
            view.setScaleX(1.08);
            view.setScaleY(1.08);
        });
        view.setOnMouseExited(e -> {
            view.setScaleX(1.0);
            view.setScaleY(1.0);
        });
        view.setOnMouseClicked(e -> {
            isSelectedprof = !isSelectedprof;
            if (isSelectedprof) {
                view.setScaleX(1.1);
                view.setScaleY(1.1);
                view.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                view.setScaleX(1.0);
                view.setScaleY(1.0);
                view.setEffect(null);
            }
        });
        return view;
    }
    private ImageView createButtonbuttons(String path, DropShadow dropShadow) {
        ImageView view = new ImageView(new Image(getClass().getResource(path).toExternalForm()));
        view.setFitHeight(180);
        view.setFitWidth(200);
        view.setEffect(dropShadow);
        view.setOnMouseEntered(e -> {
            view.setScaleX(1.08);
            view.setScaleY(1.08);
        });
        view.setOnMouseExited(e -> {
            view.setScaleX(1.0);
            view.setScaleY(1.0);
        });
        view.setOnMouseClicked(e -> {
            isSelectedprof = !isSelectedprof;
            if (isSelectedprof) {
                view.setScaleX(1.1);
                view.setScaleY(1.1);
                view.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                view.setScaleX(1.0);
                view.setScaleY(1.0);
                view.setEffect(null);
            }
        });
        return view;
    }
    
    
}