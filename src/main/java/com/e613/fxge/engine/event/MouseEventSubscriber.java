package com.e613.fxge.engine.event;

import javafx.scene.input.MouseEvent;

/**
 * An interface for handling various mouse events, providing default methods for common mouse event types.
 * Concrete classes may override the methods below to specifically respond to different mouse events.
 */
public interface MouseEventSubscriber {

    /**
     * Called when the mouse button is pressed.
     *
     * @param mouseEvent The MouseEvent object representing the mouse press event.
     */
    default void onMousePressed(MouseEvent mouseEvent) { }

    /**
     * Called when the mouse button is released.
     *
     * @param mouseEvent The MouseEvent object representing the mouse release event.
     */
    default void onMouseReleased(MouseEvent mouseEvent) { }

    /**
     * Called when the mouse is moved.
     *
     * @param mouseEvent The MouseEvent object representing the mouse move event.
     */
    default void onMouseMoved(MouseEvent mouseEvent) { }

    /**
     * Called when the mouse is dragged (moved with a button pressed).
     *
     * @param mouseEvent The MouseEvent object representing the mouse drag event.
     */
    default void onMouseDragged(MouseEvent mouseEvent) { }

    /**
     * Called when the mouse button is clicked.
     *
     * @param mouseEvent The MouseEvent object representing the mouse click event.
     */
    default void onMouseClicked(MouseEvent mouseEvent) { }

    /**
     * Called when the mouse enters a region or component.
     *
     * @param mouseEvent The MouseEvent object representing the mouse enter event.
     */
    default void onMouseEnteredAnyItems(MouseEvent mouseEvent) { }

    /**
     * Called when the mouse exits a region or component.
     *
     * @param mouseEvent The MouseEvent object representing the mouse exit event.
     */
    default void onMouseExitedAnyItems(MouseEvent mouseEvent) { }

}
