# Tetris FX

![CI](https://github.com/uchegreat/tetris-fx/actions/workflows/ci.yml/badge.svg)

A Tetris game written in **Java 21** and **JavaFX**, with an online top-10 leaderboard served by a separate **Spring Boot** API: [tetris-leaderboard](https://github.com/uchegreat/tetris-leaderboard).

API: [tetris-leaderboard](https://github.com/uchegreat/tetris-leaderboard).

https://github.com/user-attachments/assets/35b325e1-d965-4870-b5fc-c8452c6ef430

## Features

- All 7 tetrominoes, with rotation and wall kicks
- Line clearing, scoring (100 / 300 / 500 / 800 × level) and levels that speed up every 10 lines
- Next-piece preview
- Online top-10 leaderboard; the game still works if the server is offline
- 100+ unit tests, run automatically on every push with GitHub Actions

## Controls

| Key | Action |
|---|---|
| ← → | Move |
| ↑ | Rotate |
| ↓ | Soft drop |
| Space | Hard drop |
| Enter | Restart after game over |

## Architecture

| Module | Responsibility |
|---|---|
| `tetris-core` | Pure game logic: board, pieces, collision, line clearing, scoring, game loop. No UI code, fully unit tested. |
| `tetris-app` | JavaFX window, keyboard input, rendering, and an HTTP client for the leaderboard. |

Design decisions:

- **Logic separated from UI:** every game rule is tested without opening a window.
- **Immutable pieces:** moving or rotating returns a new `Piece`, so a move is "try it, keep it only if it fits".
- **Dependency injection for randomness:** `Game` takes a `Supplier<TetrominoType>`, so tests use fixed piece sequences.
- **Non-blocking network calls:** leaderboard requests run on background threads, so the game never freezes.

## Running

Requires JDK 21.

```bash
./mvnw test                          # run all tests (Windows: mvnw.cmd test)
./mvnw install -DskipTests           # build
./mvnw -pl tetris-app javafx:run     # play
```

Or open the project in IntelliJ IDEA and run `dev.uche.tetris.app.Launcher`.

To see the leaderboard, start [tetris-leaderboard](https://github.com/uchegreat/tetris-leaderboard) first (it runs on `http://localhost:8080`).

## What I learned

Java fundamentals (records, enums, generics, lambdas, streams, checked vs unchecked exceptions), test-driven development with JUnit 5, multi-module Maven builds, JavaFX rendering and event handling, HTTP clients and JSON, background threads, and CI with GitHub Actions.
