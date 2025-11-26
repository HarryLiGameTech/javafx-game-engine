package com.e613.fxge.engine.gameobject;


import com.e613.fxge.engine.util.Collidable;
import com.e613.fxge.engine.util.Transform2D;
import com.e613.fxge.engine.util.Rotation;
import com.e613.fxge.engine.component.SceneComponent;
import javafx.geometry.Point2D;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Actor extends GameObject implements Collidable<Actor> {

    protected Logger logger = LogManager.getLogger("GameObject");

    protected Transform2D transform = new Transform2D();

    protected final Level level;

    protected Actor(Level level) {
        super();
        this.level = level;
        level.addActor(this);
    }

    protected abstract void tickActor(double deltaTime);

    @Override
    protected final void tickGameObject(double deltaTime) {
        tickActor(deltaTime);
        updateComponentsTransform();
    }


    public Transform2D getActorPosition() {
        return transform.copy();
    }

    public Rotation getActorRotation() {
        return transform.rotation;
    }

    public Point2D getActorLocation() {
        return transform.location;
    }

    private void updateComponentsTransform() {
        sceneComponents.forEach(sceneComponent -> {
            if (sceneComponent.isBindToParent()) {
                sceneComponent.setTransform(transform);
            }
        });
    }

    public void setActorPosition(Point2D location, Rotation rotation) {
        this.transform.setLocation(location);
        this.transform.setRotation(rotation);
        updateComponentsTransform();
    }

    public void setPos(Transform2D transform) {
        setActorPosition(transform.getLocation(), transform.getRotation());
    }

    public void setActorLocation(Point2D location) {
        setActorPosition(location, transform.getRotation());
    }

    public void setActorLocation(double x, double y) {
        setActorLocation(new Point2D(x, y));
    }

    public void setRotate(Rotation rotator) {
        setActorPosition(transform.getLocation(), rotator);
    }

    public void rotate(Rotation rotation) {
        this.transform.rotate(rotation);
        updateComponentsTransform();
    }

    @Override
    protected void beginPlay() throws Exception {
        sceneComponents.forEach(sceneComponent -> sceneComponent.setTransform(transform));
    }

    public void move(Point2D vec) {
        var dist = this.getActorRotation().applyTo(vec);
        this.transform.move(dist);
        updateComponentsTransform();
    }

    public void move(double xDistance, double yDistance) {
        this.move(new Point2D(xDistance, yDistance));
    }

    public void moveAbsolute(Point2D vec) {
        this.transform.move(vec);
        updateComponentsTransform();
    }

    public void kill() {
        this.sceneComponents.forEach(component -> {
            try {
                component.detach(level.scene());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        level.removeActor(this);
    }

    @Override
    public boolean checkCollision(Actor otherActor) {
        if (otherActor == this){
            return false;
        }

        var thisBounds = this.sceneComponents.stream().flatMap(SceneComponent::getBoundsStream).toList();
        var otherBounds = otherActor.sceneComponents.stream().flatMap(SceneComponent::getBoundsStream).toList();
        return thisBounds.stream().anyMatch(thisBound ->
            otherBounds.stream().anyMatch(thisBound::intersects)
        );
    }

    public void onCollide(Actor otherActor){

    };

}
