package com.anang.frontend.objects.bullets;

import com.anang.frontend.objects.BulletType;
import com.anang.frontend.objects.GameObject;
import com.badlogic.gdx.graphics.Color;

public class Bullet extends GameObject {
    // Soal 2: Attribute Bullet
    private BulletType bulletType;
    private int damage;

    // Soal 3a: Constructor dengan kecepatan default (speed = 400f)
    public Bullet(float x, float y, BulletType bulletType, int damage) {
        super(x, y, 8, 16, 400f, Color.YELLOW);
        this.bulletType = bulletType;
        this.damage = damage;
    }

    // Soal 3b: Constructor overload dengan kecepatan custom
    public Bullet(float x, float y, float speed, BulletType bulletType, int damage) {
        super(x, y, 8, 16, speed, Color.YELLOW);
        this.bulletType = bulletType;
        this.damage = damage;
    }

    // Soal 4: Override update() (Bullet bergerak ke atas)
    @Override
    public void update(float delta) {
        this.y += this.speed * delta;
    }

    @Override
    public void onCollision(Collidable other) {
        if (other instanceof Enemy enemy) {
            // 1. Tampilkan pesan bahwa Bullet mengenai Enemy dalam format:
            //    Bullet hit [EnemyName] for [damage] DMG!
            System.out.println("Bullet hit" + enemy.getName() + "for" + this.damage + " DMG!");

            // 2. Panggil takeDamage() milik Enemy dengan damage milik Bullet ini.
            enemy.takeDamage(this.damage);

            // 3. Bikin si bullet hancur (destroy) setelah mengenai Enemy, apapun hasilnya
            //    (baik enemy kalah atau masih hidup), krn satu bullet cuma boleh kena satu target.
            destroy();
        }
    }

    // Getters
    public BulletType getBulletType() {
        return bulletType;
    }

    public int getDamage() {
        return damage;
    }
}
