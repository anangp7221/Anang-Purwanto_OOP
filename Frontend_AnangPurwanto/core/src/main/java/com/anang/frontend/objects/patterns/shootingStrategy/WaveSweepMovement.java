package com.anang.frontend.objects.patterns.entityStrategy;

import com.anang.frontend.objects.GameObject;
import com.badlogic.gdx.math.MathUtils;

public class WaveSweepMovement implements EntityMovementPattern {
    private final float horizontalSpeed;
    private final float verticalDriftSpeed;
    private final float amplitudeX;
    private final float frequency;
    private float elapsed = 0f;
    private boolean initialized = false;
    private float anchorX;

    public WaveSweepMovement(float horizontalSpeed, float verticalDriftSpeed, float amplitudeX, float frequency) {
        this.horizontalSpeed = horizontalSpeed;
        this.verticalDriftSpeed = verticalDriftSpeed;
        this.amplitudeX = amplitudeX;
        this.frequency = frequency;
    }

    @Override
    public void move(GameObject obj, float delta) {
        if (obj == null) return;
        if (!initialized) {
            anchorX = obj.getX();
            initialized = true;
        }

        elapsed += delta;
        anchorX += horizontalSpeed * delta;
        float waveOffset = MathUtils.sin(elapsed * frequency) * amplitudeX;

        obj.setX(anchorX + waveOffset);
        obj.setY(obj.getY() + (verticalDriftSpeed * delta));
    }
}
