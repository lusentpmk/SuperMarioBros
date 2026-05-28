package com.supermariobros;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final String GAME_TITLE = "Super Mario Bros - 2D Platformer";

    @Override
    public void start(Stage primaryStage) {
        Game game = new Game(WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setTitle(GAME_TITLE);
        primaryStage.setScene(game.getScene());
        primaryStage.setResizable(false);
        primaryStage.show();
        game.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}