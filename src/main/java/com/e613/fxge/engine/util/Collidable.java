package com.e613.fxge.engine.util;

import javafx.geometry.Point2D;

import java.util.function.Consumer;

public interface Collidable<T extends Collidable<T>> {
    boolean checkCollision(T other);

    default Point2D calcPostCollision(T other, Point2D lower, Point2D upper, Consumer<Point2D> updateLocation, Point2D lastVelocity) {
        // Base case, lower and upper is close enough, within a certain tol value
        // return current lower value

        // if collided
        // recursive call, but upper is set to the midpoint between lower and upper, and move the actor to the midpoint, then check collision again

        // if not collided
        // recursive call, but lower is set to the midpoint between lower and upper, , and move the actor to the midpoint, then check collision again

        // Tolerance to determine when lower and upper are close enough
        final double tol = 1e-3;

        // Base case: when the difference between lower and upper is within the tolerance
        if (Math.abs(upper.getX() - lower.getX()) < tol && Math.abs(upper.getY() - lower.getY()) < tol) {
            return new Point2D(lower.getX()- MathUtility.getSign(lastVelocity.getX()), lower.getY()- MathUtility.getSign(lastVelocity.getY()));
        }

        // Calculate the midpoint using MathUtils.getMidPointFromVectors
        Point2D midpoint = MathUtility.getMidPointFromVectors(lower, upper);

        // Temporarily update the actor's location to the midpoint
        updateLocation.accept(midpoint);

        // Check for collision at the midpoint
        if (this.checkCollision(other)) {
            // If collided, recurse with the midpoint as the new upper bound
            return calcPostCollision(other, midpoint, upper, updateLocation, lastVelocity);
        } else {
            // If not collided, recurse with the midpoint as the new lower bound
            return calcPostCollision(other, lower, midpoint, updateLocation, lastVelocity);
        }

    }
}
