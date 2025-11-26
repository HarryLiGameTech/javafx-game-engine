package com.e613.fxge.engine.event;

import javafx.scene.input.KeyEvent;

/**
 * An interface for handling KeyEvents, providing default methods for onKeyPressed and onKeyReleased events.
 */
public interface KeyboardEventSubscriber {

    /**
     * Called when an unpressed key is pressed.
     *
     * @param keyEvent The KeyEvent object representing the key press event.
     */
    default void onKeyPressed(KeyEvent keyEvent) { }

    /**
     * Called when a pressed key is released.
     *
     * @param keyEvent The KeyEvent object representing the key release event.
     */
    default void onKeyReleased(KeyEvent keyEvent) { }
}
