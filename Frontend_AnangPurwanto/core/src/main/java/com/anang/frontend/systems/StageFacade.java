package com.anang.frontend.systems;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.systems.wave.FairyWaveState;
import com.anang.frontend.systems.wave.LevelWaveManager;
import com.anang.frontend.systems.wave.StageClearState;
import com.anang.frontend.systems.wave.WaveState;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.ui.GameHUD;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.util.ArrayList;
import java.util.List;

public class StageFacade {
    private Player player;
    private List<GameObject> entities;
    private BulletManager bulletManager;
    private CollisionReferee collisionReferee;
    private GameHUD hud;
    private LevelWaveManager waveManager;
    private boolean gameOver = false;
    private boolean stageClear = false;

    public StageFacade(GameHUD hud) {
        this.hud = hud;
        initStage();
    }

    public StageFacade() {
        this(new GameHUD());
    }

    private void initStage() {
        this.player = new Player(320f, 80f, "Reimu Hakurei", 100, 15, 3);
        this.entities = new ArrayList<>();
        this.bulletManager = new BulletManager();
        this.collisionReferee = new CollisionReferee();
        this.waveManager = new LevelWaveManager();
        this.gameOver = false;
        this.stageClear = false;

        setupDefaultWaves();
    }

    private void setupDefaultWaves() {
        FairyWaveState wave1 = new FairyWaveState("Wave 1 - Fairy Squad");
        wave1.addSpawnEvent(1.0f, new Fairy(200f, 500f, "Red Fairy A", 100));
        wave1.addSpawnEvent(2.0f, new Fairy(440f, 500f, "Red Fairy B", 100));

        waveManager.changeState(wave1);
    }

    public void update(float delta) {
        if (gameOver || stageClear) return;

        // 1. Player update
        player.update(delta, entities, bulletManager);

        // 2. Update Entities
        for (GameObject obj : entities) {
            obj.update(delta);
        }

        // 3. Update Bullets
        bulletManager.update(delta);

        // 4. Update Wave Manager
        WaveState current = waveManager.getCurrentState();
        if (current != null) {
            current.update(delta, player, entities, bulletManager, hud, waveManager);
            if (current.isFinished()) {
                if (current instanceof FairyWaveState) {
                    waveManager.changeState(new StageClearState());
                    stageClear = true;
                }
            }
        }

        // 5. Resolusi Tabrakan
        collisionReferee.resolveCollisions(player, entities, bulletManager);

        // 6. Cek status Game Over
        if (player.isDestroyed() || player.getHp() <= 0) {
            gameOver = true;
        }

        // 7. Bersihkan objek mati
        entities.removeIf(GameObject::isDestroyed);
    }

    public void render(SpriteBatch batch) {
        // Render Player
        if (player != null) {
            player.render(batch);
        }

        // Render Bullets
        if (bulletManager != null) {
            bulletManager.render(batch);
        }

        // Render Entities (Enemies, Items, dll)
        if (entities != null) {
            for (GameObject obj : entities) {
                if (!obj.isDestroyed()) {
                    obj.render(batch);
                }
            }
        }
    }

    public void renderOverlay(ShapeRenderer shapeRenderer) {
        if (player != null && shapeRenderer != null) {
            player.renderFocusIndicator(shapeRenderer);
        }
    }

    public void restart() {
        initStage();
        if (bulletManager != null) {
            bulletManager.clearPlayerBullets();
            bulletManager.clearEnemyBullets();
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isStageClear() {
        return stageClear;
    }

    public Player getPlayer() { return player; }
    public List<GameObject> getEntities() { return entities; }
    public BulletManager getBulletManager() { return bulletManager; }
    public GameHUD getHud() { return hud; }
    public LevelWaveManager getWaveManager() { return waveManager; }
}
