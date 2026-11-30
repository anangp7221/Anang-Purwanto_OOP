package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.states.BossPhaseState;
import com.anang.frontend.states.MeilingPhase1State;
import com.anang.frontend.systems.BulletManager;

public class MeilingBossWaveState implements WaveState {
    private MeilingBoss boss;
    private BossPhaseState currentPhase;
    private boolean spawned = false;

    @Override
    public void onEnter(LevelWaveManager manager) {
        spawned = false;
        boss = null;
        currentPhase = null;

        if (manager != null) {
            boss = manager.spawnMeilingBoss(208f, 390f, "Hong Meiling", 2400);
            if (boss != null) {
                spawned = true;
                currentPhase = new MeilingPhase1State();
                currentPhase.onEnter(boss);
            }
        }
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        if (!spawned || boss == null || boss.isDestroyed() || currentPhase == null) {
            if (isFinished() && manager != null) {
                manager.setState(new StageClearState(true));
            }
            return;
        }

        BulletManager bulletManager = (manager != null) ? manager.getBulletManager() : null;
        currentPhase.update(boss, bulletManager, delta);
        boss.shootBullet(bulletManager);

        if (currentPhase.isFinished(boss)) {
            BossPhaseState next = currentPhase.nextPhase(boss);
            if (next != null) {
                currentPhase = next;
                currentPhase.onEnter(boss);
            } else {
                boss.setHp(0);
            }
        }

        if (isFinished() && manager != null) {
            manager.setState(new StageClearState(true));
        }
    }

    @Override
    public boolean isFinished() {
        if (!spawned) return true;
        return boss == null || boss.isDestroyed() || currentPhase == null;
    }
}
