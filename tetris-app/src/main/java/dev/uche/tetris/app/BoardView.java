package dev.uche.tetris.app;

import dev.uche.tetris.core.Board;
import dev.uche.tetris.core.Cell;
import dev.uche.tetris.core.Game;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Draws a Game onto a canvas. It only reads the game; it never changes it. */
public final class BoardView extends Canvas {

    static final int CELL_SIZE = 30; // pixels per board cell

    private static final Color BACKGROUND = Color.web("#111418");
    private static final Color GRID = Color.web("#1e232a");

    private final Game game;

    public BoardView(Game game) {
        super(game.board().width() * CELL_SIZE, game.board().height() * CELL_SIZE);
        this.game = game;
    }

    public void draw() {
        GraphicsContext g = getGraphicsContext2D();

        g.setFill(BACKGROUND);
        g.fillRect(0, 0, getWidth(), getHeight());

        Board board = game.board();
        for (int row = 0; row < board.height(); row++) {
            for (int col = 0; col < board.width(); col++) {
                if (board.isFilled(row, col)) {
                    drawCell(g, row, col, Color.web(PieceColors.LOCKED));
                } else {
                    g.setStroke(GRID);
                    g.strokeRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }
        }

        Color pieceColour = Color.web(PieceColors.hexFor(game.currentPiece().type()));
        for (Cell c : game.currentPiece().cells()) {
            drawCell(g, c.row(), c.col(), pieceColour);
        }
    }

    private void drawCell(GraphicsContext g, int row, int col, Color colour) {
        g.setFill(colour);
        g.fillRect(col * CELL_SIZE + 1, row * CELL_SIZE + 1, CELL_SIZE - 2, CELL_SIZE - 2);
    }
}