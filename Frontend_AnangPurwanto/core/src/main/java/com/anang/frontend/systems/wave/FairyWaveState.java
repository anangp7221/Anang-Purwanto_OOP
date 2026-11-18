package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.ui.GameHUD;
import com.anang.frontend.objects.Player;

import java.util.ArrayList;
import java.util.List;

public class FairyWaveState implements WaveState {
    private List<SpawnEvent> spawnEvents = new ArrayList<>();
    private float timer = 0f;
    private boolean finished = false;
    private String waveTitle;

    public FairyWaveState(String waveTitle) {
        this.waveTitle = waveTitle;
    }

    public void addSpawnEvent(float time, Enemy enemy) {
        spawnEvents.add(new SpawnEvent(time, enemy));
    }

    @Override
    public void enter() {
        timer = 0f;
        finished = false;
        System.out.println("[FairyWaveState] Entering wave: " + waveTitle);
    }

    @Override
    public void update(float delta, Player player, List<GameObject> entities, BulletManager bulletManager, GameHUD hud, LevelWaveManager context) {
        if (finished) return;
        timer += delta;

        // Proses spawn musuh berdasarkan waktu
        for (SpawnEvent event : spawnEvents) {
            if (!event.isSpawned() && timer >= event.getSpawnTime()) {
                entities.add(event.getEnemy());
                event.setSpawned(true);
                System.out.println("[FairyWaveState] Spawned enemy at t=" + event.getSpawnTime());
            }
        }

        // Cek apakah semua musuh dalam wave ini sudah di-spawn dan dikalahkan
        boolean allSpawned = true;
        for (SpawnEvent event : spawnEvents) {
            if (!event.isSpawned()) {
                allSpawned = false;
                break;
            }
        }

        if (allSpawned) {
            boolean anyEnemyAlive = false;
            for (GameObject obj : entities) {
                if (obj instanceof Enemy && !obj.isDestroyed()) {
                    anyEnemyAlive = true;
                    break;
                }
            }
            if (!anyEnemyAlive) {
                finished = true;
                System.out.println("[FairyWaveState] Wave " + waveTitle + " completed!");
            }
        }
    }

    @Override
    public void exit() {
        System.out.println("[FairyWaveState] Exiting wave: " + waveTitle);
    }

    @Override
    public boolean isFinished() {
        return finished;
    }
}
