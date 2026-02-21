package demo.View;

import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SettingsPage {

    public void startSettings(Stage stage) {
        // Background
        ImageView bgImageView = loadImage("/Assets/Images/Background_Image.png", 1000, 800);
        bgImageView.setPreserveRatio(false);

        // Settings Box
        ImageView settingsBox = loadImage("/Assets/Images/setting_box.png", 800, 800);

        // Text Labels
        Text languageText = createLabel("LANGUAGE", -150, -105);
        Text notificationsText = createLabel("NOTIFICATIONS", -150, -5);
        Text countryText = createLabel("COUNTRY", -150, 95);

        // Buttons
        ImageView closeButton = createButton("/Assets/Images/close_image.png", 300, 300, 0, 220);
        closeButton.setOnMouseClicked(e -> {
            System.out.println("Settings closed");
            //stage.close(); // or go back to previous scene
             landing_ui lp = new landing_ui();
            lp.startLandingPage(new Stage());
            stage.close();
        });

        ImageView englishButton = createButton("/Assets/Images/english_image.png", 250, 250, 180, -105);
        englishButton.setOnMouseClicked(e -> System.out.println("English selected"));

        ImageView notificationButton = createButton("/Assets/Images/on_off.png", 230, 230, 180, 0);
        notificationButton.setOnMouseClicked(e -> System.out.println("Notifications toggled"));

        ImageView countryButton = createButton("/Assets/Images/india_image.png", 250, 250, 180, 100);
        countryButton.setOnMouseClicked(e -> System.out.println("Country: India"));

        // Layout
        StackPane root = new StackPane(
            bgImageView, settingsBox,
            languageText, notificationsText, countryText,
            closeButton, englishButton, notificationButton, countryButton
        );

        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }

    private Text createLabel(String content, double x, double y) {
        Text label = new Text(content);
        label.setFont(Font.font("Times New Roman", FontWeight.BOLD, 35));
        label.setFill(Color.GOLD);
        label.setTranslateX(x);
        label.setTranslateY(y);
        return label;
    }

    private ImageView loadImage(String path, double width, double height) {
        Image img = new Image(getClass().getResource(path).toExternalForm());
        ImageView imgView = new ImageView(img);
        imgView.setFitWidth(width);
        imgView.setFitHeight(height);
        return imgView;
    }

    private ImageView createButton(String path, double width, double height, double x, double y) {
        ImageView btn = loadImage(path, width, height);
        btn.setTranslateX(x);
        btn.setTranslateY(y);

        DropShadow glow = new DropShadow(20, Color.GOLD);

        btn.setOnMouseEntered(e -> {
            btn.setScaleX(1.08);
            btn.setScaleY(1.08);
        });

        btn.setOnMouseExited(e -> {
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
        });

        btn.setOnMousePressed(e -> {
            btn.setEffect(glow);
            btn.setScaleX(1.1);
            btn.setScaleY(1.1);
        });

        btn.setOnMouseReleased(e -> {
            btn.setEffect(null);
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
        });

        return btn;
    }
}
