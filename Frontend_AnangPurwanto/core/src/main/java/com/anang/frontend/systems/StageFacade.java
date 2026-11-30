package com.anang.frontend.systems;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.anang.frontend.commands.Command;
import com.anang.frontend.commands.InputHandler;
import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.observers.GameObserver;
import com.anang.frontend.systems.wave.LevelWaveManager;
import com.anang.frontend.systems.wave.StageClearState;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StageFacade {
    private static final float PLAYFIELD_WIDTH = 416f;
    private static final float PLAYFIELD_HEIGHT = 464f;
    private static final float PLAYER_START_X = 200f;
    private static final float PLAYER_START_Y = 50f;

    private final List<GameObject> entities = new ArrayList<>();
    private final BulletManager bulletManager = new BulletManager();
    private final CollisionReferee collisionReferee = new CollisionReferee();
    private final InputHandler inputHandler = new InputHandler();
    private final Player player;
    private LevelWaveManager waveManager;
    private boolean gameOverHandled = false;
    private boolean stage3Mode = false;

    public StageFacade(GameObserver hud) {
        this.player = EntityFactory.createPlayer(PLAYER_START_X, PLAYER_START_Y, "Reimu Hakurei", 100, 0, 3);
        if (hud != null) {
            this.player.addObserver(hud);
        }
        this.entities.add(this.player);
        this.bulletManager.setEntities(this.entities);
        this.inputHandler.setEntities(this.entities);
        this.waveManager = new LevelWaveManager(this.entities, this.bulletManager, this.player);
    }

    public void startStage3() {
        stage3Mode = true;
        gameOverHandled = false;
        entities.clear();
        bulletManager.clearEnemyBullets();
        bulletManager.clearPlayerBullets();
        if (player != null) {
            player.resetPosition(PLAYER_START_X, PLAYER_START_Y);
            entities.add(player);
        }
        if (waveManager == null) {
            waveManager = new LevelWaveManager(entities, bulletManager, player);
        }
        waveManager.startStage3();
    }

    public void update(float delta) {
        if (isGameOver()) {
            if (!gameOverHandled) {
                gameOverHandled = true;
                bulletManager.clearEnemyBullets(entities);
            }
            return;
        }

        if (!isStageClear()) {
            List<Command> commands = inputHandler.handleInput(delta);
            if (commands != null) {
                for (Command cmd : commands) {
                    if (cmd != null) {
                        cmd.execute(player, bulletManager);
                    }
                }
            }
        }

        if (waveManager != null) {
            waveManager.update(delta);
        }

        updateAndClean(entities, delta, PLAYFIELD_WIDTH, PLAYFIELD_HEIGHT);
        bulletManager.update(delta, PLAYFIELD_WIDTH, PLAYFIELD_HEIGHT);
        collisionReferee.resolveCollisions(player, entities, bulletManager);
    }

    public void render(SpriteBatch batch) {
        for (GameObject entity : entities) {
            if (!entity.isDestroyed()) {
                entity.render(batch);
            }
        }
        bulletManager.render(batch);
    }

    public void renderOverlay(ShapeRenderer shapeRenderer) {
        if (player != null && !player.isDestroyed() && !isGameOver()) {
            player.renderFocusIndicator(shapeRenderer);
        }
    }

    public MeilingBoss getActiveMeilingBoss() {
        if (waveManager != null && waveManager.getBoss() instanceof MeilingBoss meiling && !meiling.isDestroyed()) {
            return meiling;
        }
        for (GameObject entity : entities) {
            if (entity instanceof MeilingBoss meiling && !meiling.isDestroyed()) {
                return meiling;
            }
        }
        return null;
    }

    public boolean isGameOver() {
        return player == null || player.isDestroyed();
    }

    public boolean isStageClear() {
        return waveManager != null
            && waveManager.getCurrentState() instanceof StageClearState clearState
            && clearState.isFinalStage();
    }

    public long getScore() {
        return player != null ? player.getScore() : 0L;
    }

    public void restart() {
        gameOverHandled = false;
        entities.clear();
        bulletManager.clearEnemyBullets();
        bulletManager.clearPlayerBullets();
        if (player != null) {
            player.resetGame();
            player.resetPosition(PLAYER_START_X, PLAYER_START_Y);
            entities.add(player);
        }
        waveManager = new LevelWaveManager(entities, bulletManager, player);
        if (stage3Mode) {
            waveManager.startStage3();
        }
    }

    public <T extends GameObject> void updateAndClean(List<T> list, float delta, float screenWidth, float screenHeight) {
        Iterator<T> iterator = list.iterator();
        while (iterator.hasNext()) {
            T entity = iterator.next();
            entity.update(delta);

            if (entity.isOffScreen(screenWidth, screenHeight) || entity.isDestroyed()) {
                iterator.remove();
            }
        }
    }
}
