package dev.uche.tetris.core;

/** The Tetris playfield: a grid of cells, each either empty or filled. */
public final class Board {

    public static final int DEFAULT_WIDTH = 10;
    public static final int DEFAULT_HEIGHT = 20;

    private final int width;
    private final int height;
    private final boolean[][] cells; // cells[row][col], row 0 is the top

    public Board(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Board size must be positive, got " + width + "x" + height);
        }
        this.width = width;
        this.height = height;
        this.cells = new boolean[height][width]; // Java zero-fills: all false
    }

    public Board() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public boolean isInside(int row, int col) {
        return row >= 0 && row < height && col >= 0 && col < width;
    }

    public boolean isFilled(int row, int col) {
        checkInside(row, col);
        return cells[row][col];
    }

    public void fill(int row, int col) {
        checkInside(row, col);
        cells[row][col] = true;
    }

    /** True if every cell of the piece is on the board and empty. */
    public boolean canPlace(Piece piece) {
        for (Cell c : piece.cells()) {
            if (!isInside(c.row(), c.col()) || cells[c.row()][c.col()]) {
                return false;
            }
        }
        return true;
    }

    /** Fixes a landed piece into the board so its cells become filled. */
    public void lock(Piece piece) {
        if (!canPlace(piece)) {
            throw new IllegalStateException("Cannot lock a piece where it does not fit: " + piece);
        }
        for (Cell c : piece.cells()) {
            cells[c.row()][c.col()] = true;
        }
    }

    /** True if every cell in the row is filled. */
    public boolean isRowFull(int row) {
        checkInside(row, 0);
        for (boolean filled : cells[row]) {
            if (!filled) {
                return false;
            }
        }
        return true;
    }

    /**
     * Removes every full row and drops the rows above down to fill the gaps.
     * Returns how many rows were cleared (0 to 4 in a normal game).
     */
    public int clearFullRows() {
        int cleared = 0;
        int writeRow = height - 1; // where the next kept row goes, starting at the bottom

        for (int readRow = height - 1; readRow >= 0; readRow--) {
            if (isRowFull(readRow)) {
                cleared++;
                continue; // skip it: this row disappears
            }
            if (writeRow != readRow) {
                cells[writeRow] = cells[readRow].clone(); // copy the row down
            }
            writeRow--;
        }

        // Whatever is left at the top becomes fresh, empty rows
        for (int row = writeRow; row >= 0; row--) {
            cells[row] = new boolean[width];
        }
        return cleared;
    }

    private void checkInside(int row, int col) {
        if (!isInside(row, col)) {
            throw new IndexOutOfBoundsException("Cell (" + row + ", " + col + ") is off the board");
        }
    }
}