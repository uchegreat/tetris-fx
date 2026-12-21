package dev.uche.tetris.core;

/** Points awarded for clearing lines. Higher levels multiply the score. */
public final class Scoring {

    private Scoring() {
        // Only static methods here, so nobody needs to create a Scoring object
    }

    public static int pointsFor(int linesCleared, int level) {
        if (level < 1) {
            throw new IllegalArgumentException("level must be 1 or more, got " + level);
        }
        int base = switch (linesCleared) {
            case 0 -> 0;
            case 1 -> 100;
            case 2 -> 300;
            case 3 -> 500;
            case 4 -> 800; // a "Tetris"
            default -> throw new IllegalArgumentException(
                    "linesCleared must be 0-4, got " + linesCleared);
        };
        return base * level;
    }
}