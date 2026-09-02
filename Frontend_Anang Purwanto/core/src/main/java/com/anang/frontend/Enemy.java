package com.anang.frontend;

public class Enemy {
    // Attributes (+) public - Soal 3
    public String name;
    public int hp;
    public int maxHp;
    public int damage;

    // Constructor - Soal 4
    public Enemy(String name, int hp) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.damage = damage;// maxHp diisi dengan nilai HP awal
    }
}

public void takeDamage() {
    // 1. Kurangi hp sebesar nilai damage.
    this.health -= damage;

    // 2. HP tidak boleh bernilai negatif.

    // 3. Jika HP masih lebih dari 0, tampilkan HP yang tersisa dalam format: [PlayerName] took [damage] damage! Remaining HP: [hp]
    while (hp > 0) {
        System.out.println([this.name + "took " + this.damage + "damage, " + "Remaining HP: " this.hp);
    }

    // 4. Jika HP menjadi 0, tampilkan pesan bahwa Player telah dikalahkan.
    while (hp < 0) {
        System.out.println(this.name + " is defeated.");
    }
}

public void attack(Player player, int damage) {
    // 1. Tampilkan informasi bahwa Enemy menyerang Player dalam format: [EnemyName] unleashes bullet barrage on [PlayerName]!
    System.out.println(this.name + "unleashes bullet barrage on" + Player.name);

    // 2. Panggil takeDamage() milik Player menggunakan damage yang diberikan.
}
