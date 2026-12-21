package dev.uche.tetris.app;

import dev.uche.tetris.core.Cell;
import dev.uche.tetris.core.Piece;
import dev.uche.tetris.core.TetrominoType;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** A small preview of the piece that will appear next. */
public final class NextPieceView extends Canvas {

    private static final int CELL_SIZE = 20;

    public NextPieceView() {
        super(4 * CELL_SIZE, 4 * CELL_SIZE);
    }

    public void draw(TetrominoType type) {
        GraphicsContext g = getGraphicsContext2D();
        g.clearRect(0, 0, getWidth(), getHeight());
        g.setFill(Color.web(PieceColors.hexFor(type)));
        for (Cell c : Piece.spawn(type, new Cell(1, 0)).cells()) {
            g.fillRect(c.col() * CELL_SIZE + 1, c.row() * CELL_SIZE + 1, CELL_SIZE - 2, CELL_SIZE - 2);
        }
    }
}