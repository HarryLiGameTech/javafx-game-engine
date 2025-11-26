package com.e613.fxge.engine.gameobject;

import com.e613.fxge.engine.Engine;
import com.e613.fxge.engine.component.SceneComponent;
import com.e613.fxge.engine.event.KeyboardEventSubscriber;
import com.e613.fxge.engine.event.MouseEventSubscriber;
import javafx.scene.Node;


import java.util.HashSet;
import java.util.Set;

/**
 * An abstract class for game objects that can be placed in the game world.
 * Game objects may contain components that define their behavior and appearance.
 */
public abstract class GameObject implements KeyboardEventSubscriber, MouseEventSubscriber {

    /**
     * The game engine that the object belongs.
     */
    protected Engine engine = null;

    /**
     * Collection of SceneComponents.
     */
    protected final Set<SceneComponent<?>> sceneComponents = new HashSet<>();

    /**
     * Uninitialized SceneComponents.
     */
    private final Set<SceneComponent<?>> uninitializedSceneComponents = new HashSet<>();

    private void initSceneComponent(SceneComponent<?> component)  {
        try {
            // Attach the SceneComponent to the current game world's scene.
            component.attach(engine.getCurrentWorld().scene());
        } catch (Exception exception) {
            throw new RuntimeException("Failed to attach SceneComponent " + component, exception);
        }
    }

    /**
     * Initializes the game object for gameplay.
     *
     * @param engine The game engine that the object is associated.
     * @throws Exception If initialization fails.
     */
    public final void beginPlay(Engine engine) throws Exception {
        if (this.engine == null) {
            this.engine = engine;
            beginPlay(); // Perform object-specific init operation, i.e. the abstract one

            // Initialize and attach uninitialized SceneComponents.
            uninitializedSceneComponents.forEach(component -> {
                try {
                    initSceneComponent(component);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                sceneComponents.add(component);
            });
            uninitializedSceneComponents.clear();
        } else {
            throw new Exception("GameObject already initialized");
        }
    }

    /**
     * Placeholder for object-specific init logic.
     *
     * @throws Exception If initialization fails.
     */
    protected abstract void beginPlay() throws Exception;

    /**
     * Pauses the gameplay for this object, can be overridden to implement object-specific behavior
     */
    public void pausePlay() { }

    /**
     * Resumes gameplay for this object, can be overridden to implement object-specific behavior
     */
    public void continuePlay() { }

    /**
     * Stops gameplay for this object and detach everything under it
     */
    public void stopPlay() {
        this.sceneComponents.forEach(component -> {
            try {
                component.detach(engine.getCurrentWorld().scene());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    /**
     * Performs object-specific game loop logic, shall be overridden to implement object-specific behavior
     *
     * @param deltaTime The time elapsed from the last frame.
     */
    protected abstract void tickGameObject(double deltaTime);

    /**
     * Called every frame to update game objects.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public final void tick(double deltaTime) {
        tickGameObject(deltaTime);
    }

    /**
     * Adds a SceneComponent to the game object.
     *
     * @param component The SceneComponent to add.
     */
    public <T extends Node> void addSceneComponent(SceneComponent<T> component) {
        if (engine == null) {
            uninitializedSceneComponents.add(component);
        } else {
            sceneComponents.add(component);
            initSceneComponent(component);
        }
    }
}
