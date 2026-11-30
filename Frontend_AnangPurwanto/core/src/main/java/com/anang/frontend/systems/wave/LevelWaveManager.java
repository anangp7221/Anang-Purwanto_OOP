package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.objects.enemies.Stage3Midboss;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.systems.EntityFactory;

import java.util.ArrayList;
import java.util.List;

public class LevelWaveManager {
    private final List<GameObject> entities;
    private final BulletManager bulletManager;
    private final Player player;
    private Boss boss;
    private Fairy fairy;
    private final List<Fairy> fairies = new ArrayList<>();
    private WaveState currentState;

    public LevelWaveManager(List<GameObject> entities, BulletManager bulletManager, Player player) {
        this.entities = entities;
        this.bulletManager = bulletManager;
        this.player = player;
        setState(new FairyWaveState());
    }

    public LevelWaveManager(List<GameObject> entities, BulletManager bulletManager, Boss boss, Fairy fairy) {
        this.entities = entities;
        this.bulletManager = bulletManager;
        this.player = null;
        this.boss = boss;
        this.fairy = fairy;
        if (fairy != null) {
            fairies.add(fairy);
        }
        setState(new FairyWaveState());
    }

    public void startStage3() {
        fairies.clear();
        this.boss = null;
        this.fairy = null;
        setState(new Stage3FairyWave1State());
    }

    public void setState(WaveState newState) {
        this.currentState = newState;
        if (this.currentState != null) {
            this.currentState.onEnter(this);
        }
    }

    public void update(float delta) {
        if (this.currentState != null) {
            this.currentState.update(this, delta);
        }
    }

    public Fairy spawnFairy(float x, float y, String name, int hp) {
        return spawnFairy(x, y, name, hp, "fairy_idle_blue");
    }

    public Fairy spawnFairy(float x, float y, String name, int hp, String animKey) {
        String key = (animKey != null) ? animKey : "fairy_idle_blue";
        Fairy f = EntityFactory.createFairy(x, y, name, hp, key);
        if (entities != null && !entities.contains(f)) {
            entities.add(f);
        }
        if (!fairies.contains(f)) {
            fairies.add(f);
        }
        this.fairy = f;
        return f;
    }

    public Boss spawnBoss(float x, float y, String name, int hp) {
        Boss b = EntityFactory.createBoss(x, y, name, hp);
        if (entities != null && !entities.contains(b)) {
            entities.add(b);
        }
        this.boss = b;
        return b;
    }

    public Stage3Midboss spawnStage3Midboss(float x, float y, String name, int hp) {
        Stage3Midboss midboss = EntityFactory.createStage3Midboss(x, y, name, hp);
        if (entities != null && !entities.contains(midboss)) {
            entities.add(midboss);
        }
        this.boss = midboss;
        return midboss;
    }

    public MeilingBoss spawnMeilingBoss(float x, float y, String name, int hp) {
        MeilingBoss meiling = EntityFactory.createMeilingBoss(x, y, name, hp);
        if (entities != null && !entities.contains(meiling)) {
            entities.add(meiling);
        }
        this.boss = meiling;
        return meiling;
    }

    public Item spawnItem(float x, float y, ItemType type) {
        Item item = EntityFactory.createItem(x, y, type);
        if (entities != null && !entities.contains(item)) {
            entities.add(item);
        }
        return item;
    }

    public boolean areAllFairiesDefeated() {
        if (fairies.isEmpty()) return true;
        for (Fairy f : fairies) {
            if (f != null && !f.isDestroyed()) {
                return false;
            }
        }
        return true;
    }

    public List<GameObject> getEntities() { return entities; }
    public BulletManager getBulletManager() { return bulletManager; }
    public Player getPlayer() { return player; }
    public Boss getBoss() { return boss; }
    public void setBoss(Boss boss) { this.boss = boss; }
    public Fairy getFairy() { return fairy; }
    public List<Fairy> getFairies() { return fairies; }
    public WaveState getCurrentState() { return currentState; }
}
