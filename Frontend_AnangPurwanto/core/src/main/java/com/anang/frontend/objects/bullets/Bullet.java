package com.anang.frontend.objects.bullets;

import com.anang.frontend.objects.BulletType;
import com.anang.frontend.objects.Collidable;
import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.enemies.Enemy; // Import yang benar ke sub-package enemies
import com.badlogic.gdx.graphics.Color;

public class Bullet extends GameObject {
    private final BulletType bulletType;
    private final int damage;

    // Constructor dengan kecepatan default (speed = 400f)
    public Bullet(float x, float y, BulletType bulletType, int damage) {
        super(x, y, 16f, 16f, 400f, Color.YELLOW);
        this.bulletType = bulletType;
        this.damage = damage;
    }

    // Constructor overload dengan kecepatan custom
    public Bullet(float x, float y, float speed, BulletType bulletType, int damage) {
        super(x, y, 16f, 16f, speed, Color.YELLOW);
        this.bulletType = bulletType;
        this.damage = damage;
    }

    @Override
    public void update(float delta) {
        this.y += this.speed * delta;
    }

    @Override
    public void onCollision(Collidable other) {
        if (other instanceof Enemy enemy) {
            System.out.println("Bullet hit " + enemy.getName() + " for " + this.damage + " DMG!");
            enemy.takeDamage(this.damage);
            destroy();
        }
    }

    public BulletType getBulletType() {
        return bulletType;
    }

    public int getDamage() {
        return damage;
    }
}
