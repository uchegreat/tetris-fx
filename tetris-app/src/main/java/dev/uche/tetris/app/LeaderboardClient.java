package dev.uche.tetris.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

/** Talks to the Spring Boot leaderboard over HTTP. Knows nothing about JavaFX. */
public final class LeaderboardClient {

    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3))
            .build();
    private final ObjectMapper json = new ObjectMapper();
    private final URI baseUri;

    public LeaderboardClient(String baseUrl) {
        this.baseUri = URI.create(baseUrl);
    }

    /** Sends a finished game's score to the server. */
    public void submit(String playerName, int points) {
        try {
            String body = json.writeValueAsString(new ScoreSubmission(playerName, points));
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("/api/scores"))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();
            send(request, 201);
        } catch (IOException e) {
            throw new LeaderboardException("Could not send the score", e);
        }
    }

    /** Fetches the 10 best scores, highest first. */
    public List<ScoreRow> top10() {
        try {
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("/api/scores/top"))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();
            String body = send(request, 200);
            return List.of(json.readValue(body, ScoreRow[].class));
        } catch (IOException e) {
            throw new LeaderboardException("Could not read the leaderboard", e);
        }
    }

    private String send(HttpRequest request, int expectedStatus) throws IOException {
        try {
            HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != expectedStatus) {
                throw new LeaderboardException(
                        "Expected HTTP " + expectedStatus + " but got " + response.statusCode());
            }
            return response.body();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // keep the "please stop" signal for whoever called us
            throw new LeaderboardException("Interrupted while talking to the leaderboard", e);
        }
    }

    /** The JSON body we POST: {"playerName": "...", "points": 123} */
    record ScoreSubmission(String playerName, int points) {
    }
}