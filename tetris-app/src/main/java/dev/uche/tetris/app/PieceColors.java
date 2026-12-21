package dev.uche.tetris.app;

import dev.uche.tetris.core.TetrominoType;

/** Which colour each piece is drawn in, as #RRGGBB hex strings. */
public final class PieceColors {

    public static final String LOCKED = "#7a8290"; // pieces that have landed

    private PieceColors() {
    }

    public static String hexFor(TetrominoType type) {
        return switch (type) {
            case I -> "#36c5f0";
            case O -> "#f2c94c";
            case T -> "#a259ff";
            case S -> "#2ecc71";
            case Z -> "#eb5757";
            case J -> "#2f80ed";
            case L -> "#f2994a";
        };
    }
}