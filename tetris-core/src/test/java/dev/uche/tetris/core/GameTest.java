package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.Supplier;
import org.junit.jupiter.api.Test;

class GameTest {

    /** Hands out the given piece types in order, forever. */
    private static Supplier<TetrominoType> repeating(TetrominoType... types) {
        int[] index = {0};
        return () -> types[index[0]++ % types.length];
    }

    @Test
    void startsWithTheFirstPieceAtTheTop() {
        Game game = new Game(new Board(), repeating(TetrominoType.T, TetrominoType.O));
        assertEquals(TetrominoType.T, game.currentPiece().type());
        assertEquals(new Cell(0, 3), game.currentPiece().position());
        assertEquals(TetrominoType.O, game.nextType());
        assertEquals(0, game.score());
        assertEquals(1, game.level());
        assertFalse(game.isGameOver());
    }

    @Test
    void movingRightShiftsThePiece() {
        Game game = new Game(new Board(), repeating(TetrominoType.T));
        assertTrue(game.moveRight());
        assertEquals(new Cell(0, 4), game.currentPiece().position());
    }

    @Test
    void pieceStopsAtTheLeftWall() {
        Game game = new Game(new Board(), repeating(TetrominoType.O));
        for (int i = 0; i < 10; i++) {
            game.moveLeft();
        }
        assertEquals(new Cell(0, 0), game.currentPiece().position());
        assertFalse(game.moveLeft());
    }

    @Test
    void tickMovesThePieceDownOneRow() {
        Game game = new Game(new Board(), repeating(TetrominoType.T));
        game.tick();
        assertEquals(new Cell(1, 3), game.currentPiece().position());
    }

    @Test
    void hardDropLocksThePieceAndSpawnsTheNextOne() {
        Game game = new Game(new Board(), repeating(TetrominoType.O, TetrominoType.T));
        game.hardDrop();
        Board board = game.board();
        assertTrue(board.isFilled(19, 3));
        assertTrue(board.isFilled(19, 4));
        assertTrue(board.isFilled(18, 3));
        assertTrue(board.isFilled(18, 4));
        assertEquals(TetrominoType.T, game.currentPiece().type());
        assertEquals(new Cell(0, 3), game.currentPiece().position());
    }

    @Test
    void clearingALineScoresPoints() {
        // A board exactly 4 wide: one flat I piece fills a whole row
        Game game = new Game(new Board(4, 6), repeating(TetrominoType.I));
        game.hardDrop();
        assertEquals(1, game.linesCleared());
        assertEquals(100, game.score());
        assertFalse(game.board().isFilled(5, 0));
    }

    @Test
    void gameEndsWhenTheNextPieceHasNoRoom() {
        Game game = new Game(new Board(4, 2), repeating(TetrominoType.O));
        game.hardDrop(); // fills the only space, so the next O cannot appear
        assertTrue(game.isGameOver());
        assertFalse(game.moveLeft()); // nothing moves after game over
    }

    @Test
    void rotateTurnsThePiece() {
        Game game = new Game(new Board(), repeating(TetrominoType.T));
        assertTrue(game.rotate());
        assertEquals(1, game.currentPiece().rotation());
    }

    @Test
    void rotateNudgesThePieceAwayFromTheWall() {
        Game game = new Game(new Board(), repeating(TetrominoType.T));
        game.rotate(); // T standing upright: 2 columns wide
        for (int i = 0; i < 10; i++) {
            game.moveRight(); // push it against the right wall
        }
        assertEquals(new Cell(0, 8), game.currentPiece().position());

        assertTrue(game.rotate()); // flat again: 3 wide, so it must shift left one column
        assertEquals(new Cell(0, 7), game.currentPiece().position());
        assertEquals(2, game.currentPiece().rotation());
    }

    @Test
    void levelGoesUpEveryTenLines() {
        Game game = new Game(new Board(4, 20), repeating(TetrominoType.I));
        for (int i = 0; i < 10; i++) {
            game.hardDrop(); // each drop clears one line
        }
        assertEquals(10, game.linesCleared());
        assertEquals(2, game.level());
        assertEquals(1000, game.score()); // 10 lines x 100 points at level 1
    }
}
