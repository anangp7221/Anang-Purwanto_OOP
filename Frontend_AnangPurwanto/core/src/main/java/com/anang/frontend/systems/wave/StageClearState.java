package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.ui.GameHUD;
import com.anang.frontend.objects.Player;

import java.util.List;

public class StageClearState implements WaveState {
    private float timer = 0f;
    private float duration = 3.0f; // Durasi layar Stage Clear tampil sebelum lanjut/keluar
    private boolean finished = false;

    @Override
    public void enter() {
        timer = 0f;
        finished = false;
        System.out.println("[StageClearState] STAGE CLEAR! Congratulations!");
    }

    @Override
    public void update(float delta, Player player, List<GameObject> entities, BulletManager bulletManager, GameHUD hud, LevelWaveManager context) {
        if (finished) return;
        timer += delta;
        if (timer >= duration) {
            finished = true;
            System.out.println("[StageClearState] Stage clear transition finished.");
        }
    }

    @Override
    public void exit() {
        System.out.println("[StageClearState] Exiting Stage Clear state.");
    }

    @Override
    public boolean isFinished() {
        return finished;
    }
}
