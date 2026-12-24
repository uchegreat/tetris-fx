package dev.uche.tetris.app;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaderboardTextTest {

    @Test
    void emptyLeaderboardSaysSo() {
        assertEquals("No scores yet", LeaderboardText.format(List.of()));
    }

    @Test
    void rowsAreNumberedFromOne() {
        String text = LeaderboardText.format(List.of(new ScoreRow("Ben", 1500), new ScoreRow("Ada", 300)));
        assertEquals("1. Ben  1500\n2. Ada  300", text);
    }
}
