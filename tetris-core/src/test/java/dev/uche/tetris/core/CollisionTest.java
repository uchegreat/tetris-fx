package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CollisionTest {

    private Board board;
    private Piece square; // an O piece at the top, covering columns 4 and 5

    @BeforeEach
    void setUp() {
        board = new Board();
        square = Piece.spawn(TetrominoType.O, new Cell(0, 4));
    }

    @Test
    void moveByShiftsEveryCell() {
        Piece moved = square.moveBy(2, -1);
        assertEquals(new Cell(2, 3), moved.position());
        Set<Cell> expected = Set.of(new Cell(2, 3), new Cell(2, 4), new Cell(3, 3), new Cell(3, 4));
        assertEquals(expected, new HashSet<>(moved.cells()));
    }

    @Test
    void pieceFitsOnAnEmptyBoard() {
        assertTrue(board.canPlace(square));
    }

    @Test
    void pieceCannotGoPastTheLeftWall() {
        assertFalse(board.canPlace(square.moveBy(0, -5)));
    }

    @Test
    void pieceCanTouchTheRightWall() {
        assertTrue(board.canPlace(square.moveBy(0, 4)));
    }

    @Test
    void pieceCannotGoPastTheRightWall() {
        assertFalse(board.canPlace(square.moveBy(0, 5)));
    }

    @Test
    void pieceCanRestOnTheFloor() {
        assertTrue(board.canPlace(square.moveBy(18, 0)));
    }

    @Test
    void pieceCannotGoThroughTheFloor() {
        assertFalse(board.canPlace(square.moveBy(19, 0)));
    }

    @Test
    void pieceCannotOverlapAFilledCell() {
        board.fill(5, 4);
        assertFalse(board.canPlace(square.moveBy(4, 0)));
        assertTrue(board.canPlace(square.moveBy(3, 0)));
    }

    @Test
    void lockFillsThePieceCells() {
        Piece landed = square.moveBy(18, 0);
        board.lock(landed);
        for (Cell c : landed.cells()) {
            assertTrue(board.isFilled(c.row(), c.col()));
        }
        assertFalse(board.isFilled(17, 4));
    }

    @Test
    void lockingWhereThePieceDoesNotFitThrows() {
        Piece landed = square.moveBy(18, 0);
        board.lock(landed);
        assertThrows(IllegalStateException.class, () -> board.lock(landed));
    }

    @Test
    void rotatedIPieceRespectsTheFloor() {
        Piece vertical = Piece.spawn(TetrominoType.I, new Cell(0, 0)).rotateClockwise();
        assertTrue(board.canPlace(vertical.moveBy(16, 9)));
        assertFalse(board.canPlace(vertical.moveBy(17, 9)));
    }
}