package dev.uche.tetris.core;

import java.util.Random;
import java.util.function.Supplier;

/**
 * One game of Tetris: the board, the falling piece, the next piece and the score.
 * It knows nothing about screens or keyboards. The UI calls these methods and redraws.
 */
public final class Game {

    private final Board board;
    private final Supplier<TetrominoType> pieceSource;
    private final Cell spawnPosition;

    private Piece current;
    private TetrominoType next;
    private int score;
    private int linesCleared;
    private boolean gameOver;

    public Game(Board board, Supplier<TetrominoType> pieceSource) {
        this.board = board;
        this.pieceSource = pieceSource;
        this.spawnPosition = new Cell(0, (board.width() - 4) / 2);
        this.next = pieceSource.get();
        spawnNext();
    }

    /** A normal game: 10x20 board, random pieces. */
    public Game() {
        this(new Board(), randomPieces(new Random()));
    }

    public static Supplier<TetrominoType> randomPieces(Random random) {
        TetrominoType[] types = TetrominoType.values();
        return () -> types[random.nextInt(types.length)];
    }

    // ---- Player actions. Each returns true if the piece actually moved. ----

    public boolean moveLeft() {
        return tryReplace(current.moveBy(0, -1));
    }

    public boolean moveRight() {
        return tryReplace(current.moveBy(0, 1));
    }

    /** Rotates clockwise. If that hits a wall or block, tries nudging one column left or right. */
    public boolean rotate() {
        Piece rotated = current.rotateClockwise();
        for (int shift : new int[] {0, -1, 1}) {
            if (tryReplace(rotated.moveBy(0, shift))) {
                return true;
            }
        }
        return false;
    }

    /** Drops the piece straight to the bottom and locks it. */
    public void hardDrop() {
        if (gameOver) {
            return;
        }
        while (tryReplace(current.moveBy(1, 0))) {
            // keep falling until it can't
        }
        lockAndContinue();
    }

    /** Called by the timer: moves the piece down one row, or locks it if it has landed. */
    public void tick() {
        if (gameOver) {
            return;
        }
        if (!tryReplace(current.moveBy(1, 0))) {
            lockAndContinue();
        }
    }

    // ---- Read-only views for the UI and tests ----

    public Board board() { return board; }
    public Piece currentPiece() { return current; }
    public TetrominoType nextType() { return next; }
    public int score() { return score; }
    public int linesCleared() { return linesCleared; }
    public int level() { return 1 + linesCleared / 10; }
    public boolean isGameOver() { return gameOver; }

    /** How long the piece waits before falling one row. Faster at higher levels. */
    public long dropIntervalMillis() {
        return dropIntervalMillisForLevel(level());
    }

    public static long dropIntervalMillisForLevel(int level) {
        return Math.max(100, 800 - (level - 1) * 70L);
    }

    // ---- Internals ----

    private boolean tryReplace(Piece candidate) {
        if (gameOver || !board.canPlace(candidate)) {
            return false;
        }
        current = candidate;
        return true;
    }

    private void lockAndContinue() {
        board.lock(current);
        int cleared = board.clearFullRows();
        score += Scoring.pointsFor(cleared, level());
        linesCleared += cleared;
        spawnNext();
    }

    private void spawnNext() {
        current = Piece.spawn(next, spawnPosition);
        next = pieceSource.get();
        if (!board.canPlace(current)) {
            gameOver = true;
        }
    }
}