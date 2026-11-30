package com.anang.frontend.systems.wave;

public interface WaveState {
    void onEnter(LevelWaveManager manager);
    void update(LevelWaveManager manager, float delta);

    default boolean isFinished() {
        return false;
    }
}
