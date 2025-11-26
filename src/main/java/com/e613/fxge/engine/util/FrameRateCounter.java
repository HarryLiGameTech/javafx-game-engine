package com.e613.fxge.engine.util;

public class FrameRateCounter {

    private final int[] historyFps = new int[100];

    private int frameIndex = 0;

    public void tick(double deltaTime) {
        var fps = (int) (1f / deltaTime);
        historyFps[frameIndex] = fps;
        frameIndex = (frameIndex + 1) % historyFps.length;
    }

    public int getFrameRate() {
        var sum = 0;
        for (int fps : historyFps) {
            sum += fps;
        }
        return sum / historyFps.length;
    }
}
