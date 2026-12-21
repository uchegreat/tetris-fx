package dev.uche.tetris.app;

import dev.uche.tetris.core.Game;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/** The JavaFX application: builds the window and shows the game. */
public class TetrisApp extends Application {

    @Override
    public void start(Stage stage) {
        Game game = new Game();
        BoardView view = new BoardView(game);
        view.draw();

        stage.setTitle("Tetris FX");
        stage.setScene(new Scene(new StackPane(view)));
        stage.setResizable(false);
        stage.show();
    }
}
