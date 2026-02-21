/*package demo.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ourTeamPage {

    public void startOurTeamPage(Stage stage) {
        // Background
        ImageView background = new ImageView(getClass().getResource("/Assets/Images/backAboutUs.jpg").toExternalForm());
        background.setFitWidth(1000);
        background.setFitHeight(800);
        ImageView sir=new ImageView(getClass().getResource("/Assets/Images/Shashi_Sir.jpeg").toExternalForm());
        StackPane root = new StackPane(background);
        VBox contentBox = new VBox(30);
        contentBox.getChildren().add(sir);
        contentBox.setPadding(new Insets(50, 20, 50, 20));
        contentBox.setAlignment(Pos.TOP_CENTER);

        // Heading
        Text heading = new Text("Meet Our Team");
        heading.setFont(Font.font("Times New Roman", 45));
        heading.setFill(Color.GOLD);
        contentBox.getChildren().add(heading);

        // Team container
        FlowPane teamGrid = new FlowPane();
        teamGrid.setHgap(40);
        teamGrid.setVgap(40);
        teamGrid.setAlignment(Pos.TOP_CENTER);

        // === ADD TEAM MEMBERS BELOW ===
        teamGrid.getChildren().add(createMemberCard("Shashi Bagal", "Mentor and Hero", "/Assets/Images/Shashi_Sir.jpeg"));
        teamGrid.getChildren().add(createMemberCard("Aryan Parihar", "Lead Developer and Firebase Developer", "/Assets/Images/Original_Image.jpg"));
        teamGrid.getChildren().add(createMemberCard("Lokesh Patil", "UI/UX Developer", "/Assets/Images/Lokesh.jpg"));
        teamGrid.getChildren().add(createMemberCard("Shriyash Kulkarni", "Game Logic Developer", "/Assets/Images/Shriyash.jpg"));
         teamGrid.getChildren().add(createMemberCard("Gaurav Pande", "UI/UX Developer", "/Assets/Images/Gaurav.jpg"));

        //teamGrid.getChildren().add(createMemberCard("Sneha Mehta", "UI/UX Designer", "/Assets/Images/sneha.png"));
        //teamGrid.getChildren().add(createMemberCard("Rahul Sharma", "Game Logic", "/Assets/Images/rahul.png"));
        //teamGrid.getChildren().add(createMemberCard("Neha Verma", "Firebase & Backend", "/Assets/Images/neha.png"));
        //teamGrid.getChildren().add(createMemberCard("Ravi Singh", "Animator", "/Assets/Images/ravi.png"));
        // === ADD MORE MEMBERS AS NEEDED ===

        contentBox.getChildren().add(teamGrid);

        // ScrollPane to hold content
        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.getChildren().add(scrollPane);
        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }

    private VBox createMemberCard(String name, String role, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(200);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15; -fx-padding: 10;");

        ImageView imageView = new ImageView(getClass().getResource(imagePath).toExternalForm());
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setStyle("-fx-effect: dropshadow(gaussian, black, 5, 0.3, 0, 2);");

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Times New Roman", 20));
        nameText.setFill(Color.WHITE);

        Text roleText = new Text(role);
        roleText.setFont(Font.font("Times New Roman", 16));
        roleText.setFill(Color.LIGHTGRAY);

        card.getChildren().addAll(imageView, nameText, roleText);
        return card;
    }
}*/
/*package demo.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ourTeamPage {

    public void startOurTeamPage(Stage stage) {
        // === Background Setup ===
        ImageView background = new ImageView(getClass().getResource("/Assets/Images/backAboutUs.jpg").toExternalForm());
        background.setFitWidth(1000);
        background.setFitHeight(800);

        StackPane root = new StackPane(background);
        VBox contentBox = new VBox(30);
        contentBox.setPadding(new Insets(50, 20, 50, 20));
        contentBox.setAlignment(Pos.TOP_CENTER);

        // === Heading ===
        Text heading = new Text("Meet Our Team");
        heading.setFont(Font.font("Times New Roman", 45));
        heading.setFill(Color.GOLD);
        contentBox.getChildren().add(heading);

        // === Team Member Grid ===
        FlowPane teamGrid = new FlowPane();
        teamGrid.setHgap(40);
        teamGrid.setVgap(40);
        teamGrid.setAlignment(Pos.TOP_CENTER);

        // === Team Members ===
        teamGrid.getChildren().add(createMemberCard("Shashi Bagal", "Mentor and Hero", "/Assets/Images/Shashi_Sir.jpeg"));
        teamGrid.getChildren().add(createMemberCard("Aryan Parihar", "Lead Developer and Firebase Developer", "/Assets/Images/Original_Image.jpg"));
        teamGrid.getChildren().add(createMemberCard("Lokesh Patil", "UI/UX Developer", "/Assets/Images/Lokesh.jpg"));
        teamGrid.getChildren().add(createMemberCard("Shriyash Kulkarni", "Game Logic Developer", "/Assets/Images/Shriyash.jpg"));
        teamGrid.getChildren().add(createMemberCard("Gaurav Pande", "UI/UX Developer", "/Assets/Images/Gaurav.jpg"));

        // === Optional: Add more team members here ===
        // teamGrid.getChildren().add(createMemberCard(...));

        contentBox.getChildren().add(teamGrid);

        // === Scrollable View ===
        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.getChildren().add(scrollPane);

        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }

    private VBox createMemberCard(String name, String role, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(200);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15; -fx-padding: 10;");

        ImageView imageView = new ImageView(getClass().getResource(imagePath).toExternalForm());
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setStyle("-fx-effect: dropshadow(gaussian, black, 5, 0.3, 0, 2);");

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Times New Roman", 20));
        nameText.setFill(Color.WHITE);

        //Text roleText = new Text(role);
        //roleText.setFont(Font.font("Times New Roman", 16));
        //roleText.setFill(Color.LIGHTGRAY);

        card.getChildren().addAll(imageView, nameText);
        return card;
    }
}*/
package demo.View;

//import javax.swing.Spring;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ourTeamPage {

    public void startOurTeamPage(Stage stage) {
        // === Background Setup ===
        ImageView background = new ImageView(getClass().getResource("/Assets/Images/backAboutUs.jpg").toExternalForm());
        background.setFitWidth(1000);
        background.setFitHeight(800);

        StackPane root = new StackPane(background);
        VBox contentBox = new VBox(30);
        contentBox.setPadding(new Insets(50, 20, 50, 20));
        contentBox.setAlignment(Pos.TOP_CENTER);
          Button backButton = new Button("Back");
        backButton.setFont(Font.font("Arial", 16));
        backButton.setStyle("-fx-background-color: #FF6347; -fx-text-fill: white;");
        backButton.setOnAction(e -> {
            // Replace this with actual navigation logic
            landing_ui landing_ui=new landing_ui();
            landing_ui.startLandingPage(stage);
        });
        HBox topBar = new HBox(backButton);
        topBar.setAlignment(Pos.TOP_LEFT);
        topBar.setPadding(new Insets(0, 0, 10, 20));

        // === Heading ===
        Text heading = new Text("Meet Our Team");
        heading.setFont(Font.font("Times New Roman", 45));
        heading.setFill(Color.GOLD);
        contentBox.getChildren().add(heading);

        // === Shashi Sir's Card (with title) ===
        VBox shashiCard = createMemberCardWithRole("Shashi Bagal","Mentor and Hero","Shashikant Bagal (Shashi Sir) is a highly accomplished technologist, educator, and entrepreneur\n. His most notable achievement is the establishment of Core2web in January 2017, where he teaches students in core programming languages like C, C++, Java, and Python, along with Operating System fundamentals.\n Beyond foundational concepts, he also specializes in modern framework-based development, including Flutter for cross-platform apps, React for front-end development, and Spring Boot for enterprise Java applications.\nHe further expanded his entrepreneurial journey by co-founding Incubators System Pvt. Ltd. and mentoring for multiple startups.Combining strong theoretical knowledge with real-world industry experience, Shashi Sir bridges the gap between education and practical application, inspiring countless students and professionals in the ever-evolving field of technology.\n", "/Assets/Images/Shashi_Sir.jpeg");
        contentBox.getChildren().add(shashiCard);

        // === Team Member Grid (others without role) ===
        FlowPane teamGrid = new FlowPane();
        teamGrid.setHgap(40);
        teamGrid.setVgap(40);
        teamGrid.setAlignment(Pos.TOP_CENTER);

        teamGrid.getChildren().add(createMemberCard("Aryan Parihar", "/Assets/Images/Original_Image.jpg"));
        teamGrid.getChildren().add(createMemberCard("Lokesh Patil", "/Assets/Images/Lokesh.jpg"));
        teamGrid.getChildren().add(createMemberCard("Shriyash Kulkarni", "/Assets/Images/Shriyash.jpg"));
        teamGrid.getChildren().add(createMemberCard("Gaurav Pande", "/Assets/Images/Gaurav.jpg"));

        contentBox.getChildren().addAll(teamGrid,topBar);

        // === Scrollable View ===
        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.getChildren().add(scrollPane);

        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.show();
    }

    // === Shashi Sir's Card (with role) ===
    private VBox createMemberCardWithRole(String name, String role,String description,String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(200);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15; -fx-padding: 10;");

        ImageView imageView = new ImageView(getClass().getResource(imagePath).toExternalForm());
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setStyle("-fx-effect: dropshadow(gaussian, black, 5, 0.3, 0, 2);");

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Times New Roman", 20));
        nameText.setFill(Color.WHITE);
        Text descText = new Text(description);
        descText.setFont(Font.font("Times New Roman", 20));
        descText.setFill(Color.WHITE);
        descText.setWrappingWidth(650);  // wrap inside card
        descText.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        Text roleText = new Text(role);
        roleText.setFont(Font.font("Times New Roman", 16));
        roleText.setFill(Color.LIGHTGRAY);

        card.getChildren().addAll(imageView, nameText,roleText, descText);
        return card;
    }

    // === Other Members (name only) ===
    private VBox createMemberCard(String name, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(200);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15; -fx-padding: 10;");

        ImageView imageView = new ImageView(getClass().getResource(imagePath).toExternalForm());
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setStyle("-fx-effect: dropshadow(gaussian, black, 5, 0.3, 0, 2);");

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Times New Roman", 20));
        nameText.setFill(Color.WHITE);

        card.getChildren().addAll(imageView, nameText);
        return card;
    }
}

