package com.anang.frontend;

public class Player {
    public String name;
    public int hp;
    public int power;
    public int spellCards;
    public int damage;

    public Player(String name, int hp, int power, int spellCards) {
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.damage = damage;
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

public void shoot(Enemy target) {
    // 1. Buat int bernama damage yang dihitung dengan menambahkan power sebanyak 10.
    int damage = 10;

    // 2. Tampilkan informasi bahwa Player menembak Enemy dalam format: [name] shoots [TargetName] dealing [damage] DMG!
    System.out.println(this.name + " shoots " + Enemy.name + "dealing" + this.damage + "DMG!");

    // 3. Panggil method takeDamage() milik object Enemy.
}

public boolean isAlive() {
    // 1. Kembalikan true jika hp > 0 dan false jika sebaliknya
}
