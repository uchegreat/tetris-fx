package dev.uche.tetris.app;

import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LeaderboardClientTest {

    private HttpServer server;
    private LeaderboardClient client;
    private final AtomicReference<String> receivedBody = new AtomicReference<>();

    @BeforeEach
    void startFakeServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0); // port 0 = any free port

        server.createContext("/api/scores/top", exchange -> {
            byte[] reply = """
                    [{"playerName":"Ben","points":1500,"createdAt":"2026-12-24T10:00:00Z"},
                     {"playerName":"Ada","points":300,"createdAt":"2026-12-24T10:05:00Z"}]
                    """.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length);
            exchange.getResponseBody().write(reply);
            exchange.close();
        });

        server.createContext("/api/scores", exchange -> {
            receivedBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            exchange.sendResponseHeaders(201, -1); // -1 = no body
            exchange.close();
        });

        server.start();
        client = new LeaderboardClient("http://127.0.0.1:" + server.getAddress().getPort());
    }

    @AfterEach
    void stopFakeServer() {
        server.stop(0);
    }

    @Test
    void top10ReadsTheServerReply() {
        assertEquals(List.of(new ScoreRow("Ben", 1500), new ScoreRow("Ada", 300)), client.top10());
    }

    @Test
    void submitSendsNameAndPointsAsJson() {
        client.submit("Uche", 1200);
        assertEquals("{\"playerName\":\"Uche\",\"points\":1200}", receivedBody.get());
    }

    @Test
    void offlineServerGivesALeaderboardException() {
        server.stop(0);
        assertThrows(LeaderboardException.class, client::top10);
    }
}
