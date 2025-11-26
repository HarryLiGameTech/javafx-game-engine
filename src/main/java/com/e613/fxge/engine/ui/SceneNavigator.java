package com.e613.fxge.engine.ui;

import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class SceneNavigator {
    /**
     * Map to store scene instances associated with their names.
     */
    private final Map<String, Scene> scenes = new HashMap<>();

    /**
     * Deque to maintain a stack of scenes for navigation history.
     */
    private final Deque<Scene> stack = new ArrayDeque<>();

    /**
     * The primary stage of the JavaFX application.
     */
    private final Stage stage;

    /**
     * Constructs a Navigator with the specified stage.
     *
     * @param stage The primary stage of the JavaFX application.
     */
    public SceneNavigator(Stage stage) {
        this.stage = stage;
    }

    /**
     * Navigates to the scene with the specified name.
     *
     * @param name The name of the scene to navigate to.
     */
    public void navigate(String name) {
        Scene scene = scenes.get(name);
        stack.push(scene);
        var height = stage.getHeight();
        var width = stage.getWidth();
        stage.setScene(scene);
        stage.setHeight(height);
        stage.setWidth(width);
    }

    /**
     * Registers a scene with specified name.
     *
     * @param scene The scene to register.
     * @param name  The name associated with the scene.
     */
    public void register(Scene scene, String name) {
        scenes.put(name, scene);
    }

    /**
     * Navigates back to the previous scene in the history.
     */
    public void back() {
        stage.setScene(stack.pop());
    }
}