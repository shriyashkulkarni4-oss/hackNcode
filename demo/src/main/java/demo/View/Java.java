/*package demo.View;


import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class Java extends Application {

    @Override
    public void startJava(Stage stage) {
        // Background image
        ImageView background = new ImageView(new Image(getClass().getResource("/Assets/Images/background.jpg").toExternalForm()));
        background.setFitWidth(1000);
        background.setFitHeight(800); // Bigger height to allow scrolling
       // background.setPreserveRatio(false);

        // Back button and title
        Button back = new Button(" <- Back to Menu");
        back.setStyle("-fx-background-color: #1e1e1e; -fx-text-fill: GOLd;");
        back.setFont(Font.font(null, FontWeight.BOLD, 25));
        back.setPadding(new Insets(10));
        back.setScaleX(0.9);
        back.setScaleY(0.5);

        ImageView loc = new ImageView(getClass().getResource("/Assets/Images/loc-removebg-preview.png").toExternalForm());
        loc.setFitWidth(30);
        loc.setFitHeight(30);
        loc.setTranslateY(10);

        Text msg = new Text("Learning Path");
        msg.setTranslateY(10);
         msg.setFont(Font.font(null, FontWeight.BOLD, 25));
        msg.setFill(Color.GOLD);
        msg.setTranslateX(-10);
        HBox topBar = new HBox(20, back,loc, msg);
        topBar.setPadding(new Insets(15, 0, 0, 15));

        // Progress box
        HBox progressBox = new HBox(10);
        progressBox.setPadding(new Insets(10));
        progressBox.setAlignment(Pos.CENTER);
        progressBox.setMaxWidth(900);
        progressBox.setMaxHeight(100);
        progressBox.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");

        Text complete = new Text("2/6");
        complete.setTranslateX(-200);
        complete.setFill(Color.WHITE);
        complete.setFont(new Font(30));
        Text complete1 = new Text("Levels Completed");
        complete1.setFont(new Font(15));
        complete1.setTranslateX(-230);
        complete1.setFill(Color.WHITE);
        VBox vb1 = new VBox(10, complete, complete1);

        ImageView tropy = new ImageView(getClass().getResource("/Assets/Images/trofy_image2.png").toExternalForm());
        tropy.setFitHeight(40);
        tropy.setFitWidth(40);
        Text earn = new Text("5/27");
        earn.setFill(Color.WHITE);
        earn.setFont(new Font(30));
        Text earn1 = new Text("Stars Earned");
        earn1.setFont(new Font(15));
        earn1.setFill(Color.WHITE);
        HBox hb = new HBox(tropy, earn);
        VBox vb2 = new VBox(10, hb, earn1);
        vb2.setAlignment(Pos.CENTER);
        vb2.setTranslateX(-50);

        Text tx3 = new Text("22%");
        tx3.setTranslateX(220);
        tx3.setFill(Color.WHITE);
        tx3.setFont(new Font(30));
        Text tx4 = new Text("Overall Progress");
        tx4.setFont(new Font(15));
        tx4.setTranslateX(200);
        tx4.setFill(Color.WHITE);
        VBox vb3 = new VBox(10, tx3, tx4);

        progressBox.getChildren().addAll(vb1, vb2, vb3);*/
package demo.View;

import java.util.concurrent.ExecutionException;

import demo.Controller.Fire_Update_User;
import demo.Controller.Level_Control;
import javafx.animation.TranslateTransition;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class Java {
    
    public void startLevelPage(Stage stage) throws InterruptedException, ExecutionException {
        // Background image
        Fire_Update_User obj = new Fire_Update_User();
        ImageView background = new ImageView(new Image(getClass().getResource("/Assets/Images/Background_Image.png").toExternalForm()));
        background.setFitWidth(1000);
        background.setFitHeight(800); // Bigger height to allow scrolling

        // Back button and title
        Button back = new Button(" <- Back ");
        back.setStyle("-fx-background-color: #1e1e1e; -fx-text-fill: GOLd;");
        back.setFont(Font.font(null, FontWeight.BOLD, 25));
        back.setPadding(new Insets(10));
        back.setScaleX(0.9);
        back.setScaleY(0.5);
        back.setOnMouseClicked(e->{
            landing_ui landingUI = new landing_ui();
            landingUI.startLandingPage(stage);
        });

        ImageView loc = new ImageView(getClass().getResource("/Assets/Images/loc-removebg-preview.png").toExternalForm());
        loc.setFitWidth(30);
        loc.setFitHeight(30);
        loc.setTranslateY(10);

        Text msg = new Text("Learning Path");
        msg.setTranslateY(10);
        msg.setFont(Font.font(null, FontWeight.BOLD, 25));
        msg.setFill(Color.GOLD);
        msg.setTranslateX(-10);

        HBox topBar = new HBox(20, back, loc, msg);
        topBar.setPadding(new Insets(15, 0, 0, 15));

        // Progress box
        HBox progressBox = new HBox(10);
        progressBox.setPadding(new Insets(10));
        progressBox.setAlignment(Pos.CENTER);
        progressBox.setMaxWidth(900);
        progressBox.setMaxHeight(100);
        progressBox.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");
        String levelPlayed = obj.getLevel()+ "/6";
        Text complete = new Text(levelPlayed);
        complete.setTranslateX(-200);
        complete.setFill(Color.WHITE);
        complete.setFont(new Font(30));
        Text complete1 = new Text("Levels Completed");
        complete1.setFont(new Font(15));
        complete1.setTranslateX(-230);
        complete1.setFill(Color.WHITE);
        VBox vb1 = new VBox(10, complete, complete1);

        ImageView tropy = new ImageView(getClass().getResource("/Assets/Images/trofy_image2.png").toExternalForm());
        tropy.setFitHeight(40);
        tropy.setFitWidth(40);
        String strs = obj.getStars(1) + "/27";
        Text earn = new Text(strs);
        earn.setFill(Color.WHITE);
        earn.setFont(new Font(30));
        Text earn1 = new Text("Stars Earned");
        earn1.setFont(new Font(15));
        earn1.setFill(Color.WHITE);
        HBox hb = new HBox(tropy, earn);
        VBox vb2 = new VBox(10, hb, earn1);
        vb2.setAlignment(Pos.CENTER);
        vb2.setTranslateX(-50);
        String progress = ((obj.getLevel())*100/6) + "%"; 
        Text tx3 = new Text(progress);
        tx3.setTranslateX(220);
        tx3.setFill(Color.WHITE);
        tx3.setFont(new Font(30));
        Text tx4 = new Text("Overall Progress");
        tx4.setFont(new Font(15));
        tx4.setTranslateX(200);
        tx4.setFill(Color.WHITE);
        VBox vb3 = new VBox(10, tx3, tx4);

        progressBox.getChildren().addAll(vb1, vb2, vb3);
        // ------------------ LEVELS AREA ---------------------
        VBox levelContainer = new VBox(40);
        levelContainer.setAlignment(Pos.CENTER);
        levelContainer.setPadding(new Insets(30));

         Button Lev1 = new Button();
        Lev1.setPadding(new Insets(10));
        Lev1.setAlignment(Pos.CENTER);
        Lev1.setMaxWidth(400);
        Lev1.setPrefHeight(180);
        Lev1.setTranslateX(-230 );
        Lev1.setTranslateY(30);
        Lev1.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");

        Lev1.setOnMouseEntered(e -> {
        Lev1.setScaleX(1.05); 
        Lev1.setScaleY(1.05);
   
        });

        Lev1.setOnMouseExited(e -> {
        Lev1.setScaleX(1);
        Lev1.setScaleY(1);
        });

       

        DropShadow glow = new DropShadow();
        glow.setColor(Color.ORANGE);
        glow.setRadius(20);
        glow.setOffsetX(0);
        glow.setOffsetY(0);

         Lev1.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),Lev1);
            up.setByY(-5);
            up.play();

            // Add glowing border
            Lev1.setEffect(glow);
         });
         Lev1.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), Lev1);
            down.setByY(5);
            down.play();

            // Remove glow
            Lev1.setEffect(null);
            
        });
        Lev1.setOnMouseClicked(e->{
         GameWithQuiz gq=new GameWithQuiz();
         try {
            Level_Control.currentLevel = 1;
            Level_Control.startLevel = true;
            gq.startGame(stage);
         } catch (Exception e1) {
          
            e1.printStackTrace();
         }
        });
        Label L1a = new Label("FirstSteps");
         L1a.setStyle("-fx-text-fill:gold;");
         L1a.setTranslateX(10);
         L1a.setFont(new Font(25));
        Button say = new Button("Beginner");
        say.setStyle("-fx-background-color:green;"+"-fx-background-radius: 20;"+"-fx-text-fill :black");
        say.setTranslateX(20);
        say.setTranslateY(7);
        say.setMinHeight(1);
        say.setPrefWidth(80);
        HBox say1a =new HBox(L1a,say); 
       
        Label L1b = new Label("Learn the basics of variables and data types in your coding journey.");
        L1b.setTranslateX(10);
        L1b.setWrapText(true);
        L1b.setFont(new Font(13));
        Button tag1 = new Button("Variable");
        tag1.setFocusTraversable(false);
        tag1.setTranslateX(10);
        tag1.setTranslateY(8);
         tag1.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag2 = new Button("Data types");
        tag2.setFocusTraversable(false);
        tag2.setTranslateX(10);
        tag2.setTranslateY(8);
         tag2.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag3 = new Button("Console Output");
        tag3.setFocusTraversable(false);
        tag3.setTranslateX(10);
        tag3.setTranslateY(8);
        tag3.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");
        HBox tagBox = new HBox(20,tag1,tag2,tag3);
        tagBox.setStyle("-fx-background-color:#1e1e1e; -fx-background-radius:12");
        
        
        ImageView star1 = displayStars(obj.getStars(1))[0];
        star1.setFitWidth(30);
        star1.setFitHeight(50);
        ImageView star2 = displayStars(obj.getStars(1))[1];
        star2.setFitWidth(30);
        star2.setFitHeight(50);
        ImageView star3 = displayStars(obj.getStars(1))[2];
        star3.setFitWidth(30);
        star3.setFitHeight(50);
        
        HBox star = new HBox(star1,star2,star3);
        star.setTranslateY(20);
        star.setTranslateX(10);
  
        VBox vb = new VBox(2,say1a,L1b,tagBox,star);
        vb.setMaxWidth(400);
        Lev1.setGraphic(vb);

        Button Lev2 = new Button();
        Lev2.setPadding(new Insets(10));
        Lev2.setAlignment(Pos.CENTER);
        Lev2.setMaxWidth(400);
        Lev2.setPrefHeight(180);
        Lev2.setTranslateX(230 );
        Lev2.setTranslateY(30);;
        Lev2.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");

       
        Lev2.setOnMouseEntered(e -> {
        Lev2.setScaleX(1.03); 
        Lev2.setScaleY(1.03);
   
        });

        Lev2.setOnMouseExited(e -> {
        Lev2.setScaleX(1);
        Lev2.setScaleY(1);
        });

        DropShadow glow1 = new DropShadow();
        glow1.setColor(Color.ORANGE);
        glow1.setRadius(20);
        glow1.setOffsetX(0);
        glow1.setOffsetY(0);

         Lev2.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),Lev2);
            up.setByY(-5);
            up.play();

            // Add glowing border
            Lev2.setEffect(glow1);
         });
         Lev2.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), Lev2);
            down.setByY(5);
            down.play();

            // Remove glow
            Lev2.setEffect(null);
        });
        Label L2a = new Label("Control Flow");
         L2a.setStyle("-fx-text-fill:gold;");
         L2a.setTranslateX(10);
         L2a.setFont(new Font(25));
        Button say2a = new Button("Beginner");
        say2a.setStyle("-fx-background-color:green;"+"-fx-background-radius: 20;"+"-fx-text-fill :black");
        say2a.setTranslateX(20);
        say2a.setTranslateY(7);
        say2a.setMinHeight(1);
        say2a.setPrefWidth(80);
        HBox say2Box =new HBox(5,L2a,say2a);
        
          Label L2b = new Label("Master if statements,loops,and decision making code.");
        L2b.setTranslateX(10);
        L2b.setWrapText(true);
        L2b.setFont(new Font(13));

        Button tag2a = new Button("If Statements");
        tag2a.setFocusTraversable(false);
        tag2a.setTranslateX(10);
        tag2a.setTranslateY(8);
         tag2a.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag2b = new Button("Loops");
        tag2b.setFocusTraversable(false);
        tag2b.setTranslateX(10);
        tag2b.setTranslateY(8);
         tag2b.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag2c = new Button("Conditions");
        tag2c.setFocusTraversable(false);
        tag2c.setTranslateX(10);
        tag2c.setTranslateY(8);
        tag2c.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");

        HBox tagBox2 = new HBox(20,tag2a,tag2b,tag2c);
        tagBox2.setStyle("-fx-background-color:#1e1e1e; -fx-background-radius:12");

         ImageView star2a = new ImageView(getClass().getResource("/Assets/Images/starImage-removebg-preview.png").toExternalForm());
        star2a.setFitWidth(30);
        star2a.setFitHeight(30);
        ImageView star2b = new ImageView(getClass().getResource("/Assets/Images/starImage-removebg-preview.png").toExternalForm());
        star2b.setFitWidth(30);
        star2b.setFitHeight(30);

        HBox starBox = new HBox(star2a,star2b);
        starBox.setTranslateY(20);
        starBox.setTranslateX(10);

         VBox vb2Box = new VBox(5,say2Box,L2b,tagBox2,starBox);
        vb2Box.setMaxWidth(400);
        Lev2.setGraphic(vb2Box);
        

        Button Lev3 = new Button();
        Lev3.setPadding(new Insets(10));
        Lev3.setAlignment(Pos.CENTER);
        Lev3.setMaxWidth(400);
        Lev3.setPrefHeight(180);
        Lev3.setTranslateX(-230 );
        Lev3.setTranslateY(30);;
        Lev3.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");
        Lev3.setOnMouseEntered(e -> {
        Lev3.setScaleX(1.05); 
        Lev3.setScaleY(1.05);
   
        });

        Lev3.setOnMouseExited(e -> {
        Lev3.setScaleX(1);
        Lev3.setScaleY(1);
        });        

       

        DropShadow glow2 = new DropShadow();
        glow2.setColor(Color.ORANGE);
        glow2.setRadius(20);
        glow2.setOffsetX(0);
        glow2.setOffsetY(0);

         Lev3.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),Lev3);
            up.setByY(-5);
            up.play();

            // Add glowing border
            Lev3.setEffect(glow);
         });
         Lev3.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), Lev3);
            down.setByY(5);
            down.play();

         // Remove glow
            Lev3.setEffect(null);
        });
        Label L3a = new Label("Functions & Methods");
        L3a.setStyle("-fx-text-fill:gold;");
         L3a.setTranslateX(10);
         L3a.setFont(new Font(25));
        Button say3a = new Button("Beginner");
        say3a.setStyle("-fx-background-color:green;"+"-fx-background-radius: 20;"+"-fx-text-fill :black");
        say3a.setTranslateX(20);
        say3a.setTranslateY(7);
        say3a.setMinHeight(1);
        say3a.setPrefWidth(80);
        HBox say3Box =new HBox(L3a,say3a);

         Label L3b = new Label("Create reusable code blocks and understand function parameters.");
        L3b.setTranslateX(10);
        L3b.setWrapText(true);
        L3b.setFont(new Font(13));

        
        Button tag3a = new Button("Functions");
        tag3a.setFocusTraversable(false);
        tag3a.setTranslateX(10);
        tag3a.setTranslateY(8);
         tag3a.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag3b = new Button("Prameters");
        tag3b.setFocusTraversable(false);
        tag3b.setTranslateX(10);
        tag3b.setTranslateY(8);
         tag3b.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag3c = new Button("Return Values");
        tag3c.setFocusTraversable(false);
        tag3c.setTranslateX(10);
        tag3c.setTranslateY(8);
        tag3c.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");

        HBox tagBox3 = new HBox(20,tag3a,tag3b,tag3c);
        tagBox3.setStyle("-fx-background-color:#1e1e1e; -fx-background-radius:12");

               
        VBox vb3Box = new VBox(say3Box,L3b,tagBox3);
        Lev3.setGraphic(vb3Box);


        Button Lev4 = new Button();
        Lev4.setPadding(new Insets(10));
        Lev4.setAlignment(Pos.CENTER);
        Lev4.setMaxWidth(400);
        Lev4.setPrefHeight(180);
        Lev4.setTranslateX(230 );
        Lev4.setTranslateY(30);;
        Lev4.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");

        Lev4.setOnMouseEntered(e -> {
        Lev4.setScaleX(1.05); 
        Lev4.setScaleY(1.05);
   
        });

        Lev4.setOnMouseExited(e -> {
         Lev4.setScaleX(1);
         Lev4.setScaleY(1);
        });        

       

        DropShadow glow3 = new DropShadow();
        glow3.setColor(Color.ORANGE);
        glow3.setRadius(20);
        glow3.setOffsetX(0);
        glow3.setOffsetY(0);

         Lev4.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),Lev4);
            up.setByY(-5);
            up.play();

            // Add glowing border
            Lev4.setEffect(glow);
         });
         Lev4.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), Lev4);
            down.setByY(5);
            down.play();

            // Remove glow
            Lev4.setEffect(null);
        });
        Label L4a = new Label("Arrays & Lists");
        L4a.setStyle("-fx-text-fill:gold;");
         L4a.setTranslateX(10);
         L4a.setFont(new Font(25));
        Button say4a = new Button("Intermediate");
        say4a.setStyle("-fx-background-color:orange;"+"-fx-background-radius: 20;"+"-fx-text-fill :black");
        say4a.setTranslateX(20);
        say4a.setTranslateY(7);
        say4a.setMinHeight(1);
        say4a.setPrefWidth(100);
        HBox say4Box =new HBox(L4a,say4a);

         Label L4b = new Label("Work with collections of data and array manipulation techniques.");
        L4b.setTranslateX(10);
        L4b.setWrapText(true);
        L4b.setFont(new Font(13));

         Button tag4a = new Button("Arrays");
        tag4a.setFocusTraversable(false);
        tag4a.setTranslateX(10);
        tag4a.setTranslateY(8);
         tag4a.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag4b = new Button("Lists");
        tag4b.setFocusTraversable(false);
        tag4b.setTranslateX(10);
        tag4b.setTranslateY(8);
         tag4b.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag4c = new Button("Iteration");
        tag4c.setFocusTraversable(false);
        tag4c.setTranslateX(10);
        tag4c.setTranslateY(8);
        tag4c.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");
        Button tag4d = new Button("Indexing");
        tag4d.setFocusTraversable(false);
        tag4d.setTranslateX(10);
        tag4d.setTranslateY(8);
        tag4d.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");

        HBox tagBox4 = new HBox(10,tag4a,tag4b,tag4c,tag4d);
        tagBox4.setStyle("-fx-background-color:#1e1e1e; -fx-background-radius:12");

         VBox vb4Box = new VBox(8,say4Box,L4b,tagBox4);
        Lev4.setGraphic(vb4Box);



         Button Lev5 = new Button();
        Lev5.setPadding(new Insets(10));
        Lev5.setAlignment(Pos.CENTER);
        Lev5.setMaxWidth(400);
        Lev5.setPrefHeight(180);
        Lev5.setTranslateX(-230 );
        Lev5.setTranslateY(30);;
        Lev5.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");

         Lev5.setOnMouseEntered(e -> {
        Lev5.setScaleX(1.05); 
        Lev5.setScaleY(1.05);
   
        });

        Lev5.setOnMouseExited(e -> {
         Lev5.setScaleX(1);
         Lev5.setScaleY(1);
        });                

       

        DropShadow glow4 = new DropShadow();
        glow4.setColor(Color.ORANGE);
        glow4.setRadius(20);
        glow4.setOffsetX(0);
        glow4.setOffsetY(0);

         Lev5.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),Lev5);
            up.setByY(-5);
            up.play();

            // Add glowing border
            Lev5.setEffect(glow);
         });
         Lev5.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), Lev5);
            down.setByY(5);
            down.play();

            // Remove glow
            Lev5.setEffect(null);
        });

         Label L5a = new Label("Object-Oriented \nProgramming");
        L5a.setStyle("-fx-text-fill:gold;");
         L5a.setTranslateX(10);
         L5a.setFont(new Font(25));
        Button say5a = new Button("Intermediate");
        say5a.setStyle("-fx-background-color:orange;"+"-fx-background-radius: 20;"+"-fx-text-fill :black");
        say5a.setTranslateX(20);
        say5a.setTranslateY(7);
        say5a.setMinHeight(1);
        say5a.setPrefWidth(100);
        HBox say5Box =new HBox(L5a,say5a);

         Label L5b = new Label("Understand Classes, objects,and the principles of OOP.");
        L5b.setTranslateX(10);
        L5b.setWrapText(true);
        L5b.setFont(new Font(13));

       
          Button tag5a = new Button("Classes");
        tag5a.setFocusTraversable(false);
        tag5a.setTranslateX(10);
        tag5a.setTranslateY(8);
         tag5a.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag5b = new Button("Objects");
        tag5b.setFocusTraversable(false);
        tag5b.setTranslateX(10);
        tag5b.setTranslateY(8);
         tag5b.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag5c = new Button("Inheritance");
        tag5c.setFocusTraversable(false);
        tag5c.setTranslateX(10);
        tag5c.setTranslateY(8);
        tag5c.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");
        Button tag5d = new Button("Encapsulation");
        tag5d.setFocusTraversable(false);
        tag5d.setTranslateX(10);
        tag5d.setTranslateY(8);
        tag5d.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");

        HBox tagBox5 = new HBox(10,tag5a,tag5b,tag5c,tag5d);
        tagBox5.setStyle("-fx-background-color:#1e1e1e; -fx-background-radius:12");

        VBox vb5Box = new VBox(8,say5Box,L5b,tagBox5);
        Lev5.setGraphic(vb5Box);


         Button Lev6 = new Button();
        Lev6.setPadding(new Insets(10));
        Lev6.setAlignment(Pos.CENTER);
        Lev6.setMaxWidth(400);
        Lev6.setPrefHeight(180);
        Lev6.setTranslateX(230 );
        Lev6.setTranslateY(10);;
        Lev6.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");
        
         Lev6.setOnMouseEntered(e -> {
        Lev6.setScaleX(1.05); 
        Lev6.setScaleY(1.05);
   
        });

        Lev6.setOnMouseExited(e -> {
         Lev6.setScaleX(1);
         Lev6.setScaleY(1);
        });                

       

        DropShadow glow5 = new DropShadow();
        glow5.setColor(Color.ORANGE);
        glow5.setRadius(20);
        glow5.setOffsetX(0);
        glow5.setOffsetY(0);

         Lev6.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),Lev6);
            up.setByY(-5);
            up.play();

            // Add glowing border
            Lev6.setEffect(glow);
         });
         Lev6.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), Lev6);
            down.setByY(5);
            down.play();

            // Remove glow
            Lev6.setEffect(null);
        });
         Label L6a = new Label("Error Handling");
        L6a.setStyle("-fx-text-fill:gold;");
         L6a.setTranslateX(10);
         L6a.setFont(new Font(25));
        Button say6a = new Button("Intermediate");
        say6a.setStyle("-fx-background-color:orange;"+"-fx-background-radius: 20;"+"-fx-text-fill :black");
        say6a.setTranslateX(20);
        say6a.setTranslateY(7);
        say6a.setMinHeight(1);
        say6a.setPrefWidth(100);
        HBox say6Box =new HBox(L6a,say6a);

         Label L6b = new Label("Learn to handle exceptions and debug your code effectively.");
        L6b.setTranslateX(10);
        L6b.setWrapText(true);
        L6b.setFont(new Font(13));

          Button tag6a = new Button("Try-Catch");
        tag6a.setFocusTraversable(false);
        tag6a.setTranslateX(10);
        tag6a.setTranslateY(8);
         tag6a.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag6b = new Button("Exception");
        tag6b.setFocusTraversable(false);
        tag6b.setTranslateX(10);
        tag6b.setTranslateY(8);
         tag6b.setStyle("-fx-background-color:black;"+"-fx-background-radius: 20;"+"-fx-text-fill :white");
        Button tag6c = new Button("Debugging");
        tag6c.setFocusTraversable(false);
        tag6c.setTranslateX(10);
        tag6c.setTranslateY(8);
        tag6c.setStyle("-fx-background-color:black;"+"-fx-background-radius:20;"+"-fx-text-fill :white;");

        HBox tagBox6 = new HBox(10,tag6a,tag6b,tag6c);
        tagBox6.setStyle("-fx-background-color:#1e1e1e; -fx-background-radius:12");

        VBox vb6Box = new VBox(8,say6Box,L6b,tagBox6);
        Lev6.setGraphic(vb6Box);

         Button end = new Button();
        end.setPadding(new Insets(10));
        end.setAlignment(Pos.CENTER);
        end.setMaxWidth(500);
        end.setPrefHeight(100);
        //end.setTranslateX(50 );
        end.setTranslateY(37);
        end.setStyle("-fx-background-color: #1e1e1e;" +
                " -fx-border-color: orange;" +
                " -fx-border-width: 2;" +
                "-fx-background-radius: 10;");

       

        DropShadow glowend = new DropShadow();
        glowend.setColor(Color.ORANGE);
        glowend.setRadius(20);
        glowend.setOffsetX(0);
        glowend.setOffsetY(0);

         end.setOnMousePressed((MouseEvent e) -> {
            // Move up slightly
            TranslateTransition up = new TranslateTransition(javafx.util.Duration.millis(100),end);
            up.setByY(-5);
            up.play();

            // Add glowing border
            end.setEffect(glowend);
         });
         end.setOnMouseReleased((MouseEvent e) -> {
            TranslateTransition down = new TranslateTransition(javafx.util.Duration.millis(100), end);
            down.setByY(5);
            down.play();

            // Remove glow
            Lev1.setEffect(null);
         });


         ImageView tropyendView = new ImageView(getClass().getResource("/Assets/Images/trofy_image2.png").toExternalForm());
         tropyendView.setFitHeight(40);
         tropyendView.setFitWidth(40);
         Label endLabel1 = new Label("Journey Complete !");
         endLabel1.setFont(new Font(25));
         Label endLabel2 = new Label("Master all levels to becomes a coding wizard !");
         endLabel2.setFont(new Font(20));
         endLabel2.setTranslateX(20);

         HBox endBox = new HBox(tropyendView,endLabel1);
         endBox.setTranslateX(100);
         endBox.setTranslateY(5);

         VBox vbendBox = new VBox(10,endBox,endLabel2);
         end.setGraphic(vbendBox);

        levelContainer.getChildren().addAll(Lev1,Lev2,Lev3,Lev4,Lev5,Lev6,end);
        
        // Add middle white vertical line behind levels (optional)
        Line verticalLine = new Line(0, 0, 0, 1500);
       verticalLine.setStroke(Color.ORANGE);
     
        verticalLine.setStrokeWidth(2);

        // Put both vertical line and levels inside StackPane
        StackPane lineWithLevels = new StackPane(verticalLine, levelContainer);
        StackPane.setAlignment(verticalLine, Pos.TOP_CENTER);
        StackPane.setAlignment(levelContainer, Pos.TOP_CENTER);

// Then put this StackPane in ScrollPane
        ScrollPane scrollPane = new ScrollPane(lineWithLevels);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        // ------------------ MAIN CONTENT AREA ---------------------
        VBox mainContent = new VBox(20);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(20));
        mainContent.getChildren().addAll(topBar, progressBox, scrollPane);

        StackPane root = new StackPane(background, mainContent);
        Scene scene = new Scene(root, 1000, 800);
        stage.setScene(scene);
        stage.setTitle("Learning Path");
        stage.show();
    }
    private ImageView[] displayStars(int starCount) {
        ImageView[] starViews = new ImageView[3];
      //   int[] positions = {-120, 0, 120};

        for (int i = 0; i < 3; i++) {
            String starPath = (i < starCount)
                    ? "/Assets/Images/str1-removebg-preview.png"
                    : "/Assets/Images/strBlank-removebg-preview.png";

            starViews[i] = new ImageView(getClass().getResource(starPath).toExternalForm());
        }

        return starViews;
    }
}
