package com.anang.frontend;

import com.anang.frontend.systems.AudioManager;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Import class dari package objects dan systems
import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.systems.AssetManager;
import com.anang.frontend.systems.EntityFactory;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;

    private Player player;
    private List<Fairy> fairy;
    private Boss boss;
    private Item powerItem;
    private Item pointItem;
    private List<GameObject> entities;

    @Override
    public void create() {
        batch = new SpriteBatch();
        fairy = new ArrayList<>();
        entities = new ArrayList<>();

        // 1. Inisialisasi Singleton AssetManager untuk memuat tekstur & animasi
        AssetManager.getInstance().init();

        // 2. Instantiate objek menggunakan EntityFactory
        player = EntityFactory.createPlayer(280f, 40f, "Reimu Hakurei", 100, 15, 3);

        Fairy redfairy = EntityFactory.createFairy(150f, 380f, "Red Fairy", 20);
        Fairy bluefairy = EntityFactory.createFairy(250f, 380f, "Blue Fairy", 20, "fairy_idle_blue");

        boss = EntityFactory.createBoss(380f, 400f, "Rumia", 150);
        powerItem = EntityFactory.createItem(200f, 450f, ItemType.POWER);
        pointItem = EntityFactory.createItem(320f, 480f, ItemType.POINT);

        // Tambahkan semua objek ke daftar polimorfik
        entities.add(player);
        entities.add(redfairy);
        entities.add(bluefairy);
        entities.add(boss);
        entities.add(powerItem);
        entities.add(pointItem);

        AudioManager.getInstance().loadAudio();
        AudioManager.getInstance().playBgm();
    }

    public <T extends GameObject> void updateAndClean(List<T> list, float delta, float screenWidth, float screenHeight) {
        Iterator<T> iterator = list.iterator();

        while (iterator.hasNext()) {
            T entity = iterator.next();
            entity.update(delta);

            if (entity.isOffScreen(screenWidth, screenHeight) || entity.isDestroyed()) {
                System.out.println("Removed via Generic Iterator: " + entity.getClass().getSimpleName());
                iterator.remove();
            }
        }
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        // 1. Update posisi & animasi semua entitas
        for (GameObject obj : entities) {
            obj.update(delta);
        }

        // Tembak peluru jika tombol Z ditekan
        if (Gdx.input.isKeyJustPressed(Input.Keys.Z)) {
            Bullet newBullet = player.shootBullet();
            if (newBullet != null) {
                entities.add(newBullet);
            }
        }

        // Clean up entities yang destroyed / off-screen
        updateAndClean(entities, delta, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        // AABB Collision detection
        for (int i = 0; i < entities.size(); i++) {
            for (int j = i + 1; j < entities.size(); j++) {
                GameObject a = entities.get(i);
                GameObject b = entities.get(j);

                if (!a.isDestroyed() && !b.isDestroyed()) {
                    if (a.getCoreHitbox().overlaps(b.getCoreHitbox())) {
                        a.onCollision(b);
                        b.onCollision(a);
                    }
                }
            }
        }

        // Clear Screen
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);

        // Polymorphic Render Loop menggunakan SpriteBatch
        batch.begin();
        for (GameObject entity : entities) {
            if (!entity.isDestroyed()) {
                entity.render(batch);
            }
        }
        batch.end();
    }

    @Override
    public void dispose() {
        if (batch != null) {
            batch.dispose();
        }
        // Dispose seluruh tekstur di VRAM melalui Singleton AssetManager
        AssetManager.getInstance().dispose();

        AudioManager.getInstance().dispose();

    }
}
