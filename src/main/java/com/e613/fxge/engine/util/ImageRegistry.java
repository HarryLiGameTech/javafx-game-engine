package com.e613.fxge.engine.util;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ImageRegistry {

    private ImageRegistry(){

    }

    private static final ImageRegistry INSTANCE = new ImageRegistry();

    private final Map<String, ImagePattern> textures = new ConcurrentHashMap<>();

    public static ImageRegistry getInstance(){
        return ImageRegistry.INSTANCE;
    }

    private final Logger logger = LogManager.getLogger("BlockRegistry");

    public ImagePattern getImageFromResources(String imageName) {
        if (textures.containsKey(imageName)) {
            return textures.get(imageName);
        }
        String url = "/assets/" + imageName + ".png";
        try {
            Image loadedImage = new Image(getClass().getResource(url).toExternalForm());
            var imagePattern = new ImagePattern(loadedImage);
            textures.put(imageName, imagePattern);
            return imagePattern;
        } catch (RuntimeException re){
            throw new RuntimeException("Image not found: " + url);
        }
    }
}