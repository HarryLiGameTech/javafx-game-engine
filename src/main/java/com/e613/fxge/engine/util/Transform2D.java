package com.e613.fxge.engine.util;

import javafx.geometry.Point2D;
import lombok.Getter;

@Getter
public class Transform2D {


    public Point2D location = new Point2D(0, 0);

    public Rotation rotation = new Rotation(0);

    public Transform2D(Point2D location, Rotation rotation) {
        this.location = location;
        this.rotation = rotation;
    }

    public Transform2D() {

    }

    public Transform2D(Point2D location) {
        this.location = location;
        this.rotation = new Rotation();
    }

    public void transform(Point2D location, Rotation rotation) {
        this.location = this.location.add(location);
        this.rotation = this.rotation.add(rotation);
    }

    public void rotate(Rotation rotator) {
        this.rotation = rotation.add(rotator);
    }

    public Transform2D copy() {
        return new Transform2D(location, rotation);
    }

    public double x() {
        return location.getX();
    }

    public double y() {
        return location.getY();
    }


    public void setX(double x) {
        location = new Point2D(x, location.getY());
    }

    public void setY(double y) {
        location = new Point2D(location.getX(), y);
    }

    public void setLocation(Point2D location) {
        this.location = location;
    }

    public void setRotation(Rotation rotation) {
        this.rotation = rotation;
    }

    public void move(Point2D vec) {
        this.location = this.location.add(vec);
    }
}
