package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.Collidable;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.systems.BulletManager;
import com.badlogic.gdx.graphics.Color;
import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.objects.patterns.shootingStrategy.SpreadShot;

/*
 * Penjelasan Tipe Inheritance (Soal 7):
 * Tipe inheritance yang terbentuk dari GameObject -> Enemy -> Fairy/Boss adalah
 * Multilevel Inheritance combined with Hierarchical Inheritance.
 * - Multilevel: Fairy/Boss mewarisi Enemy, dan Enemy mewarisi GameObject.
 * - Hierarchical: GameObject diturunkan ke banyak subclass (Player, Enemy, Item),
 *   dan Enemy diturunkan ke Fairy dan Boss.
 */
public class Boss extends Enemy {
    private ShootingPattern shootingPattern = new SpreadShot(200f, 3, 30f);

    // Soal 7a: Constructor Posisi Default (8 parameter)
    public Boss(String name, int hp) {
        super(name, 380f, 400f, 64f, 64f, 30f, Color.BLUE, hp);
    }

    // Soal 7b: Constructor Posisi Custom (8 parameter)
    public Boss(float x, float y, String name, int hp) {
        super(name, x, y, 64f, 64f, 30f, Color.BLUE, hp);
    }

    public void shootBullet(BulletManager bulletManager) {
        if (shootingPattern != null && !isDestroyed()) {
            shootingPattern.execute(x + width / 2f - 8f, y, bulletManager, false);
        }
    }

    public ShootingPattern getShootingPattern() {
        return shootingPattern;
    }

    public void setShootingPattern(ShootingPattern shootingPattern) {
        this.shootingPattern = shootingPattern;
    }

    @Override
    public void onCollision(Collidable other) {
        if (other instanceof Player) {
            System.out.println("Player touches boss");
        }
    }
}
