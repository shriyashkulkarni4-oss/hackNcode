package demo.Controller;



import demo.Model.GameModelHL;
import demo.View.GameViewHL;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.scene.control.Button;
import javafx.util.Duration;

public class GameControllerHL {
    private final GameModelHL model;
    private final GameViewHL view;
    
    public GameControllerHL(GameModelHL model, GameViewHL view) {
        this.model = model;
        this.view = view;
    }
    
    public void startNewGame() {
        model.pickNewTerms();
        view.createGameScreen();
        view.updateTermDisplays();
        
        // Set button actions after UI is created
        view.getHigherBtn().setOnAction(e -> handleGuess(true));
        view.getLowerBtn().setOnAction(e -> handleGuess(false));
    }
    
    private void handleGuess(boolean isHigher) {
        boolean correct = model.checkGuess(isHigher);
        view.showResultFeedback(correct);
        
        if (correct) {
            model.updateScores();
            
            PauseTransition pause = new PauseTransition(Duration.seconds(1.2));
            pause.setOnFinished(e -> {
                view.resetVSCircle();
                view.animateVolumeCounter(view.nextVolumeLabel, model.getNextTerm().volume());
                
                PauseTransition nextPause = new PauseTransition(Duration.seconds(0.8));
                nextPause.setOnFinished(event -> {
                    model.advanceRound();
                    view.updateTermDisplays();
                });
                nextPause.play();
            });
            pause.play();
        } else {
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(e -> {
                view.animateVolumeCounter(view.nextVolumeLabel, model.getNextTerm().volume());
                PauseTransition gameOverPause = new PauseTransition(Duration.seconds(1));
                gameOverPause.setOnFinished(ev -> {
                    Button restartBtn = view.showGameOver();
                    restartBtn.setOnAction(event -> restartGame());
                });
                gameOverPause.play();
            });
            pause.play();
        }
    }
    
    private void restartGame() {
        FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.7), view.getGameOverScreen());
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(event -> {
            view.getRoot().getChildren().remove(view.getGameOverScreen());
            model.resetGame();
            startNewGame();
        });
        fadeOut.play();
    }
}
