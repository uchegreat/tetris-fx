package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class PieceTest {

    private static final Cell ORIGIN = new Cell(0, 0);

    /** Compare shapes ignoring the order of cells. */
    private static Set<Cell> asSet(List<Cell> cells) {
        return new HashSet<>(cells);
    }

    @Test
    void newPieceHasItsBasicShape() {
        Piece piece = Piece.spawn(TetrominoType.T, ORIGIN);
        assertEquals(0, piece.rotation());
        assertEquals(asSet(TetrominoType.T.cells()), asSet(piece.shape()));
    }

    @Test
    void rotatingIPieceMakesItVertical() {
        Piece rotated = Piece.spawn(TetrominoType.I, ORIGIN).rotateClockwise();
        Set<Cell> vertical = Set.of(new Cell(0, 0), new Cell(1, 0), new Cell(2, 0), new Cell(3, 0));
        assertEquals(vertical, asSet(rotated.shape()));
    }

    @Test
    void rotatingTPieceMakesItPointRight() {
        Piece rotated = Piece.spawn(TetrominoType.T, ORIGIN).rotateClockwise();
        Set<Cell> pointingRight = Set.of(new Cell(0, 0), new Cell(1, 0), new Cell(1, 1), new Cell(2, 0));
        assertEquals(pointingRight, asSet(rotated.shape()));
    }

    @ParameterizedTest
    @EnumSource(TetrominoType.class)
    void fourClockwiseTurnsGetBackToTheStart(TetrominoType type) {
        Piece piece = Piece.spawn(type, ORIGIN);
        Piece turned = piece.rotateClockwise().rotateClockwise().rotateClockwise().rotateClockwise();
        assertEquals(asSet(piece.shape()), asSet(turned.shape()));
    }

    @ParameterizedTest
    @EnumSource(TetrominoType.class)
    void counterClockwiseUndoesClockwise(TetrominoType type) {
        Piece piece = Piece.spawn(type, ORIGIN);
        assertEquals(piece, piece.rotateClockwise().rotateCounterClockwise());
    }

    @Test
    void oPieceLooksTheSameWhenRotated() {
        Piece square = Piece.spawn(TetrominoType.O, ORIGIN);
        assertEquals(asSet(square.shape()), asSet(square.rotateClockwise().shape()));
    }

    @Test
    void cellsAreShiftedToThePiecePosition() {
        Piece piece = Piece.spawn(TetrominoType.T, new Cell(5, 3));
        Set<Cell> expected = Set.of(new Cell(5, 4), new Cell(6, 3), new Cell(6, 4), new Cell(6, 5));
        assertEquals(expected, asSet(piece.cells()));
    }

    @Test
    void rotatingReturnsANewPieceAndLeavesTheOriginalAlone() {
        Piece piece = Piece.spawn(TetrominoType.T, ORIGIN);
        piece.rotateClockwise();
        assertEquals(0, piece.rotation());
    }

    @Test
    void rotationOutsideZeroToThreeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Piece(TetrominoType.T, 4, ORIGIN));
    }
}