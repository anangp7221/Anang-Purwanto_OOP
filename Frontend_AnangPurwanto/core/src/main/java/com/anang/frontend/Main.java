package com.anang.frontend;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Input;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

// Import class dari package objects
import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.bullets.Bullet;

public class Main extends ApplicationAdapter {
    private ShapeRenderer shapeRenderer;

    private Player player;
    private Fairy fairy;
    private Boss boss;
    private Item powerItem;
    private Item pointItem;
    private List<GameObject> gameObjects;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        gameObjects = new ArrayList<>();

        // Instantiate Player (Red square)
        player = new Player(280, 40, 32, 32, 200f, Color.RED);

        // Instantiate Fairy & Boss sesuai konstruktor kustom (x, y, name, hp)
        fairy = new Fairy(150, 380, "Fairy", 100);
        boss = new Boss(380, 400, "Boss", 500);

        // Instantiate Items
        powerItem = new Item(200, 450, 16, 16, 80f, ItemType.POWER, 500L);
        pointItem = new Item(320, 480, 12, 12, 120f, ItemType.POINT, 1000L);

        // Add all entities into gameObjects list polymorphically
        gameObjects.add(player);
        gameObjects.add(fairy);
        gameObjects.add(boss);
        gameObjects.add(powerItem);
        gameObjects.add(pointItem);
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

        // 1. Polymorphic Update Loop
        for (GameObject obj : gameObjects) {
            obj.update(delta);
        }

        // Tembak peluru jika tombol Z ditekan
        if (Gdx.input.isKeyJustPressed(Input.Keys.Z)) {
            Bullet newBullet = player.shootBullet();
            if (newBullet != null) {
                gameObjects.add(newBullet);
            }
        }

        // Clean up entities yang destroyed / off-screen
        updateAndClean(gameObjects, delta, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        // AABB Collision detection
        for (int i = 0; i < gameObjects.size(); i++) {
            for (int j = i + 1; j < gameObjects.size(); j++) {
                GameObject a = gameObjects.get(i);
                GameObject b = gameObjects.get(j);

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

        // Polymorphic Render Loop
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (GameObject entity : gameObjects) {
            if (!entity.isDestroyed()) {
                entity.render(shapeRenderer);
            }
        }
        shapeRenderer.end();
    }

    @Override
    public void dispose() {
        if (shapeRenderer != null) {
            shapeRenderer.dispose();
        }
    }
}
