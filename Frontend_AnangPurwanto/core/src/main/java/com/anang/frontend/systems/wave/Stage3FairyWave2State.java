// Stage3FairyWave2State.java
package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.patterns.entityStrategy.WaveSweepMovement;
import com.anang.frontend.objects.patterns.shootingStrategy.DirectionalRainShot;
import com.anang.frontend.systems.BulletManager;

public class Stage3FairyWave2State implements WaveState {
    private static final float WAVE_DURATION = 8.0f;
    private static final int MAX_FAIRIES = 6;
    private LevelWaveManager waveManager;
    private float elapsed = 0f;
    private float spawnTimer = 0f;
    private int spawnedCount = 0;

    @Override
    public void onEnter(LevelWaveManager manager) {
        this.waveManager = manager;
        elapsed = 0f;
        spawnTimer = 0f;
        spawnedCount = 0;
        spawnPair(manager);
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        this.waveManager = manager;
        elapsed += delta;
        spawnTimer += delta;

        if (spawnedCount < MAX_FAIRIES && spawnTimer >= 1.5f) {
            spawnTimer = 0f;
            spawnPair(manager);
        }

        if (manager != null) {
            BulletManager bm = manager.getBulletManager();
            for (Fairy f : manager.getFairies()) {
                if (f != null && !f.isDestroyed()) {
                    f.shootBullet(bm);
                }
            }
            if (isFinished()) {
                manager.setState(new MeilingBossWaveState());
            }
        }
    }

    private void spawnPair(LevelWaveManager manager) {
        if (manager == null) return;

        float leftX = 115f + (spawnedCount % 2) * 35f;
        float rightX = 325f - (spawnedCount % 2) * 35f;

        Fairy leftFairy = manager.spawnFairy(leftX, 420f, "Stage 3 Blue Fairy", 45, "fairy_idle_blue");
        if (leftFairy != null) {
            leftFairy.setMovementPattern(new WaveSweepMovement(16f, -65f, 22f, 2.0f));
            leftFairy.setShootingPattern(new DirectionalRainShot(3, 80f, -90f, 12f, 145f, 10, "bullet_danmaku_blue"));
        }
        spawnedCount++;

        if (spawnedCount < MAX_FAIRIES) {
            Fairy rightFairy = manager.spawnFairy(rightX, 420f, "Stage 3 Red Fairy", 45, "fairy_idle_red");
            if (rightFairy != null) {
                rightFairy.setMovementPattern(new WaveSweepMovement(-16f, -65f, 22f, 2.0f));
                rightFairy.setShootingPattern(new DirectionalRainShot(3, 80f, -90f, 12f, 145f, 10, "bullet_danmaku_red"));
            }
            if (spawnedCount >= 3) {
                manager.spawnItem(rightX, 260f, ItemType.POWER);
            }
            spawnedCount++;
        }
    }

    @Override
    public boolean isFinished() {
        if (waveManager == null) return true;
        return elapsed >= WAVE_DURATION || (spawnedCount >= MAX_FAIRIES && waveManager.areAllFairiesDefeated());
    }
}
