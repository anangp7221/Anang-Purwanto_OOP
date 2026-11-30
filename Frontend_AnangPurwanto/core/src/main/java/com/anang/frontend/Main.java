package com.anang.frontend;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.anang.frontend.network.ScoreboardFacade;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.systems.AssetManager;
import com.anang.frontend.systems.AudioManager;
import com.anang.frontend.systems.StageFacade;
import com.anang.frontend.ui.GameHUD;

public class Main extends ApplicationAdapter {
    public static final String PLAYER_NAME = "anangp7221";
    private static final int LEADERBOARD_SIZE = 5;

    private SpriteBatch batch;
    private GameHUD gameHUD;
    private StageFacade stage;
    private ScoreboardFacade scoreboard;
    private boolean scoreSubmitted = false;

    @Override
    public void create() {
        batch = new SpriteBatch();
        gameHUD = new GameHUD();
        AssetManager.getInstance().init();
        AudioManager.getInstance().loadAudio();
        AudioManager.getInstance().playBgm();

        stage = new StageFacade(gameHUD);
        scoreboard = new ScoreboardFacade();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        if (Gdx.input != null && Gdx.input.isKeyJustPressed(Input.Keys.R)
            && (stage.isGameOver() || stage.isStageClear())) {
            stage.restart();
            scoreSubmitted = false;
            gameHUD.clearScoreboard();
        }

        stage.update(delta);
        syncBossHud();
        gameHUD.setStageClear(stage.isStageClear());
        submitScoreOnRunEnd();

        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);
        batch.begin();
        stage.render(batch);
        gameHUD.render(batch);
        batch.end();

        gameHUD.renderBackground();
        stage.renderOverlay(gameHUD.getShapeRenderer());
    }

    private void syncBossHud() {
        MeilingBoss activeBoss = (stage != null) ? stage.getActiveMeilingBoss() : null;
        if (activeBoss != null && !activeBoss.isDestroyed()) {
            gameHUD.setBossStatus(
                activeBoss.getName(),
                activeBoss.getCurrentSpellName(),
                activeBoss.getHp(),
                activeBoss.getMaxHp()
            );
        } else {
            gameHUD.clearBossStatus();
        }
    }

    private void submitScoreOnRunEnd() {
        if ((!stage.isGameOver() && !stage.isStageClear()) || scoreSubmitted) {
            return;
        }

        scoreSubmitted = true;
        gameHUD.setScoreboardStatus("Saving score...");

        scoreboard.submitScore(
            PLAYER_NAME,
            stage.getScore(),
            saved -> {
                gameHUD.setScoreboardStatus("Saved as " + saved.getPlayerName());
                scoreboard.fetchLeaderboard(
                    LEADERBOARD_SIZE,
                    gameHUD::showLeaderboard,
                    gameHUD::setScoreboardStatus
                );
            },
            gameHUD::setScoreboardStatus
        );
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (gameHUD != null) gameHUD.dispose();
        AudioManager.getInstance().dispose();
        AssetManager.getInstance().dispose();
    }
}
