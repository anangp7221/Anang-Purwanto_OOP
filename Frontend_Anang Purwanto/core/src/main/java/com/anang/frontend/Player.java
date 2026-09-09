package com.anang.frontend;

import com.badlogic.gdx.graphics.Color;

public class Player extends GameObject {
    // Atribut spesifik Player
    public String name;
    public int hp;
    public int power;
    public int spellCards;
    public long score;

    // Constructor 1: Posisi Default (Soal 4a)
    public Player(String name, int hp, int power, int spellCards) {
        super(280, 40, 32, 32, 0, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;
    }

    // Constructor 2: Posisi Custom (Soal 4b)
    public Player(float x, float y, String name, int hp, int power, int spellCards) {
        super(x, y, 32, 32, 0, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;
    }

    // Method takeDamage dengan damage sebagai parameter
    public void takeDamage(int damage) {
        // 1. Kurangi hp sebesar nilai damage
        this.hp -= damage;

        // 2. HP tidak boleh bernilai negatif
        if (this.hp < 0) {
            this.hp = 0;
        }

        // 3 & 4. Cek sisa HP
        if (this.hp > 0) {
            System.out.println(this.name + " took " + damage + " damage! Remaining HP: " + this.hp);
        } else {
            System.out.println(this.name + " is defeated.");
        }
    }

    // Method shoot
    public void shoot(Enemy target) {
        // 1. Buat int damage = power + 10
        int damage = this.power + 10;

        // 2. Tampilkan informasi penembakan
        System.out.println(this.name + " shoots " + target.name + " dealing " + damage + " DMG!");

        // 3. Panggil takeDamage milik Enemy
        target.takeDamage(damage);
    }

    // Method isAlive
    public boolean isAlive() {
        return this.hp > 0;
    }

    // Method addScore (Soal 10)
    public void addScore(long points) {
        if (points > 0) {
            this.score += points;
        }
    }
}
