package com.anang.frontend.objects;

import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;

public class Player extends GameObject {
    public String name;
    public int hp;
    public int power;
    public int spellCards;
    public long score;

    public Player(String name, int hp, int power, int spellCards) {
        super(280, 40, 32, 32, 0, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;
    }

    public Player(float x, float y, String name, int hp, int power, int spellCards) {
        super(x, y, 32, 32, 0, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;
    }

    // Constructor tambahan untuk mendukung instantiasi di Main.java
    public Player(float x, float y, float width, float height, float speed, Color color) {
        super(x, y, width, height, speed, color);
        this.name = "Player";
        this.hp = 100;
        this.power = 15;
        this.spellCards = 3;
        this.score = 0;
    }

    @Override
    public void update(float delta) {
        if (Gdx.input != null) {
            // TODO: Cek input W / UP   → y += speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.W)) {
                this.y += this.speed * delta;
            }
            // TODO: Cek input S / DOWN → y -= speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.S)) {
                this.y -= this.speed * delta;
            }
            // TODO: Cek input A / LEFT → x -= speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.A)) {
                this.x -= this.speed * delta;
            }
            // TODO: Cek input D / RIGHT → x += speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.D)) {
                this.x += this.speed * delta;
            }
        }
    }

    @Override
    public void onCollision(Collidable other) {
        // TODO: Cek apakah other yang diterima method ini adalah Item
        if (other instanceof Item) {
            // TODO: Cetak "Player touches items" lalu panggil collectItem((Item) other)
            System.out.println("Player touches items");
            collectItem((Item) other);
        }
    }


    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    public String getName() { // Diberbaiki dari 'string'
        return name;
    }

    public void setName(String name) { // Diberbaiki dari 'string'
        this.name = name;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public int getSpellCards() {
        return spellCards;
    }

    public void setSpellCards(int spellCards) {
        this.spellCards = spellCards;
    }

    public long getScore() {
        return score;
    }

    public void takeDamage(int damage) {
        setHp(getHp() - damage);

        if (this.hp > 0) {
            System.out.println(this.name + " took " + damage + " damage! Remaining HP: " + this.hp);
        } else {
            System.out.println(this.name + " is defeated.");
        }
    }

    public void shoot(Enemy target) {
        int damage = 10 + getPower();
        System.out.println(getName() + " shoots " + target.getName() + " dealing " + damage + " DMG!");
        target.takeDamage(damage);
    }

    public boolean isAlive() {
        return this.hp > 0;
    }

    public void addScore(long points) {
        if (points > 0) {
            this.score += points;
            System.out.println(getName() + " gained " + points + " pts! Total Score: " + this.score);
        }
    }

    public void collectItem(Item item) {
        System.out.println(getName() + " collected " + item.getItemType() + "!");
        if (item.getScoreValue() > 0) {
            addScore(item.getScoreValue());
        }
    }

    public void collectItem(Item item) {
        ItemType type = item.getItemTypeEnum();
        if (type != null) {
            switch (type) {
                case POWER -> {
                    // 1. Tambahkan power sebesar type.getPowerBonus() lewat this.power
                    this.power += type.getPowerBonus();
                    // 2. Tambahkan score sebesar item.getScoreValue() lewat addScore() (addScore() sudah otomatis mencetak "gained X pts!")
                    // 3. Cetak: [name] collected POWER item! Power increased to [power]
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected POWER item! Power increased to " + this.power);
                }
                case POINT -> {
                    // 1. Tambahkan score sebesar item.getScoreValue() lewat addScore()
                    // 2. Cetak: [name] collected POINT item!
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected POINT item!");
                }
                case BOMB -> {
                    // 1. Tambahkan spellCards sebesar 1
                    this.spellCards += 1;
                    // 2. Tambahkan score sebesar item.getScoreValue() lewat addScore()
                    // 3. Cetak: [name] collected BOMB item! SpellCards: [spellCards]
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected BOMB item! SpellCards:" + this.spellCards);
                }
                case LIFE -> {
                    // 1. Tambahkan hp sebesar 20
                    this.hp += 20;
                    // 2. Tambahkan score sebesar item.getScoreValue() lewat addScore()
                    // 3. Cetak: [name] collected LIFE item! HP: [hp]
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected LIFE item! HP:" + this.hp);
                }
            }
        } else {
            addScore(item.getScoreValue());
            System.out.println(name + " collected " + item.getItemType() + "!");
        }
    }
}
