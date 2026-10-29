package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.systems.AudioManager;
import com.badlogic.gdx.graphics.Color;

public abstract class Enemy extends GameObject {
    protected String name;
    protected int hp;
    protected int maxHp;
    protected long scoreValue;

    public Enemy(String name, float x, float y, float width, float height, float speed, Color color, int maxHp) {
        super(x, y, width, height, speed, color);
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    public static boolean takeDamage(int damage) {
        boolean wasAlive = isAlive();
        this.hp -= damage;
        if (this.hp < 0) {
            this.hp = 0;
        }
        System.out.println(name + " took " + damage + " damage! HP: " + this.hp + "/" + this.maxHp);

        // Soal 9: Panggil destroy() jika HP habis (0)
        if (wasAlive && this.hp == 0) {
            System.out.println(name + " was defeated!");

            AudioManager.getInstance().playEnemyDeathSfx();

            destroy();
            return true;
        }
        return false;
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

    // Method getter yang dibutuhkan oleh Test.java
    public static long getScoreValue() {
        return scoreValue;
    }
}
