// package demo.Controller;

// import demo.Model.Admin_Control;

// import com.google.api.core.ApiFuture;
// import com.google.cloud.firestore.*;

// import javafx.geometry.Insets;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import java.util.*;
// import java.util.concurrent.ExecutionException;

// public class AdminDashboardController {

//     // Default Pane
//     public Pane createWelcomePane() {
//         Label welcome = new Label("Welcome to Admin Dashboard");
//         VBox box = new VBox(welcome);
//         box.setPadding(new Insets(20));
//         return box;
//     }

//     // 1. Upload Question Pane
//     public Pane createUploadQuestionPane() {
//         VBox layout = new VBox(10);
//         layout.setPadding(new Insets(20));

//         TextField languageField = new TextField();
//         languageField.setPromptText("Language");

//         TextField levelField = new TextField();
//         levelField.setPromptText("Level (e.g., level1)");

//         TextArea questionArea = new TextArea();
//         questionArea.setPromptText("Enter the question");

//         TextField option1 = new TextField("Option 1");
//         TextField option2 = new TextField("Option 2");
//         TextField option3 = new TextField("Option 3");
//         TextField option4 = new TextField("Option 4");

//         TextField answerField = new TextField();
//         answerField.setPromptText("Correct Answer");

//         Button submitBtn = new Button("Submit Question");
//         Label status = new Label();

//         submitBtn.setOnAction(e -> {
//             try {
//                 String lang = languageField.getText().trim();
//                 String lvl = levelField.getText().trim();
//                 String question = questionArea.getText();
//                 List<String> options = Arrays.asList(option1.getText(), option2.getText(), option3.getText(), option4.getText());
//                 String answer = answerField.getText();

//                 Admin_Control.addQuestion(lang, lvl, question, options, answer);
//                 status.setText("✅ Question uploaded!");
//             } catch (Exception ex) {
//                 status.setText("❌ Error uploading question.");
//                 ex.printStackTrace();
//             }
//         });

//         layout.getChildren().addAll(languageField, levelField, questionArea,
//                 option1, option2, option3, option4,
//                 answerField, submitBtn, status);

//         return layout;
//     }

//     // 2. User Management
//     public Pane createUserManagementPane() {
//         VBox layout = new VBox(10);
//         layout.setPadding(new Insets(20));

//         TextField searchField = new TextField();
//         searchField.setPromptText("Search user ID or email");

//         ListView<String> userList = new ListView<>();
//         Label userDetails = new Label("User Details appear here...");

//         searchField.textProperty().addListener((obs, oldVal, newVal) -> {
//             try {
//                 userList.getItems().clear();
//                 Firestore db = Admin_Control.getDb();
//                 ApiFuture<QuerySnapshot> future = db.collection("users").get();
//                 List<QueryDocumentSnapshot> users = future.get().getDocuments();

//                 for (QueryDocumentSnapshot doc : users) {
//                     String id = doc.getId();
//                     String email = doc.getString("email");
//                     if (id.contains(newVal) || (email != null && email.contains(newVal))) {
//                         userList.getItems().add(id);
//                     }
//                 }
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });

//         userList.setOnMouseClicked(e -> {
//             String selected = userList.getSelectionModel().getSelectedItem();
//             if (selected != null) {
//                 try {
//                     DocumentSnapshot doc = Admin_Control.getDb().collection("users").document(selected).get().get();
//                     userDetails.setText(doc.getData().toString());
//                 } catch (Exception ex) {
//                     userDetails.setText("Error loading user");
//                 }
//             }
//         });

//         layout.getChildren().addAll(searchField, userList, userDetails);
//         return layout;
//     }

//     // 3. Delete User Pane
//     public Pane createDeleteUserPane() {
//         VBox layout = new VBox(10);
//         layout.setPadding(new Insets(20));

//         TextField uidField = new TextField();
//         uidField.setPromptText("Enter User ID to delete");

//         Button deleteBtn = new Button("Delete User");
//         Label status = new Label();

//         deleteBtn.setOnAction(e -> {
//             try {
//                 Admin_Control.getDb().collection("users").document(uidField.getText()).delete();
//                 status.setText("✅ User deleted.");
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//                 status.setText("❌ Failed to delete.");
//             }
//         });

//         layout.getChildren().addAll(uidField, deleteBtn, status);
//         return layout;
//     }

//     // 4. Notification Pane
//     public Pane createNotificationPane() {
//         VBox layout = new VBox(10);
//         layout.setPadding(new Insets(20));

//         TextField targetUserField = new TextField();
//         targetUserField.setPromptText("User ID (leave blank for all)");

//         TextArea notificationArea = new TextArea();
//         notificationArea.setPromptText("Enter your message");

//         Button sendBtn = new Button("Send Notification");
//         Label status = new Label();

//         sendBtn.setOnAction(e -> {
//             String message = notificationArea.getText();
//             String uid = targetUserField.getText();

//             try {
//                 if (uid == null || uid.isEmpty()) {
//                     // Send to all
//                     ApiFuture<QuerySnapshot> future = Admin_Control.getDb().collection("users").get();
//                     for (QueryDocumentSnapshot doc : future.get().getDocuments()) {
//                         Admin_Control.getDb().collection("users").document(doc.getId())
//                                 .collection("notifications")
//                                 .add(Map.of("message", message, "timestamp", System.currentTimeMillis()));
//                     }
//                 } else {
//                     Admin_Control.getDb().collection("users").document(uid)
//                             .collection("notifications")
//                             .add(Map.of("message", message, "timestamp", System.currentTimeMillis()));
//                 }

//                 status.setText("✅ Notification sent.");
//             } catch (Exception ex) {
//                 status.setText("❌ Failed to send.");
//                 ex.printStackTrace();
//             }
//         });

//         layout.getChildren().addAll(targetUserField, notificationArea, sendBtn, status);
//         return layout;
//     }
// }
package demo.Controller;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import demo.Model.Login_Page_Control;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.*;
import java.util.concurrent.ExecutionException;

public class AdminDashboardController {
    private Firestore db = Login_Page_Control.db;

    public Pane createWelcomePane() {
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(30));
        vbox.getChildren().add(new Label("Welcome to the Admin Dashboard!"));
        return vbox;
    }

    public Pane createUploadQuestionPane() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.TOP_CENTER);

        TextField langField = new TextField();
        langField.setPromptText("Enter Language");

        TextField levelField = new TextField();
        levelField.setPromptText("Enter Level");

        TextArea questionArea = new TextArea();
        questionArea.setPromptText("Enter Question");

        TextField optA = new TextField("Option A");
        TextField optB = new TextField("Option B");
        TextField optC = new TextField("Option C");
        TextField optD = new TextField("Option D");

        TextField correct = new TextField();
        correct.setPromptText("Enter Correct Option (A/B/C/D)");

        Button upload = new Button("Upload Question");
        Label status = new Label();

        upload.setOnAction(e -> {
            String lang = langField.getText().trim();
            String level = levelField.getText().trim();
            if (lang.isEmpty() || level.isEmpty()) {
                status.setText("Language and level are required!");
                return;
            }

            Map<String, Object> data = new HashMap<>();
            data.put("question", questionArea.getText());
            data.put("A", optA.getText());
            data.put("B", optB.getText());
            data.put("C", optC.getText());
            data.put("D", optD.getText());
            data.put("answer", correct.getText().toUpperCase());

            db.collection("questions")
              .document(lang)
              .collection(level)
              .add(data)
              .addListener(() -> Platform.runLater(() -> status.setText("Question uploaded!")), Runnable::run);
        });

        layout.getChildren().addAll(langField, levelField, questionArea, optA, optB, optC, optD, correct, upload, status);
        return layout;
    }

    public Pane createUserManagementPane() {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));

        ListView<String> userList = new ListView<>();
        VBox userDetailsBox = new VBox(10);
        userDetailsBox.setPadding(new Insets(10));

        ScrollPane userDetailScroll = new ScrollPane(userDetailsBox);
        userDetailScroll.setFitToWidth(true);
        userDetailScroll.setPrefHeight(400);
        userDetailScroll.setStyle("-fx-background-color: #ffffff; -fx-padding: 10;");

        layout.setLeft(userList);
        layout.setCenter(userDetailScroll);

        userList.setPrefWidth(250);
        userList.setStyle("-fx-font-size: 14px; -fx-background-radius: 10px;");

        Map<String, String> uidMap = new HashMap<>();

        // Auto-fetch all users
        db.collection("users").get().addListener(() -> {
            try {
                ApiFuture<QuerySnapshot> future = db.collection("users").get();
                List<QueryDocumentSnapshot> docs = future.get().getDocuments();

                Platform.runLater(() -> {
                    userList.getItems().clear();
                    uidMap.clear();
                    for (DocumentSnapshot doc : docs) {
                        String username = doc.getString("username");
                        String uid = doc.getId();
                        if (username != null) {
                            userList.getItems().add(username);
                            uidMap.put(username, uid);
                        }
                    }
                });
            } catch (InterruptedException | ExecutionException ex) {
                ex.printStackTrace();
            }
        }, Runnable::run);

        userList.setOnMouseClicked(e -> {
            String selected = userList.getSelectionModel().getSelectedItem();
            if (selected == null) return;

            String uid = uidMap.get(selected);
            if (uid == null) return;

            db.collection("users").document(uid).get().addListener(() -> {
                try {
                    DocumentSnapshot doc = db.collection("users").document(uid).get().get();
                    if (!doc.exists()) return;

                    Map<String, Object> userData = doc.getData();
                    if (userData == null) return;

                    Platform.runLater(() -> {
                        userDetailsBox.getChildren().clear();
                        userDetailsBox.getChildren().add(new Text("👤 User Details"));
                        userDetailsBox.getChildren().add(new Separator());

                        for (Map.Entry<String, Object> entry : userData.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();

                            if (key.equals("topicsLearned") && value instanceof List) {
                                userDetailsBox.getChildren().add(new Label("📚 Topics Learned:"));
                                List<String> topics = (List<String>) value;
                                for (String topic : topics) {
                                    userDetailsBox.getChildren().add(new Label("• " + topic));
                                }
                            } else {
                                userDetailsBox.getChildren().add(new Label("🗂️ " + key + ": " + value));
                            }
                        }
                    });
                } catch (InterruptedException | ExecutionException ex) {
                    ex.printStackTrace();
                }
            }, Runnable::run);
        });

        return layout;
    }

    public Pane createDeleteUserPane() {
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.TOP_CENTER);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter Username to Delete");

        Label status = new Label();
        Button deleteBtn = new Button("Delete User");

        deleteBtn.setOnAction(e -> {
            String enteredUsername = usernameField.getText().trim();
            if (enteredUsername.isEmpty()) {
                status.setText("Username is required");
                return;
            }

            db.collection("users").get().addListener(() -> {
                try {
                    List<QueryDocumentSnapshot> docs = db.collection("users").get().get().getDocuments();
                    for (DocumentSnapshot doc : docs) {
                        String uname = doc.getString("username");
                        if (uname != null && uname.equalsIgnoreCase(enteredUsername)) {
                            doc.getReference().delete();
                            Platform.runLater(() -> status.setText("User deleted: " + enteredUsername));
                            return;
                        }
                    }
                    Platform.runLater(() -> status.setText("User not found"));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }, Runnable::run);
        });

        layout.getChildren().addAll(usernameField, deleteBtn, status);
        return layout;
    }

    public Pane createNotificationPane() {
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.TOP_CENTER);

        TextArea notificationArea = new TextArea();
        notificationArea.setPromptText("Enter notification to send to all users");
        notificationArea.setPrefRowCount(5);

        Label status = new Label();
        Button sendBtn = new Button("Send Notification");

        sendBtn.setOnAction(e -> {
            String note = notificationArea.getText().trim();
            if (note.isEmpty()) {
                status.setText("Notification cannot be empty");
                return;
            }

            Map<String, Object> notif = new HashMap<>();
            notif.put("message", note);
            notif.put("timestamp", FieldValue.serverTimestamp());

            db.collection("notifications").add(notif);
            status.setText("Notification sent!");
        });

        layout.getChildren().addAll(notificationArea, sendBtn, status);
        return layout;
    }
    public Pane createRoomManagementPane() {
            BorderPane content = new BorderPane();
            content.setPadding(new Insets(20));

            Label title = new Label("Rooms Dashboard");
            title.setFont(Font.font("Arial", 28));
            title.setStyle("-fx-text-fill: #333;");
            content.setTop(title);
            BorderPane.setAlignment(title, Pos.CENTER);

            // Left side: List of rooms
            ListView<String> roomList = new ListView<>();
            roomList.setPrefWidth(250);

            VBox roomListContainer = new VBox(10, new Label("Available Rooms:"), roomList);
            roomListContainer.setPadding(new Insets(10));
            roomListContainer.setPrefWidth(250);
            content.setLeft(roomListContainer);

            // Right side: Room details
            ScrollPane detailsPane = new ScrollPane();
            detailsPane.setFitToWidth(true);
            VBox detailsBox = new VBox(10);
            detailsBox.setPadding(new Insets(10));
            detailsPane.setContent(detailsBox);
            content.setCenter(detailsPane);

            // Load rooms from Firestore in background thread
            new Thread(() -> {
                try {
                    ApiFuture<QuerySnapshot> future = db.collection("rooms").get();
                    QuerySnapshot snapshot = future.get();
                    Platform.runLater(() -> {
                        for (DocumentSnapshot doc : snapshot.getDocuments()) {
                            roomList.getItems().add(doc.getId());
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();

            // When a room is selected, load its details
            roomList.getSelectionModel().selectedItemProperty().addListener((obs, old, selectedRoom) -> {
                if (selectedRoom != null) {
                    loadRoomDetails(selectedRoom, detailsBox);
                }
            });

            return content;
        }
        private void loadRoomDetails(String roomId, VBox detailsBox) {
            new Thread(() -> {
                try {
                    DocumentReference docRef = db.collection("rooms").document(roomId);
                    ApiFuture<DocumentSnapshot> future = docRef.get();
                    DocumentSnapshot doc = future.get();
                    Map<String, Object> data = doc.getData();

                    Platform.runLater(() -> {
                        detailsBox.getChildren().clear();

                        Label header = new Label("Room: " + roomId);
                        header.setFont(Font.font("Arial", 20));
                        detailsBox.getChildren().add(header);

                        if (data != null) {
                            for (Map.Entry<String, Object> entry : data.entrySet()) {
                                if (entry.getValue() instanceof Map) {
                                    VBox nestedBox = createNestedBox((Map<String, Object>) entry.getValue(), entry.getKey(), 1);
                                    detailsBox.getChildren().add(nestedBox);
                                } else {
                                    Label field = new Label(entry.getKey() + ": " + entry.getValue());
                                    field.setStyle("-fx-font-size: 14px;");
                                    detailsBox.getChildren().add(field);
                                }
                            }
                        } else {
                            Label empty = new Label("No data found in this room.");
                            detailsBox.getChildren().add(empty);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
        private VBox createNestedBox(Map<String, Object> map, String title, int indent) {
                VBox box = new VBox(5);
                box.setPadding(new Insets(5, 0, 5, indent * 20));
                Label titleLabel = new Label(title + ":");
                titleLabel.setFont(Font.font("Arial", 16));
                box.getChildren().add(titleLabel);

                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (entry.getValue() instanceof Map) {
                        VBox nested = createNestedBox((Map<String, Object>) entry.getValue(), entry.getKey(), indent + 1);
                        box.getChildren().add(nested);
                    } else {
                        Label field = new Label(entry.getKey() + ": " + entry.getValue());
                        field.setStyle("-fx-font-size: 13px;");
                        box.getChildren().add(field);
                    }
                }
                return box;
            }


}
