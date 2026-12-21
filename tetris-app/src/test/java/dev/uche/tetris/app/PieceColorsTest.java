package dev.uche.tetris.app;

import static org.junit.jupiter.api.Assertions.*;

import dev.uche.tetris.core.TetrominoType;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class PieceColorsTest {

    @ParameterizedTest
    @EnumSource(TetrominoType.class)
    void everyPieceHasAValidHexColour(TetrominoType type) {
        assertTrue(PieceColors.hexFor(type).matches("#[0-9a-f]{6}"));
    }

    @Test
    void everyPieceHasADifferentColour() {
        Set<String> colours = new HashSet<>();
        for (TetrominoType type : TetrominoType.values()) {
            colours.add(PieceColors.hexFor(type));
        }
        assertEquals(TetrominoType.values().length, colours.size());
    }
}
