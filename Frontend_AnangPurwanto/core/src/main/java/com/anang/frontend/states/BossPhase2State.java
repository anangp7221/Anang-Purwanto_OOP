// BossPhase2State.java
package com.anang.frontend.states;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.patterns.entityStrategy.EntityMovementPattern;
import com.anang.frontend.systems.wave.LevelWaveManager;
import com.anang.frontend.systems.wave.StageClearState;
import com.anang.frontend.systems.wave.WaveState;

import java.util.List;
import java.util.function.Supplier;

public class BossPhase2State extends SpellCardState {
    @Override
    protected String getSpellName() {
        return "夜符「ナイトバード」 (Night Sign 'Night Bird')";
    }

    @Override
    protected int getStartingLife() {
        return 6300;
    }

    @Override
    protected float getTimeoutSeconds() {
        return 25f;
    }

    @Override
    protected List<Supplier<Attack>> createAttackBlocks(GameObject player) {
        return List.of(() -> RumiaAttacks.nightBirdWings(player));
    }

    @Override
    protected float getGlideDistance() {
        return 120f;
    }

    @Override
    protected float getGlideSeconds() {
        return 2f;
    }

    @Override
    protected void onSpellEnd(LevelWaveManager manager, Boss boss) {
        if (boss != null) {
            manager.spawnItem(boss.getX(), boss.getY(), ItemType.POWER);
        }
    }

    @Override
    protected WaveState createNextState() {
        return new BossPhase3State();
    }
}
