/*package demo.View;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class store extends Application{
    Image char1;
    private boolean charcnt = true;
    @Override
    public void start(Stage store_stage) throws Exception {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);
        Text heading = new Text("CUSTOMIZE YOUR CHARACTER");
        heading.setFont(Font.font("Times New Roman",FontWeight.BOLD,50));
        VBox vb = new VBox(heading);
        vb.setAlignment(Pos.TOP_CENTER);
        heading.setFill(Color.GOLD);
        heading.setTranslateY(10);
        Image back = new Image(getClass().getResource("/assets/back.png").toExternalForm()); // Use your background here
        ImageView backview = new ImageView(back);
        backview.setFitWidth(1000);
        backview.setFitHeight(800);
        StackPane root = new StackPane();
        Canvas canvas = new Canvas(500,500);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.TRANSPARENT);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        
        gc.drawImage(char1,0,0,500,500);
        root.getChildren().setAll(canvas);
        Button male = new Button("Male");
        Button female = new Button("Female");
        male.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                charcnt= true;
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                char1 = new Image(getClass().getResource("/assets/redimag.png").toExternalForm());
                gc.drawImage(char1,0,0,500,500);
            }
            
        });
        female.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                charcnt = false;
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                char1 = new Image(getClass().getResource("/assets/imafe.png").toExternalForm());
                gc.drawImage(char1,0,0,500,500);
            }
            
        });
        Image red = new Image(getClass().getResource("/assets/red.png").toExternalForm());
        
        ImageView redView = new ImageView(red);
        redView.setFitHeight(100);
        redView.setFitWidth(130);
        Button clr1 = new Button();
        clr1.setGraphic(redView);
        Image ochere = new Image(getClass().getResource("/assets/ochere.png").toExternalForm());
        ImageView ochView = new ImageView(ochere);
        ochView.setFitHeight(100);
        ochView.setFitWidth(130);
        Button clr2 = new Button();
        clr2.setGraphic(ochView);
        Image white = new Image(getClass().getResource("/assets/white.png").toExternalForm());
        ImageView whiteView = new ImageView(white);
        whiteView.setFitHeight(100);
        whiteView.setFitWidth(130);
        
        Button clr3 = new Button();
        clr3.setGraphic(whiteView);
        Image yellow = new Image(getClass().getResource("/assets/yellow.png").toExternalForm());
        ImageView yellowView = new ImageView(yellow);
        yellowView.setFitHeight(100);
        yellowView.setFitWidth(130);
        
        Button clr4 = new Button();
        clr4.setGraphic(yellowView);
        Image blue = new Image(getClass().getResource("/assets/blue.png").toExternalForm());
        ImageView blueView = new ImageView(blue);
        blueView.setFitHeight(100);
        blueView.setFitWidth(130);
        
        Button clr5 = new Button();
        clr5.setGraphic(blueView);

        clr1.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                if(charcnt==true){
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                char1 = new Image(getClass().getResource("/assets/redimag.png").toExternalForm());
                gc.drawImage(char1,0,0,500,500);
                }else{
                    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                    char1 = new Image(getClass().getResource("/assets/imafe.png").toExternalForm());
                    gc.drawImage(char1,0,0,500,500);
                }
            }
            
        });
        clr2.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                if(charcnt==true){
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                char1 =new Image(getClass().getResource("/assets/ochere.png").toExternalForm());
                gc.drawImage(char1,0,0,500,500);
                }else{
                    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                    char1 = new Image(getClass().getResource("/assets/ochereimg2.png").toExternalForm());
                    gc.drawImage(char1,0,0,500,500);
                }
            }
            
        });
        clr3.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                if(charcnt==true){
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                char1 = new Image(getClass().getResource("/assets/whiteimg.png").toExternalForm());
                gc.drawImage(char1,0,0,500,500);
                }else{
                    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                    char1 =new Image(getClass().getResource("/assets/whiteimg2.png").toExternalForm());
                    gc.drawImage(char1,0,0,500,500);
                }
            }
            
        });
        clr4.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                if(charcnt==true){
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                char1 = new Image(getClass().getResource("/assets/yellowimg.png").toExternalForm());
                gc.drawImage(char1,0,0,500,500);
                }else{
                    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                    char1 = new Image(getClass().getResource("/assets/yellowimg2.png").toExternalForm());
                    gc.drawImage(char1,0,0,500,500);
                }
            }
            
        });
        clr5.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                if(charcnt==true){
                    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                    char1 =new Image(getClass().getResource("/assets/blueimg.png").toExternalForm());
                    gc.drawImage(char1,0,0,500,500);
                }else{
                    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                    char1 = new Image(getClass().getResource("/assets/blueimg2.png").toExternalForm());
                    gc.drawImage(char1,0,0,500,500);
                }
            }
            
        });
        canvas.setTranslateY(48);
        VBox clrhbox = new VBox(10,clr1,clr2,clr3,clr4,clr5);
        clrhbox.setAlignment(Pos.CENTER);
        clrhbox.setStyle("-fx-border-color: cyan; -fx-border-width: 3px; -fx-border-radius: 10px;");
        clrhbox.setMaxWidth(200);
        clrhbox.setMaxHeight(650);
        StackPane optstp = new StackPane(clrhbox);

        StackPane stp = new StackPane(backview,vb,root,optstp);
        optstp.setTranslateX(-360);
        optstp.setTranslateY(50);
        StackPane.setAlignment(vb, Pos.TOP_CENTER);
        Scene sc = new Scene(stp);
        store_stage.setScene(sc);
        store_stage.setHeight(800);
        store_stage.setWidth(1000);
        store_stage.show();
    }
    
}*/
/*package demo.View;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class store {

    private boolean charcnt = true;
    private Image char1;

    public void showStore(Stage store_stage) {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);

        Text heading = new Text("CUSTOMIZE YOUR CHARACTER");
        heading.setFont(Font.font("Times New Roman", FontWeight.BOLD, 50));
        heading.setFill(Color.GOLD);

        VBox vb = new VBox(heading);
        vb.setAlignment(Pos.TOP_CENTER);
        heading.setTranslateY(10);

        Image back = new Image(getClass().getResource("/assets/back.png").toExternalForm());
        ImageView backview = new ImageView(back);
        backview.setFitWidth(1000);
        backview.setFitHeight(800);

        StackPane root = new StackPane();
        Canvas canvas = new Canvas(500, 500);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.TRANSPARENT);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        gc.drawImage(char1, 0, 0, 500, 500);
        root.getChildren().setAll(canvas);

        Button male = new Button("Male");
        Button female = new Button("Female");

        male.setOnAction(e -> {
            charcnt = true;
            char1 = new Image(getClass().getResource("/assets/redimag.png").toExternalForm());
            redraw(gc, canvas);
        });

        female.setOnAction(e -> {
            charcnt = false;
            char1 = new Image(getClass().getResource("/assets/imafe.png").toExternalForm());
            redraw(gc, canvas);
        });

        // Color buttons
        Button clr1 = createColorButton("/assets/red.png");
        Button clr2 = createColorButton("/assets/ochere.png");
        Button clr3 = createColorButton("/assets/white.png");
        Button clr4 = createColorButton("/assets/yellow.png");
        Button clr5 = createColorButton("/assets/blue.png");

        clr1.setOnAction(e -> switchCharacter(gc, canvas, "redimag", "imafe"));
        clr2.setOnAction(e -> switchCharacter(gc, canvas, "ochere", "ochereimg2"));
        clr3.setOnAction(e -> switchCharacter(gc, canvas, "whiteimg", "whiteimg2"));
        clr4.setOnAction(e -> switchCharacter(gc, canvas, "yellowimg", "yellowimg2"));
        clr5.setOnAction(e -> switchCharacter(gc, canvas, "blueimg", "blueimg2"));

        canvas.setTranslateY(48);

        VBox clrhbox = new VBox(10, clr1, clr2, clr3, clr4, clr5);
        clrhbox.setAlignment(Pos.CENTER);
        clrhbox.setStyle("-fx-border-color: cyan; -fx-border-width: 3px; -fx-border-radius: 10px;");
        clrhbox.setMaxWidth(200);
        clrhbox.setMaxHeight(650);

        StackPane optstp = new StackPane(clrhbox);
        optstp.setTranslateX(-360);
        optstp.setTranslateY(50);

        StackPane.setAlignment(vb, Pos.TOP_CENTER);
        StackPane stp = new StackPane(backview, vb, root, optstp);

        Scene sc = new Scene(stp);
        store_stage.setScene(sc);
        store_stage.setHeight(800);
        store_stage.setWidth(1000);
        store_stage.show();
    }

    private void switchCharacter(GraphicsContext gc, Canvas canvas, String maleImg, String femaleImg) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        if (charcnt) {
            char1 = new Image(getClass().getResource("/assets/" + maleImg + ".png").toExternalForm());
        } else {
            char1 = new Image(getClass().getResource("/assets/" + femaleImg + ".png").toExternalForm());
        }
        redraw(gc, canvas);
    }

    private void redraw(GraphicsContext gc, Canvas canvas) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.drawImage(char1, 0, 0, 500, 500);
    }

    private Button createColorButton(String imagePath) {
        Image img = new Image(getClass().getResource(imagePath).toExternalForm());
        ImageView iv = new ImageView(img);
        iv.setFitHeight(100);
        iv.setFitWidth(130);
        Button btn = new Button();
        btn.setGraphic(iv);
        return btn;
    }
} */
/*package demo.View;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class store {
    private boolean charcnt = true; // true = male, false = female
    private Image char1;

    public void startStorePage(Stage store_stage) {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);

        Text heading = new Text("CUSTOMIZE YOUR CHARACTER");
        heading.setFont(Font.font("Times New Roman", FontWeight.BOLD, 50));
        heading.setFill(Color.GOLD);

        VBox vb = new VBox(heading);
        vb.setAlignment(Pos.TOP_CENTER);
        heading.setTranslateY(10);

        Image background = new Image(getClass().getResource("/Assets/Images/back.png").toExternalForm());
        ImageView backview = new ImageView(background);
        backview.setFitWidth(1000);
        backview.setFitHeight(800);

        StackPane root = new StackPane();
        Canvas canvas = new Canvas(500, 500);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.TRANSPARENT);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        char1 = new Image(getClass().getResource("/Assets/Images/redimag.png").toExternalForm()); // default
        gc.drawImage(char1, 0, 0, 500, 500);
        root.getChildren().add(canvas);

        Button male = new Button("Male");
        Button female = new Button("Female");

        male.setOnAction(e -> {
            charcnt = true;
            char1 = new Image(getClass().getResource("/Assets/Images/redimag.png").toExternalForm());
            redraw(gc, canvas);
        });

        female.setOnAction(e -> {
            charcnt = false;
            char1 = new Image(getClass().getResource("/Assets/Images/imafe.png").toExternalForm());
            redraw(gc, canvas);
        });

        // Color buttons
        Button clr1 = createColorButton("/Assets/Images/red.png");
        Button clr2 = createColorButton("/Assets/Images/ochere.png");
        Button clr3 = createColorButton("/Assets/Images/white.png");
        Button clr4 = createColorButton("/Assets/Images/yellow.png");
        Button clr5 = createColorButton("/Assets/Images/blue.png");

        clr1.setOnAction(e -> switchCharacter(gc, canvas, "redimag", "imafe"));
        clr2.setOnAction(e -> switchCharacter(gc, canvas, "ochereimg-removebg-preview", "ochereimg2"));
        clr3.setOnAction(e -> switchCharacter(gc, canvas, "whiteimg", "whiteimg2"));
        clr4.setOnAction(e -> switchCharacter(gc, canvas, "yellowimg", "yellowimg2"));
        clr5.setOnAction(e -> switchCharacter(gc, canvas, "blueimg", "blueimg2"));

        canvas.setTranslateY(48);

        VBox colorButtons = new VBox(10, clr1, clr2, clr3, clr4, clr5);
        colorButtons.setAlignment(Pos.CENTER);
        colorButtons.setStyle("-fx-border-color: cyan; -fx-border-width: 3px; -fx-border-radius: 10px;");
        colorButtons.setMaxWidth(200);
        colorButtons.setMaxHeight(650);

        StackPane optionsPane = new StackPane(colorButtons);
        optionsPane.setTranslateX(-360);
        optionsPane.setTranslateY(50);

        StackPane.setAlignment(vb, Pos.TOP_CENTER);
        StackPane layout = new StackPane(backview, vb, root, optionsPane);

        Scene sc = new Scene(layout);
        store_stage.setScene(sc);
        store_stage.setHeight(800);
        store_stage.setWidth(1000);
        store_stage.setTitle("Store - Character Customization");
        store_stage.show();
    }

    private void switchCharacter(GraphicsContext gc, Canvas canvas, String maleImg, String femaleImg) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        if (charcnt) {
            char1 = new Image(getClass().getResource("/Assets/Images/" + maleImg + ".png").toExternalForm());
        } else {
            char1 = new Image(getClass().getResource("/Assets/Images/" + femaleImg + ".png").toExternalForm());
        }
        redraw(gc, canvas);
    }

    private void redraw(GraphicsContext gc, Canvas canvas) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.drawImage(char1, 0, 0, 500, 500);
    }

    private Button createColorButton(String imagePath) {
        Image img = new Image(getClass().getResource(imagePath).toExternalForm());
        ImageView iv = new ImageView(img);
        iv.setFitHeight(100);
        iv.setFitWidth(130);
        Button btn = new Button();
        btn.setGraphic(iv);
        return btn;
    }
}*/
/*package demo.View;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class store {
    private boolean charcnt = true; // true = male, false = female
    private Image char1;

    public void startStorePage(Stage store_stage) {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.BLACK);
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);

        Text heading = new Text("CUSTOMIZE YOUR CHARACTER");
        heading.setFont(Font.font("Times New Roman", FontWeight.BOLD, 50));
        heading.setFill(Color.GOLD);

        VBox vb = new VBox(heading);
        vb.setAlignment(Pos.TOP_CENTER);
        heading.setTranslateY(10);

        Image background = new Image(getClass().getResource("/Assets/Images/back.png").toExternalForm());
        ImageView backview = new ImageView(background);
        backview.setFitWidth(1000);
        backview.setFitHeight(800);

        StackPane root = new StackPane();
        Canvas canvas = new Canvas(500, 500);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.TRANSPARENT);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        char1 = new Image(getClass().getResource("/Assets/Images/redimag.png").toExternalForm()); // default
        gc.drawImage(char1, 0, 0, 500, 500);
        root.getChildren().add(canvas);

        Button male = new Button("Male");
        Button female = new Button("Female");

        male.setOnAction(e -> {
            charcnt = true;
            char1 = new Image(getClass().getResource("/Assets/Images/redimag.png").toExternalForm());
            redraw(gc, canvas);
        });

        female.setOnAction(e -> {
            charcnt = false;
            char1 = new Image(getClass().getResource("/Assets/Images/imafe.png").toExternalForm());
            redraw(gc, canvas);
        });

        // Color buttons
        Button clr1 = createColorButton("/Assets/Images/red.png");
        Button clr2 = createColorButton("/Assets/Images/ochere.png");
        Button clr3 = createColorButton("/Assets/Images/white.png");
        Button clr4 = createColorButton("/Assets/Images/yellow.png");
        Button clr5 = createColorButton("/Assets/Images/blue.png");

        clr1.setOnAction(e -> switchCharacter(gc, canvas, "redimag", "imafe"));
        clr2.setOnAction(e -> switchCharacter(gc, canvas, "ochereimg-removebg-preview", "ochereimg2"));
        clr3.setOnAction(e -> switchCharacter(gc, canvas, "whiteimg", "whiteimg2"));
        clr4.setOnAction(e -> switchCharacter(gc, canvas, "yellowimg", "yellowimg2"));
        clr5.setOnAction(e -> switchCharacter(gc, canvas, "blueimg", "blueimg2"));

        canvas.setTranslateY(48);

        VBox colorButtons = new VBox(10, clr1, clr2, clr3, clr4, clr5);
        colorButtons.setAlignment(Pos.CENTER);
        colorButtons.setStyle("-fx-border-color: cyan; -fx-border-width: 3px; -fx-border-radius: 10px;");
        colorButtons.setMaxWidth(200);
        colorButtons.setMaxHeight(650);

        StackPane optionsPane = new StackPane(colorButtons);
        optionsPane.setTranslateX(-360);
        optionsPane.setTranslateY(50);

        // Back button setup
        Button backButton = new Button("← Back");
        backButton.setStyle("-fx-font-size: 16px; -fx-background-color: gold; -fx-font-weight: bold;");
        StackPane.setAlignment(backButton, Pos.BOTTOM_CENTER);
        backButton.setTranslateX(20);
        backButton.setTranslateY(10);

        // Go back to landing page
        backButton.setOnAction(e -> {
            // Example: Load the landing page
            landing_ui landingPage = new landing_ui();
            landingPage.startLandingPage(store_stage); // You must have `landing` class with a `start(Stage)` method
        });

        StackPane.setAlignment(vb, Pos.TOP_CENTER);
        StackPane layout = new StackPane(backview, vb, root, optionsPane, backButton);

        Scene sc = new Scene(layout);
        store_stage.setScene(sc);
        store_stage.setHeight(800);
        store_stage.setWidth(1000);
        store_stage.setTitle("Store - Character Customization");
        store_stage.show();
    }

    private void switchCharacter(GraphicsContext gc, Canvas canvas, String maleImg, String femaleImg) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        if (charcnt) {
            char1 = new Image(getClass().getResource("/Assets/Images/" + maleImg + ".png").toExternalForm());
        } else {
            char1 = new Image(getClass().getResource("/Assets/Images/" + femaleImg + ".png").toExternalForm());
        }
        redraw(gc, canvas);
    }

    private void redraw(GraphicsContext gc, Canvas canvas) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.drawImage(char1, 0, 0, 500, 500);
    }

    private Button createColorButton(String imagePath) {
        Image img = new Image(getClass().getResource(imagePath).toExternalForm());
        ImageView iv = new ImageView(img);
        iv.setFitHeight(100);
        iv.setFitWidth(130);
        Button btn = new Button();
        btn.setGraphic(iv);
        return btn;
    }
}*/
package demo.View;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.SetOptions;
import demo.Model.Admin_Control;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class store {

    private String selectedColor = "blue"; // default
    private  Firestore db = Admin_Control.db;
    private final String userId = "test"; // Replace with dynamic user ID

    public void startStorePage(Stage storeStage) {
         Image backimg = new Image(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm());

        ImageView backview = new ImageView(backimg);
        StackPane root = new StackPane();
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(30));

        // Character Options
        HBox characters = new HBox(20);
        characters.setAlignment(Pos.CENTER);

        String[] colors = {"blue", "red", "yellow","white"};
        for (String color : colors) {
            Image img = new Image("/Assets/Images/" + color + "img.png");
            ImageView view = new ImageView(img);
            view.setFitHeight(150);
            view.setPreserveRatio(true);
            view.setOnMouseClicked(e -> selectedColor = color);
            characters.getChildren().add(view);
        }

        Button saveButton = new Button("Save Character");
        saveButton.setOnAction(e -> {
            Map<String, Object> colorData = new HashMap<>();
            colorData.put("character_color", selectedColor);
            try {
                Admin_Control.initializeFirebase();
                db=Admin_Control.db;
              
             
            }catch (IOException e1) {
                
                e1.printStackTrace();
            } 
         db.collection("users").document(userId).set(colorData, SetOptions.merge());
            landing_ui landingPage = new landing_ui();
            landingPage.startLandingPage(new Stage());
            storeStage.close();
        });

        vbox.getChildren().addAll(characters, saveButton);
        root.getChildren().addAll(backview,vbox);

        Scene scene = new Scene(root, 1000, 800);
        storeStage.setScene(scene);
        storeStage.setTitle("Store Page");
        storeStage.show();
    }
}



