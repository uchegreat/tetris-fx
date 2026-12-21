package dev.uche.tetris.core;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class TetrominoTypeTest {

    @Test
    void thereAreSevenPieces() {
        assertEquals(7, TetrominoType.values().length);
    }

    @ParameterizedTest
    @EnumSource(TetrominoType.class)
    void everyPieceHasFourDifferentCells(TetrominoType type) {
        assertEquals(4, type.cells().size());
        assertEquals(4, Set.copyOf(type.cells()).size()); // no duplicates
    }

    @ParameterizedTest
    @EnumSource(TetrominoType.class)
    void pieceShapesCannotBeChanged(TetrominoType type) {
        assertThrows(UnsupportedOperationException.class,
                () -> type.cells().add(new Cell(5, 5)));
    }
}