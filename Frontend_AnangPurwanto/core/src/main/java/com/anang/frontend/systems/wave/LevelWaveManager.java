package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.ui.GameHUD;
import com.anang.frontend.objects.Player;

import java.util.List;

public class LevelWaveManager {
    private WaveState currentState;

    public void changeState(WaveState newState) {
        if (this.currentState != null) {
            this.currentState.exit();
        }
        this.currentState = newState;
        if (this.currentState != null) {
            this.currentState.enter();
        }
    }

    public void update(float delta, Player player, List<GameObject> entities, BulletManager bulletManager, GameHUD hud) {
        if (this.currentState != null) {
            this.currentState.update(delta, player, entities, bulletManager, hud, this);
        }
    }

    public WaveState getCurrentState() {
        return currentState;
    }
}
