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

    private void checkInside(int row, int col) {
        if (!isInside(row, col)) {
            throw new IndexOutOfBoundsException("Cell (" + row + ", " + col + ") is off the board");
        }
    }
}