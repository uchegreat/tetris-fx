package dev.uche.tetris.app;

import dev.uche.tetris.core.Game;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/** The JavaFX application: builds the window, listens to keys and runs the timer. */
public class TetrisApp extends Application {

    private Game game;
    private BoardView boardView;
    private NextPieceView nextView;
    private Label scoreLabel;
    private Label linesLabel;
    private Label levelLabel;

    private long lastDropNanos = 0;

    @Override
    public void start(Stage stage) {
        game = new Game();
        boardView = new BoardView(game);
        nextView = new NextPieceView();
        scoreLabel = label(20);
        linesLabel = label(16);
        levelLabel = label(16);

        Label nextTitle = label(14);
        nextTitle.setText("NEXT");
        Label controls = label(13);
        controls.setText("← →   move\n↑   rotate\n↓   soft drop\nSpace   hard drop\nEnter   restart");

        VBox side = new VBox(14, scoreLabel, linesLabel, levelLabel, nextTitle, nextView, controls);
        side.setPadding(new Insets(16));
        side.setPrefWidth(190);

        BorderPane root = new BorderPane();
        root.setCenter(boardView);
        root.setRight(side);
        root.setStyle("-fx-background-color: #0b0d10;");

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(this::handleKey);

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                // Called about 60 times a second. Drop the piece only when enough time has passed.
                if (now - lastDropNanos >= game.dropIntervalMillis() * 1_000_000L) {
                    game.tick();
                    lastDropNanos = now;
                }
                refresh();
            }
        };
        timer.start();

        stage.setTitle("Tetris FX");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void handleKey(KeyEvent event) {
        switch (event.getCode()) {
            case LEFT -> game.moveLeft();
            case RIGHT -> game.moveRight();
            case UP -> game.rotate();
            case DOWN -> game.tick();
            case SPACE -> game.hardDrop();
            case ENTER -> restartIfOver();
            default -> {
                // ignore other keys
            }
        }
        refresh();
    }

    private void restartIfOver() {
        if (game.isGameOver()) {
            game = new Game();
            boardView.setGame(game);
        }
    }

    private void refresh() {
        boardView.draw();
        nextView.draw(game.nextType());
        scoreLabel.setText("Score   " + game.score());
        linesLabel.setText("Lines   " + game.linesCleared());
        levelLabel.setText("Level   " + game.level());
    }

    private static Label label(double fontSize) {
        Label label = new Label();
        label.setTextFill(Color.web("#e6e9ef"));
        label.setFont(Font.font(fontSize));
        return label;
    }
}