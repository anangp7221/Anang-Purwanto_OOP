package com.anang.frontend.states;

import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.systems.BulletManager;

public interface BossPhaseState {
    void onEnter(Boss boss);
    void update(Boss boss, BulletManager bulletManager, float delta);
    boolean isFinished(Boss boss);
    BossPhaseState nextPhase(Boss boss);
}
