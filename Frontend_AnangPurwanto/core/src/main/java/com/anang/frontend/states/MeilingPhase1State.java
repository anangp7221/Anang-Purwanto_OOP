// MeilingPhase1State.java
package com.anang.frontend.states;

import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.objects.patterns.entityStrategy.TargetPointMovement;
import com.anang.frontend.systems.BulletManager;

public class MeilingPhase1State implements BossPhaseState {
    private static final float PHASE_DURATION = 9.5f;
    private float elapsed = 0f;

    @Override
    public void onEnter(Boss boss) {
        elapsed = 0f;
        if (boss != null) {
            boss.setMovementPattern(new TargetPointMovement(224f, 345f, 120f));
            boss.setShootingPattern(MeilingAttacks.windChimeRainbow());
            if (boss instanceof MeilingBoss meiling) {
                meiling.setCurrentSpellName("Rainbow Sign \"Wind Chime of Colorful Rainbow\"");
                meiling.setFireInterval(1.35f);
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
        return elapsed >= PHASE_DURATION || boss.getHp() <= boss.getMaxHp() * 0.75f;
    }

    @Override
    public BossPhaseState nextPhase(Boss boss) {
        return new MeilingPhase2State();
    }
}
