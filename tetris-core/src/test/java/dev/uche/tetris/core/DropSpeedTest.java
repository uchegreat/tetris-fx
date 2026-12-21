package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DropSpeedTest {

    @ParameterizedTest
    @CsvSource({"1, 800", "2, 730", "5, 520", "11, 100", "20, 100"})
    void piecesFallFasterAtHigherLevelsButNeverFasterThan100ms(int level, long expectedMillis) {
        assertEquals(expectedMillis, Game.dropIntervalMillisForLevel(level));
    }

    @Test
    void newGameUsesLevelOneSpeed() {
        assertEquals(800, new Game().dropIntervalMillis());
    }
}