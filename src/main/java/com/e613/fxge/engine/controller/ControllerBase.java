package com.e613.fxge.engine.controller;

import javafx.fxml.Initializable;


public abstract class ControllerBase implements Initializable {


    protected GameplayModel model;


    public void initModel(GameplayModel model){
        this.model = model;
    }
}