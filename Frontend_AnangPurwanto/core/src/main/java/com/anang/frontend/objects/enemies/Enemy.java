package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.EntityShooter;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.objects.patterns.entityStrategy.EntityMovementPattern;
import com.anang.frontend.systems.AudioManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;

public abstract class Enemy extends EntityShooter {
    protected String name;
    protected int hp;
    protected int maxHp;
    protected long scoreValue;

    // Tambahan atribut baru sesuai Part II Soal 3.2
    protected ItemType itemDrop = null;
    protected boolean damageable = true;
    protected boolean collidable = true;
    protected float shotHitboxWidth = 0f;
    protected float shotHitboxHeight = 0f;

    public Enemy(String name, float x, float y, float width, float height, float speed, Color color, int maxHp) {
        super(x, y, width, height, speed, color);
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    // Konstruktor baru untuk mendukung Constructor Injection Strategy Pattern (Modul 9)
    public Enemy(float x, float y, float width, float height, Color color, String name, int hp, long scoreValue,
                 ShootingPattern shootingPattern, EntityMovementPattern movementPattern) {
        super(x, y, width, height, 0, color, shootingPattern, movementPattern);
        this.name = name;
        this.maxHp = hp;
        this.hp = hp;
        this.scoreValue = scoreValue;
    }

    public boolean takeDamage(int damage) {
        if (!damageable) {
            return false;
        }

        boolean wasAlive = isAlive();
        this.hp -= damage;
        if (this.hp < 0) {
            this.hp = 0;
        }
        System.out.println(name + " took " + damage + " damage! HP: " + this.hp + "/" + this.maxHp);

        // Panggil destroy() jika HP habis (0)
        if (wasAlive && this.hp == 0) {
            System.out.println(name + " was defeated!");
            AudioManager.getInstance().playEnemyDeathSfx();
            destroy();
            return true;
        }
        return false;
    }

    public ItemType getItemDrop() { return itemDrop; }
    public void setItemDrop(ItemType itemDrop) { this.itemDrop = itemDrop; }

    public boolean isDamageable() { return damageable; }
    public void setDamageable(boolean damageable) { this.damageable = damageable; }

    public boolean isCollidable() { return collidable; }
    public void setCollidable(boolean collidable) { this.collidable = collidable; }

    public Rectangle getShotHitbox() {
        if (shotHitboxWidth <= 0f || shotHitboxHeight <= 0f) {
            return getCoreHitbox();
        }
        return new Rectangle(x + (width - shotHitboxWidth) / 2f, y + (height - shotHitboxHeight) / 2f,
            shotHitboxWidth, shotHitboxHeight);
    }

    public void setShotHitboxSize(float width, float height) {
        this.shotHitboxWidth = width;
        this.shotHitboxHeight = height;
    }

    public boolean isAlive() {
        return this.hp > 0;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public long getScoreValue() {
        return scoreValue;
    }
}
