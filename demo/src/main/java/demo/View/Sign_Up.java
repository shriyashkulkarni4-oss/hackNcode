
package demo.View;


import demo.Model.Login_Page_Control;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/*public class Sign_Up {
    private final VBox layout;
    private final StackPane root=new StackPane();
    private final Login_Page_Control controller = new Login_Page_Control();
    public Sign_Up(Stage stage) {
        layout = new VBox(20);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Signup");
        title.setFont(new Font(32));
        title.setStyle("-fx-text-fill:aqua");
        TextField usernameField = new TextField();
        usernameField.setPromptText("New Username");
        usernameField.setMaxSize(300, 300);
        usernameField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366;");
        //usernameField.setStyle("-fx-text-fill: #4169E1;");
        TextField nameField = new TextField();
        nameField.setPromptText("New Name");
        nameField.setMaxSize(300, 300);
        nameField.setStyle("-fx-text-fill: #4169E1;");
        nameField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366;");
        TextField emailField = new TextField();
        emailField.setPromptText("New Email");
        emailField.setStyle("-fx-text-fill: #4169E1;");
        emailField.setMaxSize(300, 300);
        emailField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366;");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("New Password");
        passwordField.setStyle("-fx-text-fill: #4169E1;");
        passwordField.setMaxSize(300, 300);
        passwordField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #ccc; -fx-text-fill: #003366;");

        Button signupBtn = new Button("Register");
         signupBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #00bfff, #1e90ff);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 20;"
        );
        Button backToLogin = new Button("Back to Login");
         backToLogin.setStyle(
            "-fx-background-color: linear-gradient(to right, #00bfff, #1e90ff);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 20;"
        );
        Label message = new Label();

        signupBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String name=usernameField.getText();
            String email=usernameField.getText();
            String pass = passwordField.getText();
            if (controller.signUp(name,user,email,pass)) {
                message.setText("Signup Successful!");
            } else {
                message.setText("Username already exists!");
            }
        });

        backToLogin.setOnAction(e -> {
            Login_Page login = new Login_Page(stage);
            stage.setScene(new Scene(login.getView(), 1000, 800));
        });

        layout.getChildren().addAll(title, nameField,usernameField, emailField,passwordField, signupBtn, backToLogin, message);
          Image bgImage = new Image(getClass().getResourceAsStream("/Assets/Images/Background_Image.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitWidth(1000);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);
        root.getChildren().addAll(bgImageView, layout);
        root.setPrefSize(1000, 800);
    }

    public StackPane getView() {
        return root;
    } 
}*/
public class Sign_Up{
    private final VBox layout;
    private final StackPane root = new StackPane();
    private final Login_Page_Control controller = new Login_Page_Control();

    public Sign_Up(Stage stage) {
        layout = new VBox(20);
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Signup");
        title.setFont(StyleConfig.TITLE_FONT);
        title.setStyle(StyleConfig.TITLE_STYLE);

        TextField nameField = new TextField();
        nameField.setPromptText("New Name");
        nameField.setMaxWidth(300);
        nameField.setStyle(StyleConfig.FIELD_STYLE);

        TextField usernameField = new TextField();
        usernameField.setPromptText("New Username");
        usernameField.setMaxWidth(300);
        usernameField.setStyle(StyleConfig.FIELD_STYLE);

        TextField emailField = new TextField();
        emailField.setPromptText("New Email");
        emailField.setMaxWidth(300);
        emailField.setStyle(StyleConfig.FIELD_STYLE);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("New Password");
        passwordField.setMaxWidth(300);
        passwordField.setStyle(StyleConfig.FIELD_STYLE);

        Button signupBtn = new Button("Register");
        signupBtn.setStyle(StyleConfig.BUTTON_STYLE);

        Button backToLogin = new Button("Back to Login");
        backToLogin.setStyle(StyleConfig.BUTTON_STYLE);

        Label message = new Label();

        signupBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String name = nameField.getText();
            String email = emailField.getText();
            String pass = passwordField.getText();
            if (controller.signUp(name, user, email, pass)) {
                message.setText("Signup Successful!");
                message.setStyle("-fx-text-fill: green;");
            } else {
                message.setText("Username already exists!");
                message.setStyle("-fx-text-fill: red;");
            }
        });

        backToLogin.setOnAction(e -> stage.setScene(new Scene(new Login_Page(stage).getView(), 1000, 800)));

        layout.getChildren().addAll(title, nameField, usernameField, emailField, passwordField, signupBtn, backToLogin, message);

        Image bgImage = new Image(getClass().getResourceAsStream("/Assets/Images/Background_Image.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitWidth(1000);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);

        root.getChildren().addAll(bgImageView, layout);
    }

    public StackPane getView() { return root; }
}


