package dev.uche.tetris.core;

import java.util.ArrayList;
import java.util.List;

/**
 * A tetromino in play: its type, how many quarter-turns clockwise it has rotated (0-3),
 * and where its top-left corner sits on the board. Pieces never change; moving or
 * rotating one gives you a new Piece.
 */
public record Piece(TetrominoType type, int rotation, Cell position) {

    public Piece {
        if (rotation < 0 || rotation > 3) {
            throw new IllegalArgumentException("rotation must be 0-3, got " + rotation);
        }
    }

    /** A new piece in its starting orientation. */
    public static Piece spawn(TetrominoType type, Cell position) {
        return new Piece(type, 0, position);
    }

    public Piece rotateClockwise() {
        return new Piece(type, (rotation + 1) % 4, position);
    }

    public Piece rotateCounterClockwise() {
        return new Piece(type, (rotation + 3) % 4, position);
    }

    /** A copy of this piece moved by the given number of rows and columns. */
    public Piece moveBy(int dRow, int dCol) {
        return new Piece(type, rotation, position.plus(new Cell(dRow, dCol)));
    }

    /** The piece's four cells relative to its top-left corner, after rotation. */
    public List<Cell> shape() {
        List<Cell> shape = type.cells();
        for (int i = 0; i < rotation; i++) {
            shape = rotateOnceClockwise(shape);
        }
        return shape;
    }

    /** The four cells this piece covers on the board. */
    public List<Cell> cells() {
        return shape().stream().map(position::plus).toList();
    }

    private static List<Cell> rotateOnceClockwise(List<Cell> cells) {
        // Clockwise quarter-turn on a grid where rows grow downwards: (row, col) -> (col, -row)
        List<Cell> rotated = new ArrayList<>();
        for (Cell c : cells) {
            rotated.add(new Cell(c.col(), -c.row()));
        }

        // Shift so the smallest row and column are 0 again (keeps the shape in its box)
        int minRow = Integer.MAX_VALUE;
        int minCol = Integer.MAX_VALUE;
        for (Cell c : rotated) {
            minRow = Math.min(minRow, c.row());
            minCol = Math.min(minCol, c.col());
        }

        List<Cell> normalised = new ArrayList<>();
        for (Cell c : rotated) {
            normalised.add(new Cell(c.row() - minRow, c.col() - minCol));
        }
        return List.copyOf(normalised);
    }
}