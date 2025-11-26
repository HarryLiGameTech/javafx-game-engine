package com.e613.fxge.engine.util;

import javafx.geometry.Point2D;
import javafx.scene.transform.Rotate;

public class Rotation {

    private double angle = 0;


    public Rotation() {

    }

    public Rotation(double angle){
        this.angle = angle;
    }

    public Rotation(Rotation rotation) {
        this.angle = rotation.angle;
    }

    public Rotation add(Rotation rotation) {
        return new Rotation(this.angle + rotation.angle);
    }

    public Rotation multiply(double scalar) {
        return new Rotation(angle * scalar);
    }

    public Point2D applyTo(Point2D vector) {
        RotationMatrix rm = new RotationMatrix(this.angle);
        double resultX = vector.getX()*rm.getSingleValue(0,0) + vector.getY()*rm.getSingleValue(0,1);
        double resultY = vector.getX()*rm.getSingleValue(1,0) + vector.getY()*rm.getSingleValue(1,1);
        return new Point2D(resultX,resultY);
    }
}
