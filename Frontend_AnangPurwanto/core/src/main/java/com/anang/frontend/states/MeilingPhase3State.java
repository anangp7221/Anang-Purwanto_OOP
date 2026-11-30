// MeilingPhase3State.java
package com.anang.frontend.states;

import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.objects.patterns.entityStrategy.TargetPointMovement;
import com.anang.frontend.systems.BulletManager;

public class MeilingPhase3State implements BossPhaseState {
    private static final float PHASE_DURATION = 9.5f;
    private float elapsed = 0f;

    @Override
    public void onEnter(Boss boss) {
        elapsed = 0f;
        if (boss != null) {
            boss.setMovementPattern(new TargetPointMovement(224f, 355f, 135f));
            boss.setShootingPattern(MeilingAttacks.colorfulRain());
            if (boss instanceof MeilingBoss meiling) {
                meiling.setCurrentSpellName("Illusion Sign \"Colorful Rain\"");
                meiling.setFireInterval(1.15f);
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
        return elapsed >= PHASE_DURATION || boss.getHp() <= boss.getMaxHp() * 0.25f;
    }

    @Override
    public BossPhaseState nextPhase(Boss boss) {
        return new MeilingPhase4State();
    }
}
