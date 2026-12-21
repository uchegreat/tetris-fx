package dev.uche.tetris.core;

import java.util.List;

/** The seven Tetris pieces, each described by the four cells it covers. */
public enum TetrominoType {
    I(new Cell(0, 0), new Cell(0, 1), new Cell(0, 2), new Cell(0, 3)),
    O(new Cell(0, 0), new Cell(0, 1), new Cell(1, 0), new Cell(1, 1)),
    T(new Cell(0, 1), new Cell(1, 0), new Cell(1, 1), new Cell(1, 2)),
    S(new Cell(0, 1), new Cell(0, 2), new Cell(1, 0), new Cell(1, 1)),
    Z(new Cell(0, 0), new Cell(0, 1), new Cell(1, 1), new Cell(1, 2)),
    J(new Cell(0, 0), new Cell(1, 0), new Cell(1, 1), new Cell(1, 2)),
    L(new Cell(0, 2), new Cell(1, 0), new Cell(1, 1), new Cell(1, 2));

    private final List<Cell> cells;

    TetrominoType(Cell... cells) {
        this.cells = List.of(cells);
    }

    public List<Cell> cells() {
        return cells;
    }
}