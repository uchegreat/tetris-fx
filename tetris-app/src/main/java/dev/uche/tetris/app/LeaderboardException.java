package dev.uche.tetris.app;

/** Something went wrong talking to the leaderboard server (offline, bad reply, ...). */
public class LeaderboardException extends RuntimeException {

    public LeaderboardException(String message) {
        super(message);
    }

    public LeaderboardException(String message, Throwable cause) {
        super(message, cause);
    }
}
