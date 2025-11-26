package com.e613.fxge.engine.util;

import javafx.geometry.Point2D;

import java.lang.Math;

public class RotationMatrix {

    protected final double[][] values;

    public RotationMatrix(){
        this.values = new double[2][2];
        throw new RuntimeException("RotationMatrix evaluation failed");
    }

    public RotationMatrix(double theta){
        this.values = new double[2][2];
        this.values[0][0] = Math.cos(theta);
        this.values[0][1] = -1*Math.sin(theta);
        this.values[1][0] = Math.sin(theta);
        this.values[1][1] = Math.cos(theta);
    }

    public double[][] get(){
        return this.values;
    }


    public double getSingleValue(int row, int col){
        return this.values[row][col];
    }
}
