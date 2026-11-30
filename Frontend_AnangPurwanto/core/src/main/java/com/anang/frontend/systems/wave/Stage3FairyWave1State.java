// Stage3FairyWave1State.java
package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.patterns.entityStrategy.WaveSweepMovement;
import com.anang.frontend.objects.patterns.shootingStrategy.SpreadShot;
import com.anang.frontend.systems.BulletManager;

public class Stage3FairyWave1State implements WaveState {
    private static final float WAVE_DURATION = 7.5f;
    private static final int MAX_FAIRIES = 8;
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
        spawnBatch(manager);
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        this.waveManager = manager;
        elapsed += delta;
        spawnTimer += delta;

        if (spawnedCount < MAX_FAIRIES && spawnTimer >= 1.35f) {
            spawnTimer = 0f;
            spawnBatch(manager);
        }

        if (manager != null) {
            BulletManager bm = manager.getBulletManager();
            for (Fairy f : manager.getFairies()) {
                if (f != null && !f.isDestroyed()) {
                    f.shootBullet(bm);
                }
            }
            if (isFinished()) {
                manager.setState(new Stage3MidbossWaveState());
            }
        }
    }

    private void spawnBatch(LevelWaveManager manager) {
        if (manager == null) return;

        float[] lanesX = {95f, 180f, 265f, 340f};
        for (int i = 0; i < lanesX.length && spawnedCount < MAX_FAIRIES; i++) {
            float x = lanesX[i];
            float y = 420f;
            boolean isPower = (i % 2 != 0);
            String animKey = isPower ? "fairy_idle_red" : "fairy_idle_blue";
            int hp = isPower ? 40 : 35;

            Fairy fairy = manager.spawnFairy(x, y, "Stage 3 Fairy", hp, animKey);
            if (fairy != null) {
                fairy.setMovementPattern(new WaveSweepMovement(0f, -70f, 20f, 2.2f));
                if (spawnedCount % 3 == 2) {
                    fairy.setShootingPattern(new SpreadShot(140f, 2, 18f, 10, 0f, null, null, "bullet_danmaku_green"));
                }
                if (spawnedCount % 4 == 3) {
                    manager.spawnItem(x, 260f, isPower ? ItemType.POWER : ItemType.POINT);
                }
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
