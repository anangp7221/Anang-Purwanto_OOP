// BossPhase3State.java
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

public class BossPhase3State extends NonSpellState {
    @Override
    protected String getPhaseName() {
        return "Rumia Non-Spell 2 (ECL Sub18-21)";
    }

    @Override
    protected int getPhaseLife() {
        return 12300;
    }

    @Override
    protected int getLifeThreshold() {
        return 5600;
    }

    @Override
    protected List<Supplier<Attack>> createAttacks(GameObject player) {
        return RumiaAttacks.nonSpell2(player);
    }

    @Override
    protected float getTimeoutSeconds() {
        return 30f;
    }

    @Override
    protected float getIntroSeconds() {
        return 200f / 60f;
    }

    @Override
    protected WaveState createNextState() {
        return new BossPhase4State();
    }
}
