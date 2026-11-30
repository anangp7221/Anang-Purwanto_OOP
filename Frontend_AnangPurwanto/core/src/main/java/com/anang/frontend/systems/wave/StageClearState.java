package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.enemies.Boss;

public class StageClearState implements WaveState {
    private final boolean finalStage;
    private boolean transitionedToStage3 = false;

    public StageClearState() {
        this(false);
    }

    public StageClearState(boolean finalStage) {
        this.finalStage = finalStage;
    }

    @Override
    public void onEnter(LevelWaveManager manager) {
        if (manager == null) return;

        Boss boss = manager.getBoss();
        if (boss != null && !boss.isDestroyed()) {
            boss.destroy();
        }
        manager.setBoss(null);

        if (manager.getBulletManager() != null) {
            manager.getBulletManager().clearEnemyBullets();
        }

        if (finalStage) {
            System.out.println("=== STAGE 3 CLEAR! ===");
        } else {
            System.out.println("=== STAGE 1 CLEAR! Proceeding to Stage 3... ===");
        }
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        if (manager == null || finalStage || transitionedToStage3) return;
        transitionedToStage3 = true;
        manager.startStage3();
    }

    public boolean isFinalStage() {
        return finalStage;
    }
}
