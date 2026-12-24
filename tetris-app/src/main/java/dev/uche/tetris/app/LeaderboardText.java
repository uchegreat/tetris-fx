package dev.uche.tetris.app;

import java.util.List;

/** Turns leaderboard rows into the text shown in the side panel. */
public final class LeaderboardText {

    private LeaderboardText() {
    }

    public static String format(List<ScoreRow> rows) {
        if (rows.isEmpty()) {
            return "No scores yet";
        }
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < rows.size(); i++) {
            ScoreRow row = rows.get(i);
            text.append(i + 1).append(". ").append(row.playerName())
                    .append("  ").append(row.points()).append('\n');
        }
        return text.toString().trim();
    }
}
