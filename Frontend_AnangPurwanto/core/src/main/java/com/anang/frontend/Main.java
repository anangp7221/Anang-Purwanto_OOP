package com.anang.frontend;

import com.anang.frontend.systems.AudioManager;
import com.anang.frontend.systems.StageFacade;
import com.anang.frontend.ui.GameHUD;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.anang.frontend.systems.AssetManager;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private GameHUD gameHUD;
    private StageFacade stage;

    @Override
    public void create() {
        batch = new SpriteBatch();
        gameHUD = new GameHUD();

        // 1. Inisialisasi Singleton AssetManager & Audio
        AssetManager.getInstance().init();
        AudioManager.getInstance().loadAudio();
        AudioManager.getInstance().playBgm();

        // 2. Inisialisasi StageFacade sebagai pusat kendali game loop
        stage = new StageFacade(gameHUD);
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        // Restart game jika tombol 'R' ditekan saat Game Over atau Stage Clear
        if (Gdx.input != null && Gdx.input.isKeyJustPressed(Input.Keys.R)
            && (stage.isGameOver() || stage.isStageClear())) {
            stage.restart();
            gameHUD.clearScoreboard();
        }

        // Update seluruh sistem game melalui Facade
        stage.update(delta);
        gameHUD.setStageClear(stage.isStageClear());

        // Clear Screen
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);

        // Render Game Objects (Player, Bullets, Entities)
        batch.begin();
        stage.render(batch);
        gameHUD.render(batch);
        batch.end();

        // Render Background & UI Overlay (seperti fokus indikator player)
        gameHUD.renderBackground();
        stage.renderOverlay(gameHUD.getShapeRenderer());
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (gameHUD != null) gameHUD.dispose();
        AssetManager.getInstance().dispose();
        AudioManager.getInstance().dispose();
    }
}
