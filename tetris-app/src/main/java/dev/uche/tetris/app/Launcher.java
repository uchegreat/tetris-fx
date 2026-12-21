package dev.uche.tetris.app;

import javafx.application.Application;

/** Starts the app. Kept separate from TetrisApp so IntelliJ can run it with a plain green arrow. */
public final class Launcher {

    public static void main(String[] args) {
        Application.launch(TetrisApp.class, args);
    }
}
