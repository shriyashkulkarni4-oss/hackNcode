// package demo.View;

// import demo.Controller.AdminDashboardController;
// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.layout.*;
// import javafx.stage.Stage;

// public class AdminDashboard extends Application {

//     private BorderPane mainLayout;
//     private AdminDashboardController controller;

//     @Override
//     public void start(Stage primaryStage) {
//         controller = new AdminDashboardController();
//         mainLayout = new BorderPane();

//         HBox topMenu = createTopMenu();
//         mainLayout.setTop(topMenu);
//         mainLayout.setCenter(controller.createWelcomePane()); // default pane

//         Scene scene = new Scene(mainLayout, 900, 600);
//         primaryStage.setTitle("Admin Dashboard");
//         primaryStage.setScene(scene);
//         primaryStage.show();
//     }

//     private HBox createTopMenu() {
//         HBox menu = new HBox(10);
//         menu.setPadding(new Insets(10));
//         menu.setStyle("-fx-background-color: #f0f0f0");

//         Button uploadBtn = new Button("Add Question");
//         Button userBtn = new Button("User Management");
//         Button deleteBtn = new Button("Delete User");
//         Button notifyBtn = new Button("Notifications");

//         uploadBtn.setOnAction(e -> mainLayout.setCenter(controller.createUploadQuestionPane()));
//         userBtn.setOnAction(e -> mainLayout.setCenter(controller.createUserManagementPane()));
//         deleteBtn.setOnAction(e -> mainLayout.setCenter(controller.createDeleteUserPane()));
//         notifyBtn.setOnAction(e -> mainLayout.setCenter(controller.createNotificationPane()));

//         menu.getChildren().addAll(uploadBtn, userBtn, deleteBtn, notifyBtn);
//         return menu;
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }
// }
// package demo.View;

// import com.google.cloud.firestore.*;
// import demo.Model.Admin_Control;
// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// import java.util.*;
// import java.util.concurrent.ExecutionException;

// public class AdminDashboard {

//     private final ListView<String> userListView = new ListView<>();
//     private final Map<String, String> usernameToUidMap = new HashMap<>();
//     private final VBox userDetailsPane = new VBox(10);

//     private Firestore db;

//     public void show(Stage stage) {
//         try {
//             db = Admin_Control.getDb();
//         } catch (Exception e) {
//             e.printStackTrace();
//             return;
//         }

//         Label title = new Label("Admin Control Panel");
//         title.setFont(new Font("Arial", 28));
//         title.setTextFill(Color.DARKBLUE);

//         TextField searchField = new TextField();
//         searchField.setPromptText("Search username...");
//         searchField.setPrefWidth(300);

//         Button refreshBtn = new Button("Refresh List");
//         refreshBtn.setOnAction(e -> loadUsers());

//         HBox topBar = new HBox(title);
//         topBar.setAlignment(Pos.CENTER);
//         topBar.setPadding(new Insets(20, 0, 10, 0));

//         HBox searchBar = new HBox(10, searchField, refreshBtn);
//         searchBar.setAlignment(Pos.CENTER);
//         searchBar.setPadding(new Insets(10, 0, 10, 0));

//         userListView.setPrefWidth(200);
//         userListView.setPrefHeight(400);

//         userListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
//             if (newVal != null) loadUserDetails(usernameToUidMap.get(newVal));
//         });

//         searchField.textProperty().addListener((obs, oldVal, newVal) -> filterUserList(newVal));

//         userDetailsPane.setPadding(new Insets(10));
//         userDetailsPane.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ddd;");
//         userDetailsPane.setPrefWidth(400);

//         HBox content = new HBox(20, userListView, userDetailsPane);
//         content.setPadding(new Insets(10));

//         VBox root = new VBox(topBar, searchBar, content);
//         root.setPadding(new Insets(20));
//         root.setStyle("-fx-background-color: #ffffff;");

//         Scene scene = new Scene(root, 800, 600);
//         stage.setTitle("Admin Dashboard");
//         stage.setScene(scene);
//         stage.show();

//         loadUsers();
//     }

//     private void loadUsers() {
//         Platform.runLater(() -> {
//             userListView.getItems().clear();
//             usernameToUidMap.clear();
//             try {
//                 List<QueryDocumentSnapshot> docs = db.collection("users").get().get().getDocuments();
//                 for (DocumentSnapshot doc : docs) {
//                     String uid = doc.getId();
//                     String username = doc.getString("username");
//                     if (username != null && !username.isBlank()) {
//                         usernameToUidMap.put(username, uid);
//                         userListView.getItems().add(username);
//                     }
//                 }
//             } catch (InterruptedException | ExecutionException ex) {
//                 ex.printStackTrace();
//             }
//         });
//     }

//     private void loadUserDetails(String uid) {
//         Platform.runLater(() -> {
//             userDetailsPane.getChildren().clear();
//             try {
//                 DocumentSnapshot doc = db.collection("users").document(uid).get().get();
//                 if (doc.exists()) {
//                     Label heading = new Label("User Details");
//                     heading.setFont(new Font("Arial", 20));
//                     heading.setTextFill(Color.DARKGREEN);

//                     GridPane grid = new GridPane();
//                     grid.setVgap(10);
//                     grid.setHgap(10);
//                     grid.setPadding(new Insets(10));

//                     int row = 0;
//                     for (Map.Entry<String, Object> entry : doc.getData().entrySet()) {
//                         Label key = new Label(capitalize(entry.getKey()) + ":");
//                         key.setFont(Font.font("Arial", 14));
//                         key.setTextFill(Color.BLACK);

//                         Label val = new Label(entry.getValue().toString());
//                         val.setFont(Font.font("Arial", 14));
//                         val.setTextFill(Color.DARKSLATEGRAY);

//                         grid.add(key, 0, row);
//                         grid.add(val, 1, row++);
//                     }

//                     userDetailsPane.getChildren().addAll(heading, grid);
//                 }
//             } catch (InterruptedException | ExecutionException ex) {
//                 ex.printStackTrace();
//             }
//         });
//     }

//     private void filterUserList(String keyword) {
//         userListView.getItems().clear();
//         for (String username : usernameToUidMap.keySet()) {
//             if (username.toLowerCase().contains(keyword.toLowerCase())) {
//                 userListView.getItems().add(username);
//             }
//         }
//     }

//     private String capitalize(String str) {
//         if (str == null || str.isBlank()) return "";
//         return str.substring(0, 1).toUpperCase() + str.substring(1);
//     }
// }
package demo.View;

import demo.Controller.AdminDashboardController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdminDashboard extends Application {

    private BorderPane mainLayout;
    private AdminDashboardController controller;

    @Override
    public void start(Stage primaryStage) {
        controller = new AdminDashboardController();
        mainLayout = new BorderPane();

        HBox topMenu = createTopMenu();
        mainLayout.setTop(topMenu);
        mainLayout.setCenter(controller.createWelcomePane());

        Scene scene = new Scene(mainLayout, 1000, 700);
        // scene.getStylesheets().add(getClass().getResource("/styles/admin.css").toExternalForm()); // for styling

        primaryStage.setTitle("Admin Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox createTopMenu() {
        HBox menu = new HBox(20);
        menu.setPadding(new Insets(15));
        menu.setAlignment(Pos.CENTER);
        menu.setStyle("-fx-background-color: #24292e;");
        Button backbtn = styledButton("Back");
        Button uploadBtn = styledButton("➕ Add Question");
        Button userBtn = styledButton("👤 User Management");
        Button deleteBtn = styledButton("❌ Delete User");
        Button notifyBtn = styledButton("🔔 Notifications");
        Button roomBtn = styledButton("Rooms Details");
        backbtn.setOnAction(e -> returnToLogin());
        uploadBtn.setOnAction(e -> mainLayout.setCenter(controller.createUploadQuestionPane()));
        userBtn.setOnAction(e -> mainLayout.setCenter(controller.createUserManagementPane()));
        deleteBtn.setOnAction(e -> mainLayout.setCenter(controller.createDeleteUserPane()));
        notifyBtn.setOnAction(e -> mainLayout.setCenter(controller.createNotificationPane()));
        
        roomBtn.setOnAction(e -> mainLayout.setCenter(controller.createRoomManagementPane()));
        
        menu.getChildren().addAll(backbtn,uploadBtn, userBtn, roomBtn,deleteBtn, notifyBtn);
        return menu;
    }

    private Button styledButton(String text) {
        Button button = new Button(text);
        button.setStyle("""
            -fx-background-color: #0366d6;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 10 20 10 20;
            -fx-background-radius: 8px;
            -fx-cursor: hand;
        """);
        button.setOnMouseEntered(e -> button.setStyle(button.getStyle() + "-fx-background-color: #0559c9;"));
        button.setOnMouseExited(e -> button.setStyle(button.getStyle() + "-fx-background-color: #0366d6;"));
        return button;
    }
    private void returnToLogin() {
            try {
                Stage stage = (Stage) mainLayout.getScene().getWindow();
                Login_Page login = new Login_Page(stage);
                Scene loginScene = new Scene(login.getView(), 1000, 800);
                stage.setScene(loginScene);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    public static void main(String[] args) {
        launch(args);
    }
}
