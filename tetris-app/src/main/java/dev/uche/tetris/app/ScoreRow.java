package dev.uche.tetris.app;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** One line of the leaderboard, as the server sends it. Extra fields (like createdAt) are ignored. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ScoreRow(String playerName, int points) {
}