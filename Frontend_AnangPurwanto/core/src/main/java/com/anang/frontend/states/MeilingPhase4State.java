// MeilingPhase4State.java
package com.anang.frontend.states;

import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.objects.patterns.entityStrategy.TargetPointMovement;
import com.anang.frontend.systems.BulletManager;

public class MeilingPhase4State implements BossPhaseState {
    private static final float PHASE_DURATION = 11.0f;
    private float elapsed = 0f;

    @Override
    public void onEnter(Boss boss) {
        elapsed = 0f;
        if (boss != null) {
            boss.setMovementPattern(new TargetPointMovement(224f, 350f, 140f));
            boss.setShootingPattern(MeilingAttacks.rainbowTyphoon());
            if (boss instanceof MeilingBoss meiling) {
                meiling.setCurrentSpellName("Color Sign \"Colorful Typhoon\"");
                meiling.setFireInterval(1.05f);
                meiling.resetFireTimer();
            }
        }
    }

    @Override
    public void update(Boss boss, BulletManager bulletManager, float delta) {
        elapsed += delta;
    }

    @Override
    public boolean isFinished(Boss boss) {
        if (boss == null || boss.isDestroyed()) return true;
        return elapsed >= PHASE_DURATION || boss.getHp() <= 0;
    }

    @Override
    public BossPhaseState nextPhase(Boss boss) {
        return null;
    }
}
