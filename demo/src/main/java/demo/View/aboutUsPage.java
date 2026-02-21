/*package demo.View;

import javafx.animation.TranslateTransition;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class aboutUsPage {

    public void startAboutUsPage(Stage Mystage) {
        ImageView background = new ImageView(getClass().getResource("/Assets/Images/backAboutUs.jpg").toExternalForm());
        background.setFitWidth(1000);
        background.setFitHeight(800);

        ImageView aboutUs = new ImageView(getClass().getResource("/Assets/Images/aboutUsBtn-removebg-preview.png").toExternalForm());
        aboutUs.setFitWidth(400);
        aboutUs.setFitHeight(250);
        aboutUs.setTranslateY(-500);

        Label heading = new Label("Welcome to HackNcode");
        heading.setFont(Font.font("Times New Roman", 45));
        heading.setTextFill(Color.GOLD);
        heading.setTranslateY(-400);

        Label text1 = new Label("At HackNCode, we believe learning should be an adventure.\nWe're a small team of passionate developers, designers, and storytellers\n    who love blending coding education with immersive gameplay.");
        text1.setFont(Font.font("Times New Roman", 25));
        text1.setTextFill(Color.WHITE);
        text1.setTranslateY(-320);

        Label text2 = new Label("What started as a superX project among team quickly evolved\n into a full-fledged mission: to make coding fun, challenging, and\n unforgettable.");
        text2.setFont(Font.font("Times New Roman", 25));
        text2.setTextFill(Color.WHITE);
        text2.setTranslateY(-200);
        text2.setTranslateX(-40);

        Label heading2 = new Label("Our Mission");
        heading2.setFont(Font.font("Times New Roman", 35));
        heading2.setTextFill(Color.GOLD);
        heading2.setTranslateY(-120);

        Label text3 = new Label("To empower the next generation of coders by creating interactive,\n story-driven environments where players:");
        text3.setFont(Font.font("Times New Roman", 25));
        text3.setTextFill(Color.WHITE);
        text3.setTranslateY(-50);
        text3.setTranslateX(-40);

        Label text4 = new Label("• Learn real-world programming concepts\n• Face challenges that require logic and creativity\n• Grow at their own pace, while having fun");
        text4.setFont(Font.font("Times New Roman", 25));
        text4.setTextFill(Color.WHITE);
        text4.setTranslateY(40);
        text4.setTranslateX(-100);

        Label heading3 = new Label("Why Choose Us?");
        heading3.setFont(Font.font("Times New Roman", 35));
        heading3.setTextFill(Color.GOLD);
        heading3.setTranslateY(120);
        heading3.setTranslateX(-180);

        ImageView game = new ImageView(getClass().getResource("/Assets/Images/game-removebg-preview.png").toExternalForm());
        game.setFitHeight(60);
        game.setFitWidth(60);
        game.setTranslateY(170);
        game.setTranslateX(-350);

        Label text5 = new Label("Gamified Learning: Code your way through quests,\ndungeons, and fantasy worlds.");
        text5.setFont(Font.font("Times New Roman", 25));
        text5.setTextFill(Color.WHITE);
        text5.setTranslateY(180);
        text5.setTranslateX(-60);

        ImageView light = new ImageView(getClass().getResource("/Assets/Images/light-removebg-preview.png").toExternalForm());
        light.setFitHeight(60);
        light.setFitWidth(60);
        light.setTranslateY(235);
        light.setTranslateX(-350);

        Label text6 = new Label("Community Focus: Connect, compete, and collaborate\nwith fellow learners.");
        text6.setFont(Font.font("Times New Roman", 25));
        text6.setTextFill(Color.WHITE);
        text6.setTranslateY(250);
        text6.setTranslateX(-50);

        ImageView earth = new ImageView(getClass().getResource("/Assets/Images/earth-removebg-preview.png").toExternalForm());
        earth.setFitHeight(70);
        earth.setFitWidth(70);
        earth.setTranslateY(310);
        earth.setTranslateX(-350);

        Label text7 = new Label("Interactive Challenges: Sharpen your skills with real-time\nproblem-solving.");
        text7.setFont(Font.font("Times New Roman", 25));
        text7.setTextFill(Color.WHITE);
        text7.setTranslateY(320);
        text7.setTranslateX(-30);

        Label text8 = new Label("Whether you're just starting or sharpening your skills, HackNCode\nis your path to code mastery—one epic level at a time.");
        text8.setFont(Font.font("Times New Roman", 25));
        text8.setTextFill(Color.WHITE);
        text8.setTranslateY(400);
        text8.setTranslateX(-30);

        ImageView OurteamBtn = new ImageView(getClass().getResource("/Assets/Images/OurTeamBtn-removebg-preview.png").toExternalForm());
        OurteamBtn.setFitHeight(100);
        OurteamBtn.setFitWidth(250);
        OurteamBtn.setTranslateY(500);

        DropShadow glow1 = new DropShadow();
        glow1.setColor(Color.ORANGE);
        glow1.setRadius(20);
        glow1.setOffsetX(0);
        glow1.setOffsetY(0);

        OurteamBtn.setOnMousePressed((MouseEvent e) -> {
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100), OurteamBtn);
            up.setByY(-3);
            up.play();
            OurteamBtn.setEffect(glow1);
        });

        OurteamBtn.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), OurteamBtn);
            down.setByY(3);
            down.play();
            OurteamBtn.setEffect(null);
        });

        OurteamBtn.setOnMouseEntered(e -> {
            OurteamBtn.setScaleX(1.05);
            OurteamBtn.setScaleY(1.05);
        });

        OurteamBtn.setOnMouseExited(e -> {
            OurteamBtn.setScaleX(1);
            OurteamBtn.setScaleY(1);
        });

        StackPane pane = new StackPane(background, aboutUs, heading, text1, text2, heading2, text3, text4,
                heading3, game, text5, light, text6, earth, text7, text8, OurteamBtn);
                pane.setMinSize(1000, 800);
                pane.setPrefSize(1000, 1200);

        ScrollPane scrollPane = new ScrollPane(pane);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Scene sc = new Scene(scrollPane, 1000, 800);
        Mystage.setScene(sc);
        Mystage.show();
    }
}*/
package demo.View;

import javafx.animation.TranslateTransition;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class aboutUsPage {

    public void startAboutUsPage(Stage Mystage) {
        ImageView background = new ImageView(getClass().getResource("/Assets/Images/backAboutUs.jpg").toExternalForm());
        background.setFitWidth(1000);
        
        ImageView aboutUs = new ImageView(getClass().getResource("/Assets/Images/aboutUsBtn-removebg-preview.png").toExternalForm());
        aboutUs.setFitWidth(400);
        aboutUs.setFitHeight(250);
        aboutUs.setTranslateY(-500);

        Label heading = new Label("Welcome to HackNcode");
        heading.setFont(Font.font("Times New Roman", 45));
        heading.setTextFill(Color.GOLD);
        heading.setTranslateY(-400);

        Label text1 = new Label("At HackNCode, we believe learning should be an adventure.\nWe're a small team of passionate developers, designers, and storytellers\n    who love blending coding education with immersive gameplay.");
        text1.setFont(Font.font("Times New Roman", 25));
        text1.setTextFill(Color.WHITE);
        text1.setTranslateY(-320);

        Label text2 = new Label("What started as a superX project among team quickly evolved\n into a full-fledged mission: to make coding fun, challenging, and\n unforgettable.");
        text2.setFont(Font.font("Times New Roman", 25));
        text2.setTextFill(Color.WHITE);
        text2.setTranslateY(-200);
        text2.setTranslateX(-40);

        Label heading2 = new Label("Our Mission");
        heading2.setFont(Font.font("Times New Roman", 35));
        heading2.setTextFill(Color.GOLD);
        heading2.setTranslateY(-120);

        Label text3 = new Label("To empower the next generation of coders by creating interactive,\n story-driven environments where players:");
        text3.setFont(Font.font("Times New Roman", 25));
        text3.setTextFill(Color.WHITE);
        text3.setTranslateY(-50);
        text3.setTranslateX(-40);

        Label text4 = new Label("• Learn real-world programming concepts\n• Face challenges that require logic and creativity\n• Grow at their own pace, while having fun");
        text4.setFont(Font.font("Times New Roman", 25));
        text4.setTextFill(Color.WHITE);
        text4.setTranslateY(40);
        text4.setTranslateX(-100);

        Label heading3 = new Label("Why Choose Us?");
        heading3.setFont(Font.font("Times New Roman", 35));
        heading3.setTextFill(Color.GOLD);
        heading3.setTranslateY(120);
        heading3.setTranslateX(-180);

        ImageView game = new ImageView(getClass().getResource("/Assets/Images/game-removebg-preview.png").toExternalForm());
        game.setFitHeight(60);
        game.setFitWidth(60);
        game.setTranslateY(170);
        game.setTranslateX(-350);

        Label text5 = new Label("Gamified Learning: Code your way through quests,\ndungeons, and fantasy worlds.");
        text5.setFont(Font.font("Times New Roman", 25));
        text5.setTextFill(Color.WHITE);
        text5.setTranslateY(180);
        text5.setTranslateX(-60);

        ImageView light = new ImageView(getClass().getResource("/Assets/Images/light-removebg-preview.png").toExternalForm());
        light.setFitHeight(60);
        light.setFitWidth(60);
        light.setTranslateY(235);
        light.setTranslateX(-350);

        Label text6 = new Label("Community Focus: Connect, compete, and collaborate\nwith fellow learners.");
        text6.setFont(Font.font("Times New Roman", 25));
        text6.setTextFill(Color.WHITE);
        text6.setTranslateY(250);
        text6.setTranslateX(-50);

        ImageView earth = new ImageView(getClass().getResource("/Assets/Images/earth-removebg-preview.png").toExternalForm());
        earth.setFitHeight(70);
        earth.setFitWidth(70);
        earth.setTranslateY(310);
        earth.setTranslateX(-350);

        Label text7 = new Label("Interactive Challenges: Sharpen your skills with real-time\nproblem-solving.");
        text7.setFont(Font.font("Times New Roman", 25));
        text7.setTextFill(Color.WHITE);
        text7.setTranslateY(320);
        text7.setTranslateX(-30);

        Label text8 = new Label("Whether you're just starting or sharpening your skills, HackNCode\nis your path to code mastery—one epic level at a time.");
        text8.setFont(Font.font("Times New Roman", 25));
        text8.setTextFill(Color.WHITE);
        text8.setTranslateY(400);
        text8.setTranslateX(-30);

        ImageView OurteamBtn = new ImageView(getClass().getResource("/Assets/Images/OurTeamBtn-removebg-preview.png").toExternalForm());
        OurteamBtn.setFitHeight(100);
        OurteamBtn.setFitWidth(250);
        OurteamBtn.setTranslateY(500);

        DropShadow glow1 = new DropShadow();
        glow1.setColor(Color.ORANGE);
        glow1.setRadius(20);
        glow1.setOffsetX(0);
        glow1.setOffsetY(0);

        OurteamBtn.setOnMousePressed((MouseEvent e) -> {
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100), OurteamBtn);
            up.setByY(-3);
            up.play();
            OurteamBtn.setEffect(glow1);
        });

        OurteamBtn.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), OurteamBtn);
            down.setByY(3);
            down.play();
            OurteamBtn.setEffect(null);
        });

        OurteamBtn.setOnMouseEntered(e -> {
            OurteamBtn.setScaleX(1.05);
            OurteamBtn.setScaleY(1.05);
        });

        OurteamBtn.setOnMouseExited(e -> {
            OurteamBtn.setScaleX(1);
            OurteamBtn.setScaleY(1);
        });
        OurteamBtn.setOnMouseClicked(e->{
           ourTeamPage ourTeamPage=new ourTeamPage();
           ourTeamPage.startOurTeamPage(Mystage);
        });

        StackPane pane = new StackPane(background, aboutUs, heading, text1, text2, heading2, text3, text4,
                heading3, game, text5, light, text6, earth, text7, text8, OurteamBtn);
             pane.setPrefSize(1000, 800);
        ScrollPane scrollPane = new ScrollPane(pane);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Scene sc = new Scene(scrollPane, 1000, 800);
        Mystage.setScene(sc);
        Mystage.show();
    }
}
