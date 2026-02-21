package demo.View;

import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.Firestore;

import demo.Controller.Fire_Update_User;
import demo.Model.Login_Page_Control;
import javafx.animation.TranslateTransition;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class VictoryPage {
    
    public void startVictoryPage(Stage stage) {
        // Load background
        ImageView background = new ImageView(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm());
        
        // Character image
        ImageView charImage = new ImageView(getClass().getResource("/Assets/Images/character2-removebg-preview.png").toExternalForm());
        charImage.setFitHeight(480);
        charImage.setFitWidth(480);
        charImage.setTranslateY(100);

        // Next Level Button
        ImageView nextBtn = new ImageView(getClass().getResource("/Assets/Images/nextLevBtn-removebg-preview.png").toExternalForm());
        nextBtn.setFitHeight(180);
        nextBtn.setFitWidth(450);
        nextBtn.setTranslateY(340);

        DropShadow glow = new DropShadow();
        glow.setColor(Color.ORANGE);
        glow.setRadius(20);

        applyButtonEffects(nextBtn, glow);
        applyButtonEffects(profileImage(), glow); 

        nextBtn.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), nextBtn);
            down.setByY(3);
            down.play();
            nextBtn.setEffect(null);

            
            System.out.println("Next Level triggered!");
          
        });

        // Victory label image
        ImageView victoryBanner = new ImageView(getClass().getResource("/Assets/Images/victory.png").toExternalForm());
        victoryBanner.setTranslateY(-180);
        victoryBanner.setFitWidth(650);
        victoryBanner.setFitHeight(300);

        // HackNcode label
        Label titleLabel = new Label("HackNcode");
        titleLabel.setFont(Font.font("Times New Roman", 70));
        titleLabel.setTextFill(Color.GOLD);
        titleLabel.setTranslateY(-350);

        // Profile icon
        ImageView profile = profileImage();
        applyButtonEffects(profile, glow);

        profile.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), profile);
            down.setByY(3);
            down.play();
            profile.setEffect(null);

            System.out.println("Go to Profile");
         new profilePage().startProfilePage(stage);
        });

        // Stars display
        
        Fire_Update_User user = new Fire_Update_User();
        int earnedStars = 0;
        try {
            earnedStars = user.getStars(1);
        } catch (Exception e1) {
            
        } // This can be dynamic
        ImageView[] stars = displayStars(earnedStars);

        // Layout
        StackPane pane = new StackPane(background, charImage, nextBtn, victoryBanner, titleLabel, profile,
                stars[0], stars[1], stars[2]);

        Scene scene = new Scene(pane, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }

    private ImageView profileImage() {
        ImageView profile = new ImageView(getClass().getResource("/Assets/Images/profile_image-removebg-preview.png").toExternalForm());
        profile.setFitHeight(150);
        profile.setFitWidth(150);
        profile.setTranslateX(420);
        profile.setTranslateY(-310);
        return profile;
    }

    private void applyButtonEffects(ImageView img, DropShadow glow) {
        img.setOnMousePressed(e -> {
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100), img);
            up.setByY(-3);
            up.play();
            img.setEffect(glow);
        });

        img.setOnMouseExited(e -> {
            img.setScaleX(1);
            img.setScaleY(1);
        });

        img.setOnMouseEntered(e -> {
            img.setScaleX(1.05);
            img.setScaleY(1.05);
        });
    }
    
    private ImageView[] displayStars(int starCount) {
        ImageView[] starViews = new ImageView[3];
        int[] positions = {-120, 0, 120};

        for (int i = 0; i < 3; i++) {
            String starPath = (i < starCount)
                    ? "/Assets/Images/str1-removebg-preview.png"
                    : "/Assets/Images/strBlank-removebg-preview.png";

            starViews[i] = new ImageView(getClass().getResource(starPath).toExternalForm());
            starViews[i].setFitWidth(150);
            starViews[i].setFitHeight(150);
            starViews[i].setTranslateY(-270);
            starViews[i].setTranslateX(positions[i]);
        }

        return starViews;
    }
}
