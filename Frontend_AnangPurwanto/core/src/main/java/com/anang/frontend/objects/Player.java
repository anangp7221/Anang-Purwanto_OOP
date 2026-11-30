package com.anang.frontend.objects;

import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.objects.patterns.entityStrategy.FixedMovement;
import com.anang.frontend.objects.patterns.shootingStrategy.CompositeShootingPattern;
import com.anang.frontend.objects.patterns.shootingStrategy.FrontShot;
import com.anang.frontend.objects.patterns.shootingStrategy.HomingBulletMovement;
import com.anang.frontend.objects.patterns.shootingStrategy.SideShot;
import com.anang.frontend.objects.patterns.shootingStrategy.SpreadShot;
import com.anang.frontend.observers.GameObserver;
import com.anang.frontend.systems.AssetManager;
import com.anang.frontend.systems.AudioManager;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.systems.EntityFactory;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class Player extends EntityShooter {
    public String name;
    public int hp;
    private int lives = 3;
    public int power;
    public int spellCards;
    public long score;
    private int currentDir = 0;

    // Atribut untuk Modul 8 & 9
    private int grazeCount = 0;
    private boolean focused = false;
    private float shootCooldown = 5f / 60f; // 5 frame pada 60 FPS (12 tembakan/detik)
    private float shootTimer = shootCooldown;
    private float invulnerableTimer = 0f;
    private float homingCooldown = 30f / 60f;
    private float homingShootTimer = homingCooldown;
    private ShootingPattern mainShootingPattern;
    private ShootingPattern sideShootingPattern;

    // Observer list
    private List<GameObserver> observers = new ArrayList<>();

    // Terapkan Dynamic Strategy Swapping pada Player Reimu
    public void updatePowerStrategy() {
        float spreadAngle = focused ? 4f : 18f;
        float dualSpreadAngle = focused ? 3f : 12f;
        float sideHOffset = focused ? 8f : 24f;
        float sideVOffset = focused ? 16f : -16f;
        float leftAngle = focused ? 100f : 120f;
        float rightAngle = focused ? 80f : 60f;

        float normalSpeed = 720f;
        float homingSpeed = 500f;

        if (power < 8) {
            mainShootingPattern = new FrontShot(normalSpeed, 48);
            sideShootingPattern = null;
            homingCooldown = 30f / 60f;
        } else if (power < 16) {
            mainShootingPattern = new FrontShot(normalSpeed, 48);
            sideShootingPattern = new SideShot(homingSpeed, 14, sideHOffset, sideVOffset, leftAngle, rightAngle, true, new HomingBulletMovement(360f), "bullet_amulet_homing");
            homingCooldown = 30f / 60f;
        } else if (power < 32) {
            mainShootingPattern = new SpreadShot(normalSpeed, 2, dualSpreadAngle, 30, 8f, null, null, null);
            sideShootingPattern = new SideShot(homingSpeed, 14, sideHOffset, sideVOffset, leftAngle, rightAngle, true, new HomingBulletMovement(360f), "bullet_amulet_homing");
            homingCooldown = 30f / 60f;
        } else if (power < 48) {
            mainShootingPattern = new SpreadShot(normalSpeed, 3, spreadAngle, 26, 8f, null, null, null);
            sideShootingPattern = new SideShot(homingSpeed, 14, sideHOffset, sideVOffset, leftAngle, rightAngle, true, new HomingBulletMovement(360f), "bullet_amulet_homing");
            homingCooldown = 30f / 60f;
        } else if (power < 64) {
            mainShootingPattern = new SpreadShot(normalSpeed, 3, spreadAngle, 26, 8f, null, null, null);
            sideShootingPattern = new SideShot(homingSpeed, 12, sideHOffset, sideVOffset, leftAngle, rightAngle, true, new HomingBulletMovement(360f), "bullet_amulet_homing");
            homingCooldown = 15f / 60f;
        } else if (power < 80) {
            mainShootingPattern = new SpreadShot(normalSpeed, 3, spreadAngle, 26, 8f, null, null, null);
            sideShootingPattern = new CompositeShootingPattern(
                new SideShot(homingSpeed, 9, sideHOffset, sideVOffset, leftAngle, rightAngle, true, new HomingBulletMovement(360f), "bullet_amulet_homing"),
                new SideShot(homingSpeed, 12, sideHOffset + 4f, sideVOffset, leftAngle + 30f, rightAngle - 30f, true, new HomingBulletMovement(360f), "bullet_amulet_homing")
            );
            homingCooldown = 15f / 60f;
        } else if (power < 128) {
            mainShootingPattern = new SpreadShot(normalSpeed, 3, spreadAngle, 26, 8f, null, null, null);
            sideShootingPattern = new CompositeShootingPattern(
                new SideShot(homingSpeed, 8, sideHOffset, sideVOffset, leftAngle - 10f, rightAngle + 10f, true, new HomingBulletMovement(360f), "bullet_amulet_homing"),
                new SideShot(homingSpeed, 8, sideHOffset + 4f, sideVOffset, leftAngle + 10f, rightAngle - 10f, true, new HomingBulletMovement(360f), "bullet_amulet_homing")
            );
            homingCooldown = 15f / 60f;
        } else {
            mainShootingPattern = new SpreadShot(normalSpeed, 4, spreadAngle * 1.2f, 24, 16f, null, null, null);
            sideShootingPattern = new CompositeShootingPattern(
                new SideShot(homingSpeed, 8, sideHOffset, sideVOffset, leftAngle - 10f, rightAngle + 10f, true, new HomingBulletMovement(360f), "bullet_amulet_homing"),
                new SideShot(homingSpeed, 8, sideHOffset + 4f, sideVOffset, leftAngle + 10f, rightAngle - 10f, true, new HomingBulletMovement(360f), "bullet_amulet_homing"),
                new SideShot(homingSpeed, 8, sideHOffset + 8f, sideVOffset, leftAngle + 30f, rightAngle - 30f, true, new HomingBulletMovement(360f), "bullet_amulet_homing")
            );
            homingCooldown = 15f / 60f;
        }

        if (sideShootingPattern != null) {
            setShootingPattern(new CompositeShootingPattern(mainShootingPattern, sideShootingPattern));
        } else {
            setShootingPattern(mainShootingPattern);
        }
    }

    public Player(String name, int hp, int power, int spellCards) {
        super(200, 50, 32f, 48f, 240f, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;

        setMovementPattern(new FixedMovement());
        updatePowerStrategy();
    }

    public Player(float x, float y, String name, int hp, int power, int spellCards) {
        super(x, y, 32f, 48f, 240f, Color.RED);
        this.name = name;
        this.hp = hp;
        this.power = power;
        this.spellCards = spellCards;
        this.score = 0;

        setMovementPattern(new FixedMovement());
        updatePowerStrategy();
    }

    public Player(float x, float y, float width, float height, float speed, Color color) {
        super(x, y, width, height, speed, color);
        this.name = "Player";
        this.hp = 100;
        this.power = 15;
        this.spellCards = 3;
        this.score = 0;
    }

    public Bullet shootBullet() {
        int damage = 10 + power;
        System.out.println(name + " shoots bullet dealing " + damage + " DMG!");
        AudioManager.getInstance().playShootSfx();
        return EntityFactory.createPlayerBullet(x + width / 2f - 8f, y + height, damage);
    }

    @Override
    public void shootBullet(BulletManager bulletManager) {
        if (bulletManager == null) return;

        if (shootTimer >= shootCooldown) {
            if (shootingPattern != null) {
                shootingPattern.execute(x + width / 2f - 8f, y + height, bulletManager, true);
            } else {
                bulletManager.spawnPlayerBullet(x + width / 2f - 8f, y + height, 0f, 400f, 25);
            }
            shootTimer = 0f;
            AudioManager.getInstance().playShootSfx();
        }
    }

    @Override
    public Rectangle getCoreHitbox() {
        return new Rectangle(this.x + (this.width / 2f) - 4f, this.y + (this.height / 2f) - 4f, 8f, 8f);
    }

    @Override
    public Rectangle getGrazeHitbox() {
        return new Rectangle(this.x, this.y, this.width, this.height);
    }

    @Override
    public void update(float delta) {
        super.update(delta);
        shootTimer += delta;
        homingShootTimer += delta;

        if (shootTimer > 0.15f) {
            shootTimer = shootCooldown;
            homingShootTimer = homingCooldown;
        }

        if (invulnerableTimer > 0f) {
            invulnerableTimer -= delta;
            if (invulnerableTimer < 0f) invulnerableTimer = 0f;
        }
    }

    public void update(float delta, List<GameObject> entities, BulletManager bulletManager) {
        update(delta);
        if (bulletManager != null) {
            shootBullet(bulletManager);
        }
    }

    public void move(float dx, float dy) {
        float currentSpeed = focused ? speed * 0.5f : speed;
        this.x += dx * currentSpeed * Gdx.graphics.getDeltaTime();
        this.y += dy * currentSpeed * Gdx.graphics.getDeltaTime();
        clampToPlayfield();
        updateAnimationState(dx);
    }

    private void clampToPlayfield() {
        float minX = 32;
        float maxX = 416 - width;
        float minY = 16;
        float maxY = 464 - height;

        if (this.x < minX) this.x = minX;
        if (this.x > maxX) this.x = maxX;
        if (this.y < minY) this.y = minY;
        if (this.y > maxY) this.y = maxY;
    }

    private void updateAnimationState(float dx) {
        AssetManager assets = AssetManager.getInstance();
        if (dx < 0) {
            if (currentDir != -1) {
                currentDir = -1;
                Animation<TextureRegion> anim = assets.getAnimation("player_left");
                if (anim != null) {
                    setAnimation(anim);
                }
            }
        } else if (dx > 0) {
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
                Animation<TextureRegion> anim = assets.getAnimation("player_idle");
                if (anim != null) {
                    setAnimation(anim);
                }
            }
        }
    }

    public void useBomb(BulletManager bulletManager, List<GameObject> entities) {
        if (spellCards > 0) {
            spellCards--;
            notifySpellCardsChanged();
            invulnerableTimer = 5.0f;
            if (bulletManager != null) {
                bulletManager.clearEnemyBullets(entities);
            }
            System.out.println(name + " unleashes SPELL CARD (Fantasy Seal)! All enemy bullets cleared!");
        } else {
            System.out.println("No Spell Cards (Bombs) remaining!");
        }
    }

    public void useBomb(BulletManager bulletManager) {
        useBomb(bulletManager, null);
    }

    public void addGraze() {
        this.grazeCount++;
        addScore(50);
        notifyGrazeChanged();
    }

    public void addScore(long amount) {
        this.score += amount;
        notifyScoreChanged();
    }

    public void collectItem(Item item) {
        if (item == null) return;
        String type = item.getItemType();

        if (type != null) {
            if (type.equalsIgnoreCase("power")) {
                power = Math.min(128, power + 5);
                updatePowerStrategy();
                notifyPowerChanged();
            } else if (type.equalsIgnoreCase("point")) {
                addScore(1000);
            } else if (type.equalsIgnoreCase("bomb")) {
                spellCards++;
                notifySpellCardsChanged();
            } else if (type.equalsIgnoreCase("life")) {
                lives++;
                notifyLivesChanged();
            }
        }
        item.destroy();
    }

    public boolean isInvulnerable() {
        return invulnerableTimer > 0f;
    }

    public void takeDamage(int damage, BulletManager bulletManager, List<GameObject> entities) {
        if (isInvulnerable()) return;

        hp -= damage;
        notifyHpChanged();

        if (hp <= 0) {
            lives--;
            notifyLivesChanged();
            if (lives > 0) {
                hp = 100;
                invulnerableTimer = 3.0f;
                notifyHpChanged();
                System.out.println(name + " lost a life! Lives remaining: " + lives);
            } else {
                lives = 0;
                notifyLivesChanged();
                destroy();
                System.out.println(name + " was defeated! Game Over.");
            }
        }
    }

    public void takeDamage(int damage) {
        takeDamage(damage, null, null);
    }

    @Override
    public void render(SpriteBatch batch) {
        if (batch != null && active && !isDestroyed()) {
            if (invulnerableTimer > 0f) {
                boolean visible = ((int) (invulnerableTimer * 16)) % 2 == 0;
                if (!visible) return;
            }

            if (focused) {
                batch.setColor(1f, 1f, 1f, 0.5f);
            }
            super.render(batch);
            if (focused) {
                batch.setColor(1f, 1f, 1f, 1.0f);
            }
        }
    }

    public void renderFocusIndicator(ShapeRenderer shapeRenderer) {
        if (focused && shapeRenderer != null && active) {
            Rectangle core = getCoreHitbox();
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(Color.RED);
            shapeRenderer.circle(core.x + core.width / 2f, core.y + core.height / 2f, 4f);
            shapeRenderer.setColor(Color.WHITE);
            shapeRenderer.circle(core.x + core.width / 2f, core.y + core.height / 2f, 2f);
            shapeRenderer.end();
        }
    }

    // --- Method Tambahan untuk Kompatibilitas Test.java ---
    public int getSpellCards() {
        return this.spellCards;
    }

    public long getScore() {
        return this.score;
    }

    public void shoot(Enemy enemy) {
        if (enemy != null && !enemy.isDestroyed()) {
            int damage = 10 + power;
            enemy.takeDamage(damage);
            System.out.println(name + " shoots " + enemy.getName() + " dealing " + damage + " DMG!");
            if (enemy.isDestroyed()) {
                addScore(enemy.getScoreValue());
            }
        }
    }

    public void resetPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void resetGame() {
        this.hp = 100;
        this.lives = 3;
        this.power = 15;
        this.spellCards = 3;
        this.score = 0;
        this.grazeCount = 0;
        this.invulnerableTimer = 0f;
        this.active = true;
        updatePowerStrategy();
        notifyHpChanged();
        notifyLivesChanged();
        notifyPowerChanged();
        notifySpellCardsChanged();
        notifyScoreChanged();
        notifyGrazeChanged();
    }

    public boolean isFocused() { return focused; }
    public void setFocused(boolean focused) { this.focused = focused; }
    public int getGrazeCount() { return grazeCount; }
    public int getHp() { return hp; }
    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
        notifyHpChanged();
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getPower() { return power; }
    public void setPower(int power) {
        this.power = power;
        updatePowerStrategy();
        notifyPowerChanged();
    }

    // --- Notifikasi Observer ---
    public void addObserver(GameObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }

    private void notifyHpChanged() {
        for (GameObserver obs : observers) obs.onHpChanged(hp);
    }

    private void notifyLivesChanged() {
        for (GameObserver obs : observers) obs.onLivesChanged(lives);
    }

    private void notifyPowerChanged() {
        for (GameObserver obs : observers) obs.onPowerChanged(power);
    }

    private void notifySpellCardsChanged() {
        for (GameObserver obs : observers) obs.onSpellCardsChanged(spellCards);
    }

    private void notifyScoreChanged() {
        for (GameObserver obs : observers) obs.onScoreChanged(score);
    }

    private void notifyGrazeChanged() {
        for (GameObserver obs : observers) obs.onGrazeChanged(grazeCount);
    }
}
