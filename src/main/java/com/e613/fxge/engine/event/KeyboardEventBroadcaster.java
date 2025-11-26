package com.e613.fxge.engine.event;

import javafx.scene.input.KeyEvent;

import java.util.Collection;

/**
 * An interface for dispatching keyboard events to KeyEvent listeners.
 *
 * @param <T> The type of KeyEvent listeners managed by this dispatcher.
 */
public interface KeyboardEventBroadcaster<T extends KeyboardEventSubscriber> extends KeyboardEventSubscriber {

    /**
     * Retrieves a collection of registered KeyEvent listeners.
     *
     * @return KeyEvent listeners.
     */
    Collection<T> getKeyboardEventListeners();

    /**
     * TODO: Documentation
     *
     * @param keyEvent The KeyEvent object representing the key press event.
     */
    @Override
    default void onKeyPressed(KeyEvent keyEvent) {
        getKeyboardEventListeners().forEach(listener -> listener.onKeyPressed(keyEvent));
    }

    /**
     * TODO: Documentation
     *
     * @param keyEvent The KeyEvent object representing the key release event.
     */
    @Override
    default void onKeyReleased(KeyEvent keyEvent) {
        getKeyboardEventListeners().forEach(listener -> listener.onKeyReleased(keyEvent));
    }
}
