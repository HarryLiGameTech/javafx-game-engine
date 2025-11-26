package com.e613.fxge.engine.util;

import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

import java.util.ArrayList;
import java.util.List;

public class AnimationUtils {
    public static List<Image> splitImageIntoFrames(Image image) {
        // Get the width and height of the image
        double imageWidth = image.getWidth();
        double imageHeight = image.getHeight();

        // Calculate the number of vertical segments (height divided by width)
        int numSegments = (int) imageHeight / (int) imageWidth;

        // List to store the segments
        List<Image> segments = new ArrayList<>();

        // Loop through the image and extract segments
        for (int i = 0; i < numSegments; i++) {
            // Calculate the height of the segment
            double segmentHeight = imageHeight / numSegments;

            // Create a WritableImage to hold the segment
            WritableImage subImage = new WritableImage((int) imageWidth, (int) segmentHeight+1);

            var reader = image.getPixelReader();
            var writer = subImage.getPixelWriter();

            for (int x = 0; x < imageWidth; x++) {
                for (int y = 0; y < imageWidth; y++) {
                    writer.setColor(x, y, reader.getColor(x, y + i * (int) imageWidth));
                }
            }

            segments.add(subImage);
        }

        return segments;
    }
}
