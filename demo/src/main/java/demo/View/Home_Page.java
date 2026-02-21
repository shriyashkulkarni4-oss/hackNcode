package demo.View;

import demo.Model.Login_Page_Control;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Home_Page {
    private final VBox layout;

    public Home_Page(Stage stage) {
        layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().add(new Label("🎉 Welcome to the Home Page!"));
        layout.getChildren().add(new Label("Choose a button please"));
         Button loginBtn = new Button("Login");
        Button signupBtn = new Button("Sign Up");

        loginBtn.setOnAction(e -> {
            Login_Page login = new Login_Page(stage);
            Scene loginScene = new Scene(login.getView(), 1000, 800);
            stage.setScene(loginScene);
        });

        signupBtn.setOnAction(e -> {
            Sign_Up signup = new Sign_Up(stage);
            Scene signupScene = new Scene(signup.getView(), 1000, 800);
            stage.setScene(signupScene);
        });

        layout.getChildren().addAll(loginBtn, signupBtn);
    }

    public VBox getView() {
        return layout;
    }
}
