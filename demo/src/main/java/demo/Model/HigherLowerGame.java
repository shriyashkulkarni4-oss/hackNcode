package demo.Model;

import demo.Controller.GameControllerHL;
import demo.View.GameViewHL;
import javafx.application.Application;
import javafx.stage.Stage;

public class HigherLowerGame extends Application {

    private GameModelHL model;
    private GameViewHL view;
    private GameControllerHL controller;

    

    @Override
    public void start(Stage primaryStage) {
        model = new GameModelHL();
        view = new GameViewHL(model);
        controller = new GameControllerHL(model, view);
        
        view.setupUI(primaryStage);
        controller.startNewGame();
        primaryStage.show();
    }
}