package com.e613.fxge.engine.controller;

import com.e613.fxge.engine.Engine;
import com.e613.fxge.level.FXLevel;

import com.e613.fxge.engine.ui.SceneNavigator;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.util.Date;


public class GameplayModel {
    private final Engine engine;
    public final SceneNavigator sceneNavigator;

    private Scene scene;

    @Setter
    private Runnable onGameBegin = null;

    @Setter
    private Runnable onPause = null;

    private boolean isGameOver = false;

    @Getter
    private int finalScore = 0;

    private String currentLevel;

    @Setter
    private String username = "user";

    @Setter
    private Color skyBoxColor = Color.rgb(173, 211, 230);

    private FXLevel.GameOverEvent onGameOverHandle = null;


    public GameplayModel(Engine engine, SceneNavigator sceneNavigator) {
        this.engine = engine;
        this.sceneNavigator = sceneNavigator;
        engine.setOnKeyPressed(KeyCode.ESCAPE, () -> {
            if (!isGameOver) {
                this.pauseGame();
                this.onPause.run();
            }
        });
    }


    public void setGamePlayScene(Scene scene) {
        this.scene = scene;
    }


    public void startGame(File levelFile) {
        FXLevel gameLevel = new FXLevel(1260, 600, "myLevel");
        currentLevel = "customLevel";
        this.startGame(gameLevel);
    }


    public void startGame(String levelName) {
        FXLevel gameLevel = new FXLevel(1260, 600, levelName);
        gameLevel.setPlayerName(username);
        currentLevel = levelName;
        gameLevel.setOnGameOver((String userName, Date date, int score) -> {
            this.isGameOver = true;
            finalScore = score;
            if (onGameOverHandle != null) {
                onGameOverHandle.onGameOver(userName, date, score);
            }
        });
        this.startGame(gameLevel);
    }


    public void startGame(FXLevel level){

        if (scene == null) {
            throw new IllegalStateException("Pause menu not set");
        }

        ((Pane) scene.getRoot()).getChildren().add(level.scene());
        level.scene().toBack();
        level.scene().heightProperty().bind(scene.heightProperty());
        level.scene().widthProperty().bind(scene.widthProperty());
        engine.loadLevel(level);
        engine.startPlay();
        level.scene().setFill(skyBoxColor);

        isGameOver = false;

        sceneNavigator.navigate("Gameplay");
    }


    public void setOnGameOver(FXLevel.GameOverEvent onGameOverHandle){
        this.onGameOverHandle = onGameOverHandle;
    }


    public void pauseGame() {
        engine.pausePlay();
    }


    public void resumeGame() {
        engine.continuePlay();
    }


    public void restartGame(){
        isGameOver = false;
        engine.restart();
    }


    public void stopGame() {
        ((Pane) scene.getRoot()).getChildren().remove(engine.getCurrentWorld().scene());
        engine.stopPlay();
    }
}