package com.e613.fxge.engine.gameobject;

import com.e613.fxge.engine.event.KeyboardEventBroadcaster;
import com.e613.fxge.engine.event.MouseEventBroadcaster;
import javafx.scene.Group;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.paint.Color;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/**
 * A class representing a game level within the game engine. A level contains actors and defines the game environment.
 * This class implements both keyboard and mouse event dispatchers for actors.
 *
 * @see GameObject
 * @see KeyboardEventBroadcaster
 * @see MouseEventBroadcaster
 */
public abstract class Level extends GameObject
    implements KeyboardEventBroadcaster<Actor>, MouseEventBroadcaster<Actor>
{

    /**
     * The name of the level.
     */
    public final String name;

    /**
     * The Logger for the level.
     */
    protected final Logger logger;

    /**
     * Indicates whether the level is initialized.
     */
    protected boolean isInitialized;

    /**
     * All actors in the level.
     */
    protected final Set<Actor> actors = new HashSet<>();

    /**
     * All uninitialized actors in the level
     */
    protected final Set<Actor> uninitializedActors = new HashSet<>();

    private final SubScene scene;

    private final Group group = new Group();

    /**
     * Creates a new level with a specified name, preferred width, and preferred height.
     *
     * @param name           The name of the level.
     * @param preferredWidth The preferred width of the JavaFX scene.
     * @param preferredHeight The preferred height of the JavaFX scene.
     */
    public Level(String name, int preferredWidth, int preferredHeight) {
        super();
        this.name = name;
        this.scene = new SubScene(group, preferredWidth, preferredHeight, true, SceneAntialiasing.BALANCED);
        logger = LogManager.getLogger(name);
    }

    /**
     * Creates a new level with a specified name and default preferred width and height.
     *
     * @param name The name of the level.
     */
    public Level(String name) {
        this(name, 800, 600);
    }

    /**
     * Checks if the level is initialized.
     *
     * @return {@code true} if the level is initialized, otherwise {@code false}.
     */
    public boolean isInitialized() {
        return this.isInitialized;
    }


    private void initializeActor(Actor actor) {
        try {
            actor.beginPlay(engine);
        } catch (Exception exception) {
            logger.error("Failed to initialize actor " + actor, exception);
        }
    }

    /**
     * Adds an actor to the level.
     *
     * @param actor The actor to add.
     */
    public void addActor(Actor actor) {
        if (this.isRunning()) {
            actors.add(actor);
            initializeActor(actor);
        } else {
            uninitializedActors.add(actor);
        }
    }

    /**
     * Removes an actor from the level.
     *
     * @param actor The actor to remove.
     */
    void removeActor(Actor actor) {
        if (!actors.remove(actor)) {
            uninitializedActors.remove(actor);
        }
    }

    /**
     * Checks whether the level is running.
     *
     * @return {@code true} if the level is running, otherwise {@code false}.
     */
    protected boolean isRunning() {
        return engine != null && engine.getCurrentWorld() == this && engine.isRunning();
    }

    /**
     * Initializes the level and its actors.
     */
    @Override
    protected void beginPlay() {
        this.scene.requestFocus();
        if (isInitialized) {
            throw new RuntimeException("Level already initialized");
        }
        uninitializedActors.forEach(actor -> {
            actors.add(actor);
            initializeActor(actor);
        });
        uninitializedActors.clear();
    }

    /**
     * Stops gameplay for the level and stops its actors.
     */
    @Override
    public void stopPlay() {
        super.stopPlay();
        this.actors.forEach(Actor::stopPlay);
    }

    /**
     * Pauses gameplay for the level and pauses its actors.
     */
    @Override
    public void pausePlay() {
        actors.forEach(Actor::pausePlay);
    }

    /**
     * Resumes gameplay for the level and resumes its actors.
     */
    @Override
    public void continuePlay() {
        this.scene.requestFocus();
        actors.forEach(Actor::continuePlay);
        uninitializedActors.forEach(actor -> {
            actors.add(actor);
            initializeActor(actor);
        });
        uninitializedActors.clear();
    }

    /**
     * Performs game-specific game loop logic for the level and its actors.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    @Override
    protected final void tickGameObject(double deltaTime) {
        tickLevel(deltaTime);
        actors.forEach(actor -> actor.tick(deltaTime));
    }

    /**
     * Placeholder for level-specific game loop logic. Should be overridden in concrete Levels
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    protected abstract void tickLevel(double deltaTime);

    /**
     * Restarts the level. This one just act as a placeholder, can be overridden in concrete Levels
     */
    public void restart() {
    }

    /**
     * Gets the JavaFX group used for rendering the level.
     *
     * @return The JavaFX group associated with the level.
     */
    public Group group() {
        return group;
    }

    /**
     * Gets the JavaFX scene associated with the level.
     *
     * @return The JavaFX Scene representing the level.
     */
    public SubScene scene() {
        return scene;
    }

    /**
     * Retrieves the collection of actors that listen to keyboard events.
     *
     * @return A collection of actors registered as keyboard event listeners.
     */
    @Override
    public Collection<Actor> getKeyboardEventListeners() {
        return actors;
    }

    /**
     * Retrieves the collection of actors that listen to mouse events.
     *
     * @return A collection of actors registered as mouse event listeners.
     */
    @Override
    public Collection<Actor> getMouseEventListeners() {
        return actors;
    }

    /**
     * Sets the background color of the level scene.
     *
     * @param color The color to set as the background.
     */
    public void setBackGroundColor(Color color) {
        scene.setFill(color);
    }

    public Set<Actor> getActors(){
        return actors;
    }
}
