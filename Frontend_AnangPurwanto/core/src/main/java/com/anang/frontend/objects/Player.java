package com.anang.frontend.objects;

// Import Tambahan untuk Modul 4 (Soal 10)
import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.objects.BulletType;

import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.systems.AssetManager;
import com.anang.frontend.systems.AudioManager;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.systems.EntityFactory;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class Player extends GameObject {
    public String name;
    public int hp;
    public int power;
    public int spellCards;
    public long score;
    private int currentDir = 0;
    private ShootingPattern shootingPattern;

    public Player(String name, int hp, int power, int spellCards) {
        super(280, 40, 32f, 48f, 200f, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;
    }

    public Player(float x, float y, String name, int hp, int power, int spellCards) {
        super(x, y, 32f, 48f, 200f, Color.RED);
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

    // ==========================================
    // SOAL 10 (MODUL 4): Method shootBullet()
    // ==========================================
    public Bullet shootBullet() {
        int damage = 10 + power;
        System.out.println(name + " shoots bullet dealing " + damage + " DMG!");
        AudioManager.getInstance().playShootSfx();
        return EntityFactory.createPlayerBullet(x + width / 2f - 8f, y + height, damage);
    }

    public void shootBullet(BulletManager bulletManager) {
        if (bulletManager == null) return;
        if (shootingPattern != null) {
            shootingPattern.execute(x + width / 2f - 8f, y + height, bulletManager, true);
        } else {
            bulletManager.spawnPlayerBullet(x + width / 2f - 8f, y + height, 0f, 400f, 25);
        }
    }

    @Override
    public Rectangle getCoreHitbox() {
        return new Rectangle(x + (width / 2f) - 4f, y + (height / 2f) - 4f, 8f, 8f);
    }

    @Override
    public Rectangle getGrazeHitbox() {
        return new Rectangle(x, y, width, height);
    }

    @Override
    public void update(float delta) {
        super.update(delta);

        float dx = 0;
        if (Gdx.input != null) {
            // Cek input W / UP → y += speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.W)) {
                this.y += this.speed * delta;
            }
            // Cek input S / DOWN → y -= speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.S)) {
                this.y -= this.speed * delta;
            }
            // Cek input A / LEFT → x -= speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.A)) {
                this.x -= this.speed * delta;
                dx -= 1;
            }
            // Cek input D / RIGHT → x += speed * delta
            if (Gdx.input.isKeyPressed(Input.Keys.D)) {
                this.x += this.speed * delta;
                dx += 1;
            }
        }
        updateAnimationState(dx);
    }

    private void updateAnimationState(float dx) {
        AssetManager assets = AssetManager.getInstance();
        if (dx < 0) {
            // TODO:
            // 1. Lanjutkan perubahan hanya jika currentDir bukan -1.
            // 2. Ubah currentDir menjadi -1.
            // 3. Ambil animasi "player_left" melalui assets.getAnimation(...).
            //    Simpan pada variabel lokal bertipe Animation<TextureRegion> bernama anim.
            // 4. Jika anim tidak null, pasang anim melalui setAnimation(...).
            if (currentDir != -1) {
                currentDir = -1;
                Animation<TextureRegion> anim = assets.getAnimation("player_left");
                if (anim != null) {
                    setAnimation(anim);
                }
            }
        } else if (dx > 0) {
            // TODO:
            // 1. Lanjutkan perubahan hanya jika currentDir bukan 1.
            // 2. Ubah currentDir menjadi 1.
            // 3. Ambil animasi "player_right" melalui assets.getAnimation(...).
            //    Simpan pada variabel lokal bertipe Animation<TextureRegion> bernama anim.
            // 4. Jika anim tidak null, pasang anim melalui setAnimation(...).
            if (currentDir != 1) {
                currentDir = 1;
                Animation<TextureRegion> anim = assets.getAnimation("player_right");
                if (anim != null) {
                    setAnimation(anim);
                }
            }

        } else {
            if (currentDir != 0) {
                currentDir = 0;
                // Perbaikan: Ubah dari "player_right" menjadi "player_idle"
                Animation<TextureRegion> anim = assets.getAnimation("player_idle");
                if (anim != null) {
                    setAnimation(anim);
                }
            }
        }
    }

    @Override
    public void onCollision(Collidable other) {
        if (other instanceof Item) {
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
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

    public ShootingPattern getShootingPattern() {
        return shootingPattern;
    }

    public void setShootingPattern(ShootingPattern shootingPattern) {
        this.shootingPattern = shootingPattern;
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
        ItemType type = item.getItemTypeEnum();
        if (type != null) {
            switch (type) {
                case POWER -> {
                    this.power += type.getPowerBonus();
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected POWER item! Power increased to " + this.power);
                }
                case POINT -> {
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected POINT item!");
                }
                case BOMB -> {
                    this.spellCards += 1;
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected BOMB item! SpellCards: " + this.spellCards);
                }
                case LIFE -> {
                    this.hp += 20;
                    addScore(item.getScoreValue());
                    System.out.println(name + " collected LIFE item! HP: " + this.hp);
                }
            }
        } else {
            addScore(item.getScoreValue());
            System.out.println(name + " collected " + item.getItemType() + "!");
        }

        AudioManager.getInstance().playItemSfx();

        // TODO: Tandai item ini sebagai destroyed agar nanti dihapus oleh Iterator
        // Panggil method destroy() milik item di sini!
        item.destroy();
    }
}
