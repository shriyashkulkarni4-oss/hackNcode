/*package demo.View;

import javafx.animation.FadeTransition;
import javafx.util.Duration;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Loading_Page extends Application {

    Scene loadingPageScene;
    Scene loginScene;
    Stage primaryStage;
    Scene homePageScene;

    @Override
    public void start(Stage mystage) throws Exception {
        this.primaryStage = mystage;

        // Load image from resources (check the path!)
        Image image = new Image(getClass().getResourceAsStream("/Assets/Images/App_Logo.jpg"));
       // ImageView imageView = new ImageView(image);
        //imageView.setFitWidth(200);
        //imageView.setPreserveRatio(true);
        primaryStage.getIcons().add(image);
        Image bgImage =new Image(getClass().getResourceAsStream("/Assets/Images/Background Image.png") );
       //BackgroundImage bacImage = new BackgroundImage(
    //bgImage,
    //BackgroundRepeat.NO_REPEAT,
    //BackgroundRepeat.NO_REPEAT,
    //BackgroundPosition.CENTER,
    //new BackgroundSize(500, 500, true, true, true, false)
//);
    ImageView bImageView=new ImageView(bgImage);
    bImageView.setFitWidth(500);
    bImageView.setFitHeight(500);

        //Text tx = new Text("Let the code run rampant");
        //tx.setFont(Font.font("Arial", 24));
        Button nxtBtn = new Button("Go to Next Page");

        // On click, navigate to second page
           nxtBtn.setOnAction((ActionEvent e) -> {
            Home_Page homePage = new Home_Page(mystage);
            homePageScene = new Scene(homePage.getView(), 500, 500);
            primaryStage.setScene(homePageScene);
        });
       

         
         VBox vb = new VBox(50,nxtBtn,bImageView);
        vb.setAlignment(Pos.CENTER);
       // vb.setBackground(new Background(bacImage));
       
        loadingPageScene = new Scene(vb, 500, 500,Color.TEAL);
        primaryStage.setTitle("Loading Page");
        FadeTransition fade = new FadeTransition(Duration.seconds(2), bImageView);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);
        fade.setCycleCount(FadeTransition.INDEFINITE);
        fade.setAutoReverse(true);
        fade.play();
        primaryStage.setScene(loadingPageScene);
        primaryStage.show();

    }

    public Parent getView() {
       return loadingPageScene.getRoot(); 
    }

}    */
package demo.View;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Loading_Page extends Application {

    Scene loadingPageScene;
    Scene homePageScene;
    Stage primaryStage;

    @Override
    public void start(Stage mystage) throws Exception {
        this.primaryStage = mystage;

        // Load app icon
        Image icon = new Image(getClass().getResourceAsStream("/Assets/Images/App_Logo.jpg"));
        primaryStage.getIcons().add(icon);

        // Load background image
        Image bgImage = new Image(getClass().getResourceAsStream("/Assets/Images/Background Image.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitWidth(1000);
        bgImageView.setFitHeight(800);

        // Fade animation on background image(Uses the animation class)
        FadeTransition fade = new FadeTransition(Duration.seconds(2), bgImageView);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);
        //fade.setCycleCount(FadeTransition.INDEFINITE);
        fade.setCycleCount(2);
        fade.setAutoReverse(true);
        fade.play();
        Media bgMusic = new Media(getClass().getResource("/Assets/Sounds/Background_Sound.mp3").toExternalForm());
        MediaPlayer player = new MediaPlayer(bgMusic);
        player.setCycleCount(MediaPlayer.INDEFINITE); // loop
        player.setVolume(0.3);
        player.play();

        // Button
        Button nxtBtn = new Button("Go to Next Page");
        //nxtBtn.setStyle("-fx-text-fill: red;");
        nxtBtn.setFont(new Font(32));
        nxtBtn.setStyle("-fx-text-fill: red;-fx-background-color: transparent; -fx-border-color: transparent;");
        nxtBtn.setOnAction((ActionEvent e) -> {
            //Home_Page homePage = new Home_Page(mystage);
            //homePageScene = new Scene(homePage.getView(), 1000, 800);
            //primaryStage.setScene(homePageScene);
            Login_Page loginPage = new Login_Page(mystage);  // ⬅️ or use Home_Page if you prefer
            Scene loginScene = new Scene(loginPage.getView(), 1000, 800);
            primaryStage.setScene(loginScene);
        });
       
        // VBox for button
        VBox vbox = new VBox(50, nxtBtn);
        vbox.setAlignment(Pos.BOTTOM_RIGHT);

        // Colored background layer
        Region backgroundColor = new Region();
        backgroundColor.setPrefSize(1000, 800);
        backgroundColor.setStyle("-fx-background-color: teal;");

        // StackPane to layer all components
        StackPane root = new StackPane();
        root.getChildren().addAll(backgroundColor, bgImageView, vbox);

        loadingPageScene = new Scene(root, 1000, 800);
        primaryStage.setScene(loadingPageScene);
        primaryStage.setTitle("Loading Page");
        primaryStage.show();
    }

    public Parent getView() {
        return loadingPageScene.getRoot();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


