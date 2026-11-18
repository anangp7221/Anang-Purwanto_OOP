package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.enemies.Enemy;
import com.badlogic.gdx.math.Vector2;

public class SpawnEvent {
    private float spawnTime; // Waktu dalam detik sejak state dimulai
    private Enemy enemy;
    private boolean spawned = false;

    public SpawnEvent(float spawnTime, Enemy enemy) {
        this.spawnTime = spawnTime;
        this.enemy = enemy;
    }

    public float getSpawnTime() {
        return spawnTime;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public boolean isSpawned() {
        return spawned;
    }

    public void setSpawned(boolean spawned) {
        this.spawned = spawned;
    }
}
