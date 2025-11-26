package com.e613.fxge.engine;

import com.e613.fxge.engine.gameobject.Level;
import com.e613.fxge.engine.util.FrameRateCounter;
import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Engine {

    private boolean isRunning = false;

    private final Logger logger = LogManager.getLogger("GameEngine");

    private Level currentLevel;

    private long lastTickTime = 0;

    private final FrameRateCounter frameRateCounter = new FrameRateCounter();

    private final Map<KeyCode, List<KeyListener>> keyEventListeners = new HashMap<>();

    private boolean isResuming = false;

    private final AnimationTimer timer = new AnimationTimer() {
        @Override
        public void handle(long now) {
            if (lastTickTime != 0 && now != lastTickTime) {
                var deltaTime = (now - lastTickTime) / 1000_000_000.0;
                if (isResuming){
                    deltaTime = 0;
                    isResuming = false;
                }
                frameRateCounter.tick(deltaTime);
                currentLevel.tick(deltaTime);
            }
            lastTickTime = now;
        }
    };

    public interface KeyListener {
        void onKeyPressed();
    }

    public Engine() {
    }

    public boolean isRunning() {
        return isRunning;
    }

    private void initializeLevel() {
        try {
            // stage.setScene(currentLevel.scene());
            currentLevel.beginPlay(this);
            registerKeyBoardEvents();
            registerMouseEvent();
        } catch (Exception exception) {
            logger.error("Failed to initialize level " + currentLevel, exception);
        }
    }

    public void loadLevel(Level level) {
        this.currentLevel = level;
        if (isRunning && !level.isInitialized()) {
            initializeLevel();
        }
    }

    public void setOnKeyPressed(KeyCode key, KeyListener listener) {
        keyEventListeners.computeIfAbsent(key, k -> new ArrayList<>()).add(listener);
    }

    public void clearOnKeyPressed(KeyCode key) {
        keyEventListeners.remove(key);
    }

    private void registerKeyBoardEvents() {
        // Keyboard event registration here
        currentLevel.scene().setOnKeyPressed(event -> {
            currentLevel.onKeyPressed(event);
            keyEventListeners.getOrDefault(event.getCode(), List.of()).forEach(KeyListener::onKeyPressed);
        });
        currentLevel.scene().setOnKeyReleased(event -> currentLevel.onKeyReleased(event));
    }

    private void registerMouseEvent() {
        // Mouse event registration here
        currentLevel.scene().setOnMouseMoved(event -> currentLevel.onMouseMoved(event));
        currentLevel.scene().setOnMouseDragged(event -> currentLevel.onMouseDragged(event));
        currentLevel.scene().setOnMousePressed(event -> currentLevel.onMousePressed(event));
        currentLevel.scene().setOnMouseReleased(event -> currentLevel.onMouseReleased(event));
        currentLevel.scene().setOnMouseEntered(event -> currentLevel.onMouseEnteredAnyItems(event));
        currentLevel.scene().setOnMouseExited(event -> currentLevel.onMouseExitedAnyItems(event));
    }

    public void startPlay() {
        if (currentLevel != null) {
            initializeLevel();
        } else {
            logger.error("No world loaded");
        }
        timer.start();
        isRunning = true;
    }

    public void continuePlay() {
        timer.start();
        this.currentLevel.scene().requestFocus();
        isRunning = true;
    }

    public void pausePlay() {
        timer.stop();
        isRunning = false;
        isResuming = true;
    }

    public void stopPlay() {
        timer.stop();
        isRunning = false;
        this.currentLevel.stopPlay();
        this.currentLevel = null;
        this.lastTickTime = 0;
    }

    public void restart() {
        currentLevel.continuePlay();
        currentLevel.restart();
    }

    public Level getCurrentWorld() {
        return currentLevel;
    }
}
