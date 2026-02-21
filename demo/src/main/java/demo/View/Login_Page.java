package demo.View;

/*import demo.Model.Login_Page_Control;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class Login_Page {
    private final VBox layout;
    private final StackPane root;
    private final Login_Page_Control controller = new Login_Page_Control();

    public Login_Page(Stage stage) {
        layout = new VBox(20);
        root = new StackPane(); // ✅ class field
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Login");
        title.setFont(new Font(32));
        title.setAlignment(Pos.TOP_CENTER);
        title.setStyle("-fx-text-fill: aqua;");
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxSize(300, 300);
        usernameField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366;"); 

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxSize(300, 300);
        passwordField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366;");
        Button loginBtn = new Button("Login");
         loginBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #00bfff, #1e90ff);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 20;"
        );
        Button goToSignupBtn = new Button("Go to Signup");
         goToSignupBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #00bfff, #1e90ff);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 20;"
        );
       
        Label message = new Label();

        loginBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();
            String email = usernameField.getText();
            String name = usernameField.getText();

            if (controller.signUp(name, user, email, pass)) {
                message.setFont(new Font(32));
                message.setStyle("-fx-text-fill: green;");
                message.setText("Login Success!");
                Loading_Page loading = new Loading_Page();
                stage.setScene(new Scene(loading.getView(), 1000, 800));
            } else {
                message.setFont(new Font(32));
                message.setStyle("-fx-text-fill: red;");
                message.setText("Invalid Credentials!");

            }
        });

        goToSignupBtn.setOnAction(e -> {
            Sign_Up signup = new Sign_Up(stage);
            stage.setScene(new Scene(signup.getView(), 1000, 800));
        }); 

        layout.getChildren().addAll(title, usernameField, passwordField, loginBtn, goToSignupBtn, message);

        // ✅ Background image loading
        Image bgImage = new Image(getClass().getResourceAsStream("/Assets/Images/Background_Image.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitWidth(1000);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);

        // ✅ Add to root
        root.getChildren().addAll(bgImageView, layout);
        root.setPrefSize(1000, 800);
    }

    public StackPane getView() {
        return root;
    }
} */

// 🎨 Consistent Styling Constants

import demo.Model.Login_Page_Control;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import demo.View.Sign_Up;

final class StyleConfig {
    public static final String FIELD_STYLE = "-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366; -fx-background-color: #fffaf2; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 5, 0.3, 2, 2);";
    public static final String BUTTON_STYLE = "-fx-background-color: linear-gradient(to right, #00bfff, #1e90ff); -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 10 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 6, 0.5, 3, 3);";
    public static final String TITLE_STYLE = "-fx-text-fill: aqua; -fx-effect: dropshadow(gaussian, #00000088, 3, 0.6, 1, 1);";
    public static final Font TITLE_FONT = new Font("Comic Sans MS", 32);
}

// ✅ LOGIN PAGE (updated with consistent style)
public class Login_Page {
    private final VBox layout;
    private final StackPane root;
    private final Login_Page_Control controller = new Login_Page_Control();

    public Login_Page(Stage stage) {
        layout = new VBox(20);
        root = new StackPane();
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Login");
        title.setFont(StyleConfig.TITLE_FONT);
        title.setStyle(StyleConfig.TITLE_STYLE);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(300);
        usernameField.setStyle(StyleConfig.FIELD_STYLE);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(300);
        passwordField.setStyle(StyleConfig.FIELD_STYLE);

        Button loginBtn = new Button("Login");
        loginBtn.setStyle(StyleConfig.BUTTON_STYLE);

        Button goToSignupBtn = new Button("Go to Signup");
        goToSignupBtn.setStyle(StyleConfig.BUTTON_STYLE);

        Label message = new Label();

        loginBtn.setOnAction(e -> {
            //String name = usernameField.getText();
           // String username=usernameField.getText();
            String pass = passwordField.getText();
            String email=usernameField.getText();
            if (controller.signIn(email, pass)) {
                message.setText("Admin Logged in");
                message.setStyle("-fx-text-fill: green;");
                message.setFont(StyleConfig.TITLE_FONT);
                if(email.equals("admin1@gmail.com")||email.equals("admin2@gmail.com")||email.equals("admin3@gmail.com")||email.equals("admin4@gmail.com")){
                //stage.setScene(new Scene(new Loading_Page().getView(), 1000, 800));
                    AdminDashboard dashboard = new AdminDashboard();
                    dashboard.start(stage);
                 }
                 else{
                    message.setText("Player logged in.");
                    //landing_ui landingPage = new landing_ui();
                    //landingPage.start(stage);
                    //Stage landingStage = new Stage();
                    landing_ui landingPage = new landing_ui();
                    landingPage.startLandingPage(stage);
                    
                 } 
            } else {
                message.setText("Invalid Credentials!");
                message.setStyle("-fx-text-fill: red;");
                message.setFont(StyleConfig.TITLE_FONT);
            }
        });
        Hyperlink signupLink = new Hyperlink("Don't have an account? Sign up");
        signupLink.setStyle("-fx-text-fill: #1eff83ff; -fx-underline: true; -fx-font-size: 14px;");

       signupLink.setOnAction(e -> {
       Sign_Up signup = new Sign_Up(stage);
       stage.setScene(new Scene(signup.getView(), 1000, 800));
       });
        goToSignupBtn.setOnAction(e -> stage.setScene(new Scene(new Sign_Up(stage).getView(), 1000, 800)));

        layout.getChildren().addAll(title, usernameField, passwordField, loginBtn, signupLink, message);

        Image bgImage = new Image(getClass().getResourceAsStream("/Assets/Images/Background_Image.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitWidth(1000);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);

        root.getChildren().addAll(bgImageView, layout);
    }

    public StackPane getView() { return root; }
}
