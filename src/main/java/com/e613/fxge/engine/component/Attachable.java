package com.e613.fxge.engine.component;

/**
 * An interface representing an object that can be attached to or detached from a parent.
 *
 * @param <T> The type of object to which this can be attached or detached.
 */
public interface Attachable<T> {

    /**
     * Attaches this object to the specified parent.
     *
     * @param parent The parent object that this will be attached to.
     * @throws Exception if the attachment process fails.
     */
    void attach(T parent) throws Exception;

    /**
     * Detaches this object from the specified parent.
     *
     * @param parent The parent object that this will be detached from.
     * @throws Exception if the detachment process fails.
     */
    void detach(T parent) throws Exception;
}