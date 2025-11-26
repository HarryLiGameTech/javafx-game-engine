package com.e613.fxge.engine.gameobject;

import com.e613.fxge.engine.util.Rotation;
import javafx.geometry.Point2D;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * An actor that is allowed to move totally freely, but cannot interact with anything inside the Level.
 */
public class Spectator extends Actor {

    /**
     * Logger for the Spectator.
     */
    protected Logger logger = LogManager.getLogger(getClass());

    /**
     * The moving velocity and rotation velocity of the Spectator.
     */
    protected Point2D velocity = new Point2D(0, 0);

    protected Rotation rotationVelocity = new Rotation(0);

    /**
     * Creates a Spectator within the specified game level.
     *
     * @param world The game level to which the actor is added.
     */
    protected Spectator(Level world) {
        super(world);
    }

    /**
     * Updates the position of the Spectator based on its velocity and the time elapsed since the last frame.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    @Override
    protected void tickActor(double deltaTime) {
        transform.setLocation(transform.getLocation().add(velocity.multiply(deltaTime)));
        transform.rotate(rotationVelocity.multiply(deltaTime));
    }
}
