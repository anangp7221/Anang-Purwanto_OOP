package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.badlogic.gdx.graphics.Color;

public class Enemy extends GameObject {
    public String name;
    public int hp;
    public int maxHp;
    protected long scoreValue;

    public Enemy(String name, int hp) {
        super(200, 380, 24, 24, 0, Color.PINK);
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.scoreValue = 100L;
    }

    public Enemy(float x, float y, float width, float height, Color color, String name, int hp, long scoreValue) {
        super(x, y, width, height, 0, color);
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.scoreValue = scoreValue;
    }

    public String getName() { // Diberbaiki dari 'string'
        return name;
    }

    public void setName(String name) { // Diberbaiki dari 'string'
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = Math.max(0, maxHp); // Diberbaiki dari hp
    }

    public long getScoreValue() { // Diberbaiki dari int ke long
        return scoreValue;
    }

    public void setScoreValue(long scoreValue) {
        this.scoreValue = scoreValue;
    }

    public boolean takeDamage(int damage) {
        if (this.hp <= 0) {
            return false;
        }

        setHp(getHp() - damage);

        if (this.hp > 0) {
            System.out.println(this.name + " took " + damage + " damage! Remaining HP: " + this.hp);
            return false;
        } else {
            System.out.println(this.name + " is defeated.");
            return true;
        }
    }

    public void attack(Player player, int damage) {
        System.out.println(this.name + " unleashes bullet barrage on " + player.name + "!");
        player.takeDamage(damage);
    }
}
