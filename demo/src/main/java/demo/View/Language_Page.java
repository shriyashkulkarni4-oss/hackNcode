/*package demo.View;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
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

public class Language_Page extends Application{

    public boolean[] isSelectedstart = {false};

    @Override
    public void start(Stage primaryStage) throws Exception {
        
        Text heading = new Text("CHOOSE A LANGUAGE");
        heading.setFont(Font.font("Times New Roman", FontWeight.BOLD, 35));
        heading.setFill(Color.GOLD);

        VBox vb = new VBox(50);
        vb.setStyle("padding: 20; alignment: center;");
        vb.getChildren().addAll(heading);
        vb.setAlignment(Pos.CENTER);
        vb.setTranslateY(-253);

        Image bgImage = new Image("assests/image/p1.jpeg");
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);

        Image boxImage = new Image("assests/image/box_image.png");
        ImageView imageView = new ImageView(boxImage);
        imageView.setFitWidth(800);
        imageView.setFitHeight(800);
        imageView.setPreserveRatio(true);

        // JAVA IMAGE & TEXT
        Image javaImage = new Image("assests/image/java_image.png");
        ImageView boxView = new ImageView(javaImage);
        boxView.setFitHeight(230);
        boxView.setFitWidth(230);
        boxView.setTranslateX(-130);
        boxView.setTranslateY(-75);
    
        Text java = new Text("JAVA");
        java.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        java.setFill(Color.GOLD);
        java.setTranslateX(-130);
        java.setTranslateY(-10);

        // FLUTTER
        Image flutterImage = new Image("assests/image/flutter_image.png");
        ImageView bView = new ImageView(flutterImage);
        bView.setFitHeight(230);
        bView.setFitWidth(230);
        bView.setTranslateX(-130);
        bView.setTranslateY(150);

        Text flutter = new Text("FLUTTER");
        flutter.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        flutter.setFill(Color.GOLD);
        flutter.setTranslateX(-130);
        flutter.setTranslateY(205);

        // PYTHON
        Image pythonImage = new Image("assests/image/python_image.png");
        ImageView bView2 = new ImageView(pythonImage);
        bView2.setFitHeight(230);
        bView2.setFitWidth(230);
        bView2.setTranslateX(130);
        bView2.setTranslateY(-75);

        Text python = new Text("PYTHON");
        python.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        python.setFill(Color.GOLD);
        python.setTranslateX(128);
        python.setTranslateY(-15);


        Image cppImage = new Image("assests/image/cpp_image.png");
        ImageView bView3 = new ImageView(cppImage);
        bView3.setFitHeight(218);
        bView3.setFitWidth(218);
        bView3.setTranslateX(130);
        bView3.setTranslateY(150);

        Text cpp = new Text("C++");
        cpp.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        cpp.setFill(Color.GOLD);
        cpp.setTranslateX(128);
        cpp.setTranslateY(200);


        boxView.setOnMouseEntered(e -> {
            boxView.setScaleX(1.08);
            boxView.setScaleY(1.08);
        });
        boxView.setOnMouseExited(e -> {
            boxView.setScaleX(1.0);
            boxView.setScaleY(1.0);
        });
        boxView.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                boxView.setScaleX(1.1);
                boxView.setScaleY(1.1);
                bView.setEffect(null);
                bView2.setEffect(null);
                bView3.setEffect(null);
                boxView.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                boxView.setScaleX(1.0);
                boxView.setScaleY(1.0);
                boxView.setEffect(null);
            }
           
        });

        bView.setOnMouseEntered(e -> {
            bView.setScaleX(1.08);
            bView.setScaleY(1.08);
        });
        bView.setOnMouseExited(e -> {
            bView.setScaleX(1.0);
            bView.setScaleY(1.0);
        });
        bView.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                bView.setScaleX(1.1);
                bView.setScaleY(1.1);
                boxView.setEffect(null);
                bView2.setEffect(null);
                bView3.setEffect(null);
                bView.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                bView.setScaleX(1.0);
                bView.setScaleY(1.0);
                bView.setEffect(null);
            }
           
        });
        bView2.setOnMouseEntered(e -> {
            bView2.setScaleX(1.08);
            bView2.setScaleY(1.08);
        });
        bView2.setOnMouseExited(e -> {
            bView2.setScaleX(1.0);
            bView2.setScaleY(1.0);
        });
        bView2.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                bView2.setScaleX(1.1);
                bView2.setScaleY(1.1);
                bView3.setEffect(null);
                boxView.setEffect(null);
                bView.setEffect(null);
                bView2.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                bView2.setScaleX(1.0);
                bView2.setScaleY(1.0);
                bView2.setEffect(null);
            }
           
        });
        bView3.setOnMouseEntered(e -> {
            bView3.setScaleX(1.08);
            bView3.setScaleY(1.08);
        });
        bView3.setOnMouseExited(e -> {
            bView3.setScaleX(1.0);
            bView3.setScaleY(1.0);
        });
        bView3.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                bView3.setScaleX(1.1);
                bView3.setScaleY(1.1);
                boxView.setEffect(null);
                bView2.setEffect(null);
                bView.setEffect(null);
                bView3.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                bView3.setScaleX(1.0);
                bView3.setScaleY(1.0);
                bView3.setEffect(null);
            }
           
        });
        
        // BACK BUTTON
        Image backBtn = new Image("/assests/image/back.png");
        ImageView back_ImageView = new ImageView(backBtn);
        back_ImageView.setFitHeight(300);
        back_ImageView.setFitWidth(300);
        back_ImageView.setTranslateX(-300);
        back_ImageView.setTranslateY(330);

        back_ImageView.setOnMouseEntered(e -> {
            back_ImageView.setScaleX(1.08);
            back_ImageView.setScaleY(1.08);
        });
        back_ImageView.setOnMouseExited(e -> {
            back_ImageView.setScaleX(1.0);
            back_ImageView.setScaleY(1.0);
        });
        back_ImageView.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                back_ImageView.setScaleX(1.1);
                back_ImageView.setScaleY(1.1);
                back_ImageView.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                back_ImageView.setScaleX(1.0);
                back_ImageView.setScaleY(1.0);
                back_ImageView.setEffect(null);
            }
           
        });

        // CONTINUE BUTTON
        Image continueBtn = new Image("assests/image/continue.png");
        ImageView continue_ImageView = new ImageView(continueBtn);
        continue_ImageView.setFitHeight(265);
        continue_ImageView.setFitWidth(265);
        continue_ImageView.setTranslateX(290);
        continue_ImageView.setTranslateY(335);

        continue_ImageView.setOnMouseEntered(e -> {
            continue_ImageView.setScaleX(1.08);
            continue_ImageView.setScaleY(1.08);
        });
        continue_ImageView.setOnMouseExited(e -> {
            continue_ImageView.setScaleX(1.0);
            continue_ImageView.setScaleY(1.0);
        });
        continue_ImageView.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                continue_ImageView.setScaleX(1.1);
                continue_ImageView.setScaleY(1.1);
                continue_ImageView.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                continue_ImageView.setScaleX(1.0);
                continue_ImageView.setScaleY(1.0);
                continue_ImageView.setEffect(null);
            }
           
        });

        // ROOT STACKPANE
        StackPane root = new StackPane(
                bgImageView,
                imageView,
                vb,
                boxView, java,  
                bView, flutter, 
                bView2, python, 
                bView3, cpp,  
                back_ImageView,
                continue_ImageView
        );

        root.setPrefSize(1000, 800);
        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setTitle("Language Selector");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}*/
package demo.View;

import java.util.concurrent.ExecutionException;

import javafx.geometry.Pos;
import javafx.scene.Scene;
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

public class Language_Page {

    public boolean[] isSelectedstart = {false};

    public void startLanguagePage(Stage primaryStage) {

        Text heading = new Text("CHOOSE A LANGUAGE");
        heading.setFont(Font.font("Times New Roman", FontWeight.BOLD, 35));
        heading.setFill(Color.GOLD);

        VBox vb = new VBox(50);
        vb.setStyle("padding: 20; alignment: center;");
        vb.getChildren().addAll(heading);
        vb.setAlignment(Pos.CENTER);
        vb.setTranslateY(-253);

        Image bgImage = new Image(getClass().getResource("/Assets/Images/p1.jpeg").toExternalForm());
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);

        Image boxImage = new Image(getClass().getResource("/Assets/Images/box_image.png").toExternalForm());
        ImageView imageView = new ImageView(boxImage);
        imageView.setFitWidth(800);
        imageView.setFitHeight(800);
        imageView.setPreserveRatio(true);

        Image javaImage = new Image(getClass().getResource("/Assets/Images/java_image.png").toExternalForm());
        ImageView boxView = new ImageView(javaImage);
        boxView.setFitHeight(230);
        boxView.setFitWidth(230);
        boxView.setTranslateX(-130);
        boxView.setTranslateY(-75);

        Text java = new Text("JAVA");
        java.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        java.setFill(Color.GOLD);
        java.setTranslateX(-130);
        java.setTranslateY(-10);

        Image flutterImage = new Image(getClass().getResource("/Assets/Images/flutter_image.png").toExternalForm());
        ImageView bView = new ImageView(flutterImage);
        bView.setFitHeight(230);
        bView.setFitWidth(230);
        bView.setTranslateX(-130);
        bView.setTranslateY(150);

        Text flutter = new Text("FLUTTER");
        flutter.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        flutter.setFill(Color.GOLD);
        flutter.setTranslateX(-130);
        flutter.setTranslateY(205);

        Image pythonImage = new Image(getClass().getResource("/Assets/Images/python_image.png").toExternalForm());
        ImageView bView2 = new ImageView(pythonImage);
        bView2.setFitHeight(230);
        bView2.setFitWidth(230);
        bView2.setTranslateX(130);
        bView2.setTranslateY(-75);

        Text python = new Text("PYTHON");
        python.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        python.setFill(Color.GOLD);
        python.setTranslateX(128);
        python.setTranslateY(-15);

        Image cppImage = new Image(getClass().getResource("/Assets/Images/cpp_image.png").toExternalForm());
        ImageView bView3 = new ImageView(cppImage);
        bView3.setFitHeight(218);
        bView3.setFitWidth(218);
        bView3.setTranslateX(130);
        bView3.setTranslateY(150);

        Text cpp = new Text("C++");
        cpp.setFont(Font.font("Times New Roman", FontWeight.BOLD, 30));
        cpp.setFill(Color.GOLD);
        cpp.setTranslateX(128);
        cpp.setTranslateY(200);

        // Event handlers
        setupSelectable(boxView, bView, bView2, bView3);
        setupSelectable(bView, boxView, bView2, bView3);
        setupSelectable(bView2, boxView, bView, bView3);
        setupSelectable(bView3, boxView, bView, bView2);

        // BACK BUTTON
        Image backBtn = new Image(getClass().getResource("/Assets/Images/Back_Button.png").toExternalForm());
        ImageView back_ImageView = new ImageView(backBtn);
        back_ImageView.setFitHeight(300);
        back_ImageView.setFitWidth(300);
        back_ImageView.setTranslateX(-300);
        back_ImageView.setTranslateY(330);
        addHoverEffect(back_ImageView);
        back_ImageView.setOnMouseClicked(e->{
            landing_ui landingUI = new landing_ui();
            landingUI.startLandingPage(primaryStage);
        });

        // CONTINUE BUTTON
        Image continueBtn = new Image(getClass().getResource("/Assets/Images/continue.png").toExternalForm());
        ImageView continue_ImageView = new ImageView(continueBtn);
        continue_ImageView.setFitHeight(265);
        continue_ImageView.setFitWidth(265);
        continue_ImageView.setTranslateX(290);
        continue_ImageView.setTranslateY(335);
        addHoverEffect(continue_ImageView);
        continue_ImageView.setOnMouseClicked(e->{
            learning_java learningPage = new learning_java();
            learningPage.startLearningJava(primaryStage); 
        });
         
        ImageView levelBtn = createImageButton(
    "/Assets/Images/store.png",
    265, 265,
    100, 335,
    () -> {
        Java JavaPage = new Java();
        try {
            JavaPage.startLevelPage(primaryStage);
        } catch (Exception e1) {
            
        }
    }
);

        StackPane root = new StackPane(
                bgImageView,
                imageView,
                vb,
                boxView, java,
                bView, flutter,
                bView2, python,
                bView3, cpp,
                back_ImageView,
                continue_ImageView
        );

        root.setPrefSize(1000, 800);
        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setTitle("Language Selector");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void setupSelectable(ImageView selected, ImageView... others) {
        selected.setOnMouseEntered(e -> {
            selected.setScaleX(1.08);
            selected.setScaleY(1.08);
        });
        selected.setOnMouseExited(e -> {
            selected.setScaleX(1.0);
            selected.setScaleY(1.0);
        });
        selected.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                selected.setScaleX(1.1);
                selected.setScaleY(1.1);
                selected.setEffect(new DropShadow(20, Color.GOLD));
                for (ImageView other : others) {
                    other.setEffect(null);
                }
            } else {
                selected.setScaleX(1.0);
                selected.setScaleY(1.0);
                selected.setEffect(null);
            }
        });
    }

    private void addHoverEffect(ImageView view) {
        view.setOnMouseEntered(e -> {
            view.setScaleX(1.08);
            view.setScaleY(1.08);
        });
        view.setOnMouseExited(e -> {
            view.setScaleX(1.0);
            view.setScaleY(1.0);
        });
        view.setOnMouseClicked(e -> {
            isSelectedstart[0] = !isSelectedstart[0];
            if (isSelectedstart[0]) {
                view.setScaleX(1.1);
                view.setScaleY(1.1);
                view.setEffect(new DropShadow(20, Color.GOLD));
            } else {
                view.setScaleX(1.0);
                view.setScaleY(1.0);
                view.setEffect(null);
            }
        });
    }
    private ImageView createImageButton(String imagePath, double width, double height, double translateX, double translateY, Runnable onClick) {
    Image image = new Image(getClass().getResource(imagePath).toExternalForm());
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(width);
    imageView.setFitHeight(height);
    imageView.setTranslateX(translateX);
    imageView.setTranslateY(translateY);
    addHoverEffect(imageView);

    imageView.setOnMouseClicked(e -> onClick.run());

    return imageView;
}
}
