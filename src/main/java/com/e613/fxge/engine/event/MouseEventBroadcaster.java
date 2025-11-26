package com.e613.fxge.engine.event;

import javafx.scene.input.MouseEvent;

import java.util.Collection;

/**
 * An interface for dispatching MouseEvents to MouseEvent listeners.
 *
 * @param <T> The type of MouseEvent listeners managed by this dispatcher.
 */
public interface MouseEventBroadcaster<T extends MouseEventSubscriber> extends MouseEventSubscriber {

    /**
     * Retrieves a collection of registered MouseEvent listeners.
     *
     * @return A collection of MouseEvent listeners.
     */
    Collection<T> getMouseEventListeners();

    /**
     * Dispatch the events when the mouse is pressed down to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse press event.
     */
    @Override
    default void onMousePressed(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMousePressed(mouseEvent));
    }

    /**
     * Dispatch the events when the mouse is released to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse release event.
     */
    @Override
    default void onMouseReleased(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMouseReleased(mouseEvent));
    }

    /**
     * Dispatch the events when the mouse is moved to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse move event.
     */
    @Override
    default void onMouseMoved(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMouseMoved(mouseEvent));
    }

    /**
     * Dispatch the events when the mouse is pressed and moved at the same time to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse drag event.
     */
    @Override
    default void onMouseDragged(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMouseDragged(mouseEvent));
    }

    /**
     * Dispatch the events when the mouse is pressed and immediately released to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse click event.
     */
    @Override
    default void onMouseClicked(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMouseClicked(mouseEvent));
    }

    /**
     * Dispatch the events when the cursor enters any items to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse enter event.
     */
    @Override
    default void onMouseEnteredAnyItems(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMouseEnteredAnyItems(mouseEvent));
    }

    /**
     * Dispatch the events when the cursor leaves any items to all the relevant listeners
     *
     * @param mouseEvent The MouseEvent object representing the mouse exit event.
     */
    @Override
    default void onMouseExitedAnyItems(MouseEvent mouseEvent) {
        getMouseEventListeners().forEach(listener -> listener.onMouseExitedAnyItems(mouseEvent));
    }

}