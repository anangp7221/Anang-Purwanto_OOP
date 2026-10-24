package com.anang.frontend.systems;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

public class AudioManager {
    private static AudioManager instance;

    private Music bgm;
    private Sound sfxShoot;
    private Sound sfxItem;
    private Sound sfxEnemyDeath;

    private boolean soundEnabled = true;

    private AudioManager() {
    }

    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    public void loadAudio() {
        try {
            bgm = Gdx.audio.newMusic(Gdx.files.internal("touhou_bgm.mp3"));
            bgm.setLooping(true);
            bgm.setVolume(0.5f);

            sfxShoot = Gdx.audio.newSound(Gdx.files.internal("shoot.wav"));
            sfxItem = Gdx.audio.newSound(Gdx.files.internal("item.wav"));
            sfxEnemyDeath = Gdx.audio.newSound(Gdx.files.internal("enemy_death.wav"));
        } catch (Exception e) {
            System.out.println("Audio files not found yet: " + e.getMessage());
        }
    }

    public void playBgm() {
        if (bgm != null && !bgm.isPlaying()) {
            bgm.play();
        }
    }

    public void playShootSfx() {
        if (soundEnabled && sfxShoot != null) {
            sfxShoot.play(0.4f);
        }
    }

    public void playItemSfx() {
        if (soundEnabled && sfxItem != null) {
            sfxItem.play(0.6f);
        }
    }

    public void playEnemyDeathSfx() {
        if (soundEnabled && sfxEnemyDeath != null) {
            sfxEnemyDeath.play(0.7f);
        }
    }

    public void dispose() {
        if (bgm != null) {
            bgm.dispose();
            bgm = null;
        }
        if (sfxShoot != null) {
            sfxShoot.dispose();
            sfxShoot = null;
        }
        if (sfxItem != null) {
            sfxItem.dispose();
            sfxItem = null;
        }
        if (sfxEnemyDeath != null) {
            sfxEnemyDeath.dispose();
            sfxEnemyDeath = null;
        }
    }
}

