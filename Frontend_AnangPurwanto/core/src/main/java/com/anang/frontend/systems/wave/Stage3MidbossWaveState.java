// Stage3MidbossWaveState.java
package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.enemies.Stage3Midboss;
import com.anang.frontend.systems.BulletManager;

public class Stage3MidbossWaveState implements WaveState {
    private static final float MAX_MIDBOSS_DURATION = 15.0f;
    private float elapsed = 0f;
    private Stage3Midboss midboss;
    private boolean spawned = false;

    @Override
    public void onEnter(LevelWaveManager manager) {
        elapsed = 0f;
        spawned = false;
        midboss = null;
        if (manager != null) {
            midboss = manager.spawnStage3Midboss(208f, 385f, "Hong Meiling", 900);
            spawned = (midboss != null);
        }
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        elapsed += delta;
        if (midboss != null && !midboss.isDestroyed()) {
            BulletManager bm = (manager != null) ? manager.getBulletManager() : null;
            midboss.shootBullet(bm);
        }
        if (isFinished() && manager != null) {
            manager.setState(new Stage3FairyWave2State());
        }
    }

    @Override
    public boolean isFinished() {
        if (!spawned) return true;
        if (midboss == null || midboss.isDestroyed()) return true;
        return elapsed >= MAX_MIDBOSS_DURATION;
    }
}
