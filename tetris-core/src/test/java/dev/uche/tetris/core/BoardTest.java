package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BoardTest {

    @Test
    void defaultBoardIsTenByTwenty() {
        Board board = new Board();
        assertEquals(10, board.width());
        assertEquals(20, board.height());
    }

    @Test
    void newBoardIsEmpty() {
        Board board = new Board(4, 3);
        for (int row = 0; row < board.height(); row++) {
            for (int col = 0; col < board.width(); col++) {
                assertFalse(board.isFilled(row, col), "cell " + row + "," + col);
            }
        }
    }

    @Test
    void fillMarksOnlyThatCell() {
        Board board = new Board();
        board.fill(19, 0);
        assertTrue(board.isFilled(19, 0));
        assertFalse(board.isFilled(19, 1));
    }

    @Test
    void isInsideChecksAllFourEdges() {
        Board board = new Board();
        assertTrue(board.isInside(0, 0));
        assertTrue(board.isInside(19, 9));
        assertFalse(board.isInside(-1, 0));
        assertFalse(board.isInside(0, -1));
        assertFalse(board.isInside(20, 0));
        assertFalse(board.isInside(0, 10));
    }

    @Test
    void accessingOffBoardCellThrows() {
        Board board = new Board();
        assertThrows(IndexOutOfBoundsException.class, () -> board.fill(20, 0));
    }

    @Test
    void nonPositiveSizeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Board(0, 20));
    }
}