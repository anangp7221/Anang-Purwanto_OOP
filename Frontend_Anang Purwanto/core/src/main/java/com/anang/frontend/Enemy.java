package com.anang.frontend;

import com.badlogic.gdx.graphics.Color;

public class Enemy extends GameObject {
    // Atribut spesifik Enemy
    public String name;
    public int hp;
    public int maxHp;
    protected long scoreValue; // Soal 5.3

    // Constructor Minimal (Soal 5a)
    public Enemy(String name, int hp) {
        super(200, 380, 24, 24, 0, Color.PINK);
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.scoreValue = 100L;
    }

    // Constructor Lengkap (Soal 5b)
    public Enemy(float x, float y, float width, float height, Color color, String name, int hp, long scoreValue) {
        super(x, y, width, height, 0, color);
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.scoreValue = scoreValue;
    }

    public string getName() {
        return name;
    }

    public void setName(string name) {
        this.name = name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = Math.max(0, hp);
    }

    public int getScoreValue() {
        return scoreValue;
    }

    public void setScoreValue(long scoreValue) {
        this.scoreValue = scoreValue;
    }

    // Method takeDamage yang mengembalikan boolean (Soal 10)
    public boolean takeDamage(int damage) {
        // Jika sudah mati sebelum dipanggil, kembalikan false
        setHp(getHp() - damage);

        if (this.hp < 0) {
            return false;
        }

        if (this.hp > 0) {
            System.out.println(this.name + " took " + damage + " damage! Remaining HP: " + this.hp);
        }

        if (this.hp == 0) {
            System.out.println(this.name + " is defeated.");
            return true;
        }
    }

    // Method attack
    public void attack(Player player, int damage) {
        // 1. Tampilkan informasi serangan
        System.out.println(this.name + " unleashes bullet barrage on " + player.name + "!");

        // 2. Panggil takeDamage milik Player
        player.takeDamage(damage);
    }
}
