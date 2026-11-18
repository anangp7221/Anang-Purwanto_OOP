package com.anang.frontend.objects.bullets;

import com.anang.frontend.objects.BulletType;
import com.anang.frontend.objects.Collidable;
import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.enemies.Enemy;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.anang.frontend.objects.patterns.bulletStrategy.BulletMovementPattern;

public class Bullet extends GameObject {
    private static final float PLAYER_SHOT_HITBOX = 12f;

    private BulletType bulletType;
    private int damage;
    private float vx, vy;
    private float angle = 90f;
    private boolean isPlayerBullet;
    private boolean grazed;

    // Atribut baru untuk Strategy Pattern Trajektori Peluru (Modul 9)
    private BulletMovementPattern movementPattern;

    // Constructor dengan kecepatan default (speed = 400f)
    public Bullet(float x, float y, BulletType bulletType, int damage) {
        super(x, y, 16f, 16f, 400f, Color.YELLOW);
        this.bulletType = bulletType;
        this.damage = damage;
        this.vx = 0f;
        this.vy = 400f;
        this.angle = 90f;
        this.isPlayerBullet = true;
        this.grazed = false;
        this.movementPattern = null;
    }

    // Constructor overload dengan kecepatan custom
    public Bullet(float x, float y, float speed, BulletType bulletType, int damage) {
        super(x, y, 16f, 16f, speed, Color.YELLOW);
        this.bulletType = bulletType;
        this.damage = damage;
        this.vx = 0f;
        this.vy = speed;
        this.angle = (speed < 0) ? 270f : 90f;
        this.isPlayerBullet = true;
        this.grazed = false;
        this.movementPattern = null;
    }

    public void init(float x, float y, float vx, float vy, BulletType bulletType, int damage, boolean isPlayerBullet) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.angle = (float) Math.toDegrees(Math.atan2(vy, vx));
        this.speed = (float) Math.hypot(vx, vy);
        this.bulletType = bulletType;
        this.damage = damage;
        this.isPlayerBullet = isPlayerBullet;
        this.active = true;
        this.stateTime = 0f;
        this.grazed = false;

        // Reset movement pattern saat peluru didaur ulang oleh Object Pool
        this.movementPattern = null;
    }

    @Override
    public void update(float delta) {
        super.update(delta);
        // Delegasikan pergerakan ke movementPattern bila ada, atau gunakan gerak lurus bawaan
        if (movementPattern != null) {
            movementPattern.move(this, delta);
        } else {
            this.x += vx * delta;
            this.y += vy * delta;
        }
    }

    @Override
    public void render(SpriteBatch batch) {
        if (batch != null && active) {
            if (sprite != null) {
                batch.draw(sprite, x, y, width / 2f, height / 2f, width, height, 1f, 1f, angle - 90f);
            } else {
                super.render(batch);
            }
        }
    }

    @Override
    public void onCollision(Collidable other) {
        if (other instanceof Enemy enemy) {
            System.out.println("Bullet hit " + enemy.getName() + " for " + this.damage + " DMG!");
            enemy.takeDamage(this.damage);
            destroy();
        }
    }

    public Rectangle getShotHitbox() {
        if (!isPlayerBullet) {
            return getCoreHitbox();
        }
        return new Rectangle(x + (width - PLAYER_SHOT_HITBOX) / 2f, y + (height - PLAYER_SHOT_HITBOX) / 2f,
            PLAYER_SHOT_HITBOX, PLAYER_SHOT_HITBOX);
    }

    public BulletType getBulletType() {
        return bulletType;
    }

    public int getDamage() {
        return damage;
    }

    public boolean isPlayerBullet() {
        return isPlayerBullet;
    }

    public float getVx() {
        return vx;
    }

    public float getVy() {
        return vy;
    }

    public float getAngle() {
        return angle;
    }

    public void setAngle(float angle) {
        this.angle = angle;
    }

    public boolean hasBeenGrazed() {
        return grazed;
    }

    public void setGrazed(boolean grazed) {
        this.grazed = grazed;
    }

    // Getter & Setter untuk BulletMovementPattern
    public BulletMovementPattern getMovementPattern() {
        return movementPattern;
    }

    public void setMovementPattern(BulletMovementPattern movementPattern) {
        this.movementPattern = movementPattern;
    }
}
