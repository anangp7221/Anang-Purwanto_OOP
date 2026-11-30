package com.anang.frontend.states;

import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.objects.patterns.entityStrategy.TargetPointMovement;
import com.anang.frontend.systems.BulletManager;

public class MeilingPhase2State implements BossPhaseState {
    private static final float PHASE_DURATION = 9.5f;
    private float elapsed = 0f;

    @Override
    public void onEnter(Boss boss) {
        elapsed = 0f;
        if (boss != null) {
            boss.setMovementPattern(new TargetPointMovement(224f, 350f, 130f));
            boss.setShootingPattern(MeilingAttacks.colorfulStreamAndSpread());
            if (boss instanceof MeilingBoss meiling) {
                meiling.setCurrentSpellName("Guard Stream & Screen Spread");
                meiling.setFireInterval(1.25f);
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
        return elapsed >= PHASE_DURATION || boss.getHp() <= boss.getMaxHp() * 0.50f;
    }

    @Override
    public BossPhaseState nextPhase(Boss boss) {
        return new MeilingPhase3State();
    }
}
