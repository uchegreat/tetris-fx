package dev.uche.tetris.app;

import dev.uche.tetris.core.Game;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/** The JavaFX application: builds the window, listens to keys, runs the timer, talks to the leaderboard. */
public class TetrisApp extends Application {

    private static final String SERVER_URL = "http://localhost:8080";

    private final LeaderboardClient leaderboard = new LeaderboardClient(SERVER_URL);

    private Game game;
    private BoardView boardView;
    private NextPieceView nextView;
    private Label scoreLabel;
    private Label linesLabel;
    private Label levelLabel;
    private Label leaderboardLabel;

    private long lastDropNanos = 0;
    private boolean gameOverHandled = false;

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
        Label leaderboardTitle = label(14);
        leaderboardTitle.setText("TOP 10");
        leaderboardLabel = label(13);
        leaderboardLabel.setText("Loading...");
        Label controls = label(12);
        controls.setText("← → move   ↑ rotate\n↓ soft drop   Space hard drop\nEnter restart");

        VBox side = new VBox(12, scoreLabel, linesLabel, levelLabel, nextTitle, nextView,
                leaderboardTitle, leaderboardLabel, controls);
        side.setPadding(new Insets(16));
        side.setPrefWidth(230);

        BorderPane root = new BorderPane();
        root.setCenter(boardView);
        root.setRight(side);
        root.setStyle("-fx-background-color: #0b0d10;");

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(this::handleKey);

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - lastDropNanos >= game.dropIntervalMillis() * 1_000_000L) {
                    game.tick();
                    lastDropNanos = now;
                }
                if (game.isGameOver() && !gameOverHandled) {
                    gameOverHandled = true;
                    // Dialogs can't open in the middle of an animation frame, so open it just after
                    Platform.runLater(TetrisApp.this::askForNameAndSubmit);
                }
                refresh();
            }
        };
        timer.start();

        stage.setTitle("Tetris FX");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        loadLeaderboard();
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
            gameOverHandled = false;
        }
    }

    private void askForNameAndSubmit() {
        int finalScore = game.score();
        TextInputDialog dialog = new TextInputDialog("Player");
        dialog.setTitle("Game over");
        dialog.setHeaderText("You scored " + finalScore + " points!");
        dialog.setContentText("Your name for the leaderboard:");

        Optional<String> answer = dialog.showAndWait();
        answer.map(String::trim)
                .filter(name -> !name.isEmpty())
                .map(name -> name.length() > 20 ? name.substring(0, 20) : name)
                .ifPresent(name -> submitScore(name, finalScore));
    }

    private void submitScore(String name, int points) {
        leaderboardLabel.setText("Saving...");
        CompletableFuture.runAsync(() -> leaderboard.submit(name, points))
                .thenRun(this::loadLeaderboard)
                .exceptionally(error -> {
                    showOffline();
                    return null;
                });
    }

    private void loadLeaderboard() {
        CompletableFuture.supplyAsync(leaderboard::top10)
                .thenAccept(rows -> Platform.runLater(() -> leaderboardLabel.setText(LeaderboardText.format(rows))))
                .exceptionally(error -> {
                    showOffline();
                    return null;
                });
    }

    private void showOffline() {
        Platform.runLater(() -> leaderboardLabel.setText("Offline\n(start the leaderboard server)"));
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