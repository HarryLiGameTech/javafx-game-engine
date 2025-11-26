package com.e613.fxge.engine.component;

import com.e613.fxge.engine.gameobject.GameObject;
import com.e613.fxge.engine.util.Rotation;
import com.e613.fxge.engine.util.Transform2D;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.SubScene;


import javafx.scene.shape.Shape;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * The abstract base class for components within a scene.
 *
 * @param <T> The type of JavaFX Node associated with this SceneComponent.
 *
 * @see Attachable
 * @see Node
 * @see GameObject
 * @see SubScene
 * @see Transform2D
 * @see Rotation
 */
public abstract class SceneComponent<T extends Node> implements Attachable<SubScene> {

    /**
     * The position of the SceneComponent.
     */
    private final Transform2D pos = new Transform2D();

    /**
     * The JavaFX Node associated with this SceneComponent.
     */
    protected final T node;

    /**
     * The GameObject owning this component.
     */
    protected final GameObject owningObject;

    /**
     * Indicates whether this component is bound to its parent.
     */
    protected boolean bindToParent = true;

    /**
     * Creates a new SceneComponent with the specified JavaFX Node and parent GameObject.
     *
     * @param node    The JavaFX Node representing the visual component.
     * @param owningObject  The parent GameObject that contains this SceneComponent.
     */
    protected SceneComponent(T node, GameObject owningObject) {
        this.node = node;
        this.owningObject = owningObject;
        owningObject.addSceneComponent(this);
    }

    /**
     * Checks if this component is bound to its parent.
     *
     * @return {@code true} if the component is bound to its parent, otherwise {@code false}.
     */
    public boolean isBindToParent() {
        return bindToParent;
    }

    /**
     * Attaches this SceneComponent to a specific scene.
     *
     * @param scene The JavaFX Scene that the component is attached.
     */
    @Override
    public void attach(SubScene scene) throws Exception {
        if (scene.getRoot() instanceof Group group) {
            group.getChildren().add(node); // Renders!
        } else {
            throw new Exception("SceneRoot is not a Group");
        }
    }

    /**
     * Detaches this SceneComponent from a specific scene.
     *
     * @param scene The JavaFX Scene that the component is detached.
     */
    @Override
    public void detach(SubScene scene) throws Exception {
        if (scene.getRoot() instanceof Group group) {
            group.getChildren().remove(node);
        } else {
            throw new Exception("SceneRoot is not a Group");
        }
    }

    /**
     * Gets a copy of the position of this SceneComponent.
     *
     * @return A copy of the position.
     */
    public Transform2D getTransform() {
        return pos.copy();
    }

    /**
     * Gets the JavaFX Node associated with this SceneComponent.
     *
     * @return The JavaFX Node representing the visual component.
     */
    public T getNode() {
        return node;
    }

    /**
     * convert coordinate system of javafx into standard convention
     *
     * @param nodeX coordinate x
     * @param nodeY coordinate y
     */
    private void setNodeTranslate(double nodeX, double nodeY) {
        node.setTranslateX(nodeX);
        node.setTranslateY(nodeY);
    }


    private void setNodeRotation(Rotation rotation) {
        // TODO
//        var rotate = rotation.toAxisAngle();
//        node.setRotationAxis(rotate.getAxis());
//        node.setRotate(rotate.getAngle());
    }

    /**
     * Set the location and rotation of this SceneComponent using a Pos object.
     *
     * @param transform The new location and rotation to set.
     */
    public void setTransform(Transform2D transform) {
        this.pos.setLocation(transform.getLocation());
        setNodeTranslate(this.pos.x(), this.pos.y());
        this.pos.setRotation(transform.getRotation());
        setNodeRotation(this.pos.rotation);
    }

    /**
     * Set the location of this SceneComponent.
     *
     * @param location The new location to set.
     */
    public void setLocation(Point2D location) {
        this.pos.setLocation(location);
        setNodeTranslate(location.getX(), location.getY());
    }

    /**
     * Set the rotation of this SceneComponent.
     *
     * @param rotation The new rotation to set.
     */
    public void setRotation(Rotation rotation) {
        this.pos.setRotation(rotation);
        setNodeRotation(this.pos.rotation);
    }

    public Optional<Bounds> getBounds(){
        return switch (node) {
            case Shape shape -> Optional.of(shape.getBoundsInParent());
            default -> Optional.empty();
        };
    }

    public Stream<Bounds> getBoundsStream(){
        return this.getBounds().stream();
    }
}
