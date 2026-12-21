package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CellTest {

    @Test
    void plusAddsRowsAndColumns() {
        assertEquals(new Cell(4, 6), new Cell(1, 2).plus(new Cell(3, 4)));
    }

    @Test
    void plusDoesNotChangeTheOriginal() {
        Cell cell = new Cell(1, 2);
        cell.plus(new Cell(5, 5));
        assertEquals(new Cell(1, 2), cell);
    }

    @Test
    void cellsWithSameValuesAreEqual() {
        assertEquals(new Cell(3, 7), new Cell(3, 7));
        assertEquals(new Cell(3, 7).hashCode(), new Cell(3, 7).hashCode());
    }
}