package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LineClearTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    private void fillRow(int row) {
        for (int col = 0; col < board.width(); col++) {
            board.fill(row, col);
        }
    }

    @Test
    void emptyBoardClearsNothing() {
        assertEquals(0, board.clearFullRows());
    }

    @Test
    void rowIsFullOnlyWhenEveryCellIsFilled() {
        for (int col = 0; col < 9; col++) {
            board.fill(19, col);
        }
        assertFalse(board.isRowFull(19));
        board.fill(19, 9);
        assertTrue(board.isRowFull(19));
    }

    @Test
    void fullBottomRowIsCleared() {
        fillRow(19);
        assertEquals(1, board.clearFullRows());
        assertFalse(board.isFilled(19, 0));
    }

    @Test
    void blocksAboveDropDownOneRow() {
        fillRow(19);
        board.fill(18, 3);
        board.clearFullRows();
        assertTrue(board.isFilled(19, 3));
        assertFalse(board.isFilled(18, 3));
    }

    @Test
    void almostFullRowIsNotCleared() {
        for (int col = 0; col < 9; col++) {
            board.fill(19, col);
        }
        assertEquals(0, board.clearFullRows());
        assertTrue(board.isFilled(19, 0));
    }

    @Test
    void fourRowsAtOnceIsATetris() {
        for (int row = 16; row < 20; row++) {
            fillRow(row);
        }
        board.fill(15, 0);
        assertEquals(4, board.clearFullRows());
        assertTrue(board.isFilled(19, 0));  // the block from row 15 fell 4 rows
        assertFalse(board.isFilled(18, 0));
        assertFalse(board.isFilled(15, 0));
    }

    @Test
    void rowsWithAGapBetweenThemAreBothCleared() {
        fillRow(19);
        fillRow(17);
        board.fill(18, 2); // between the two full rows: falls 1
        board.fill(16, 7); // above both full rows: falls 2
        assertEquals(2, board.clearFullRows());
        assertTrue(board.isFilled(19, 2));
        assertTrue(board.isFilled(18, 7));
        assertFalse(board.isFilled(18, 2));
        assertFalse(board.isFilled(17, 7));
    }
}