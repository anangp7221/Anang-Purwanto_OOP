package com.anang.frontend;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.List;

// Import class dari package objects
import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;

public class Main extends ApplicationAdapter {
    private ShapeRenderer shapeRenderer;

    // TODO 1: Declare fields for Player, Fairy, Boss, Items, and List<GameObject>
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

        // TODO 2: Instantiate Player (Red square) at (280, 40)
        player = new Player(280, 40, 32, 32, 200f, Color.RED);

        // TODO 3: Instantiate Fairy (Pink square) at (150, 380)
        fairy = new Fairy(150, 380, 32, 32, 50f, Color.PINK);

        // TODO 4: Instantiate Boss (Blue square) at (380, 400)
        boss = new Boss(380, 400, 48, 48, 30f, Color.BLUE);

        // TODO 5: Instantiate Items (White squares) with downward speeds
        powerItem = new Item(200, 450, 16, 16, 80f, ItemType.POWER, 500L);
        pointItem = new Item(320, 480, 12, 12, 120f, ItemType.POINT, 1000L);

        // TODO 6: Add all entities into the gameObjects list polymorphically
        gameObjects.add(player);
        gameObjects.add(fairy);
        gameObjects.add(boss);
        gameObjects.add(powerItem);
        gameObjects.add(pointItem);
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        // 1. Polymorphic Update Loop: Items move downward automatically via Item.update(delta)
        for (GameObject obj : gameObjects) {
            obj.update(delta);
        }

        // AABB Collision detection antara setiap pasangan unik entity
        for (int i = 0; i < entities.size(); i++) {
            for (int j = i + 1; j < entities.size(); j++) {
                GameObject a = entities.get(i);
                GameObject b = entities.get(j);

                // TODO: Cek apakah getCoreHitbox() milik a dan b saling overlap (gunakan method .overlaps() milik Rectangle)
                if (a.getCoreHitbox().overlaps(b.getCoreHitbox())) {
                    // TODO: Panggil a.onCollision(b) dan b.onCollision(a)
                    a.onCollision(b);
                    b.onCollision(a);
                }
            }
        }


        // 2. Clear Screen
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);

        // 3. Polymorphic Render Loop: Draw hitboxes with ShapeRenderer
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (GameObject obj : gameObjects) {
            obj.render(shapeRenderer);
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
