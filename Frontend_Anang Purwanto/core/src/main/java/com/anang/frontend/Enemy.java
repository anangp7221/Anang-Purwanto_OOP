package com.anang.frontend;

public class Enemy {
    // Attributes (+) public - Soal 3
    public String name;
    public int hp;
    public int maxHp;

    // Constructor - Soal 4
    public Enemy(String name, int hp) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp; // maxHp diisi dengan nilai HP awal
    }
}
