package dev.uche.tetris.core;

/** A position on the board: row 0 is the top, col 0 is the left. */
public record Cell(int row, int col) {

    /** Returns a new Cell moved by the given offset. This Cell is unchanged. */
    public Cell plus(Cell offset) {
        return new Cell(row + offset.row, col + offset.col);
    }
}
