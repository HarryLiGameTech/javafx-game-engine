package com.e613.fxge.engine.util;

import javafx.geometry.Point2D;

public class MathUtility {

    public static double radToDeg(double rad) {
        return rad * 180 / Math.PI;
    }

    public static double degToRad(double deg) {
        return deg * Math.PI / 180;
    }

    public static double absDiff(double x, double y) {
        return Math.abs(x - y);
    }

    public static boolean inBetween(double left, double valuetocheck, double right) {
        return (left <= valuetocheck && valuetocheck <= right) || (left >= valuetocheck && valuetocheck >= right);
    }

    public static boolean inBetween(int left, int valueToCheck, int right) {
        return (left <= valueToCheck && valueToCheck <= right) || (left >= valueToCheck && valueToCheck >= right);
    }

    public static double angleToBetween0And2Pi(double rad) {
        return (rad % (2 * Math.PI) + 2 * Math.PI) % (2 * Math.PI);
    }

    public static Point2D toDisplacement(Point2D velocity, double targetLength){
        double unitLength = Math.sqrt(velocity.getX() * velocity.getX() + velocity.getY() * velocity.getY());
        if (unitLength == 0) {
            return new Point2D(velocity.getX() * 0, velocity.getY() * 0);
        }
        double scale = targetLength/unitLength;
        return new Point2D(velocity.getX() * scale, velocity.getY() * scale);
    }

    public static Point2D getMidPointFromVectors(Point2D vec1, Point2D vec2){
        return new Point2D((vec1.getX()+vec2.getX())/2, (vec1.getY()+vec2.getY())/2);
    }

    public static double getSign(double number){
        if (number > 0){
            return 1;
        }
        else if (number == 0){
            return 0;
        }
        else{
            return -1;
        }
    }

}
