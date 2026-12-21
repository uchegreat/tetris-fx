package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ScoringTest {

    @ParameterizedTest
    @CsvSource({
            "0, 1, 0",
            "1, 1, 100",
            "2, 1, 300",
            "3, 1, 500",
            "4, 1, 800",
            "1, 2, 200",
            "4, 3, 2400"
    })
    void pointsDependOnLinesAndLevel(int lines, int level, int expectedPoints) {
        assertEquals(expectedPoints, Scoring.pointsFor(lines, level));
    }

    @Test
    void moreThanFourLinesIsImpossible() {
        assertThrows(IllegalArgumentException.class, () -> Scoring.pointsFor(5, 1));
    }

    @Test
    void levelMustBeAtLeastOne() {
        assertThrows(IllegalArgumentException.class, () -> Scoring.pointsFor(1, 0));
    }
}