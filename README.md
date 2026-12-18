# Tetris FX
![CI](https://github.com/uche-great/tetris-fx/actions/workflows/ci.yml/badge.svg)
A Tetris game written in Java, with a JavaFX desktop UI and (coming soon) an online leaderboard powered by Spring Boot.

I'm building this project to learn Java and Spring Boot, step by step, with tests for every feature.

## Tech stack

- Java 21
- Maven (multi-module build)
- JUnit 5 for testing
- JavaFX (UI, coming soon)
- Spring Boot leaderboard (separate repo, coming soon)

## Project structure

| Module | What it does |
|---|---|
| `tetris-core` | Pure game logic: board, pieces, movement, scoring. No UI code, so it is easy to test. |
| `tetris-app` | JavaFX user interface *(coming soon)* |

## Running the tests

Open the project in IntelliJ IDEA, then in the Maven panel run **tetris-fx → Lifecycle → test**.

## Roadmap

- [x] Game board with tests
- [ ] Tetris pieces and rotation
- [ ] Movement and collision
- [ ] Line clearing and scoring
- [ ] Game loop
- [ ] JavaFX UI
- [ ] Keyboard controls
- [ ] Spring Boot leaderboard
- [ ] Continuous integration (GitHub Actions)