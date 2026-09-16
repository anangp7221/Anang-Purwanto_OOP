package com.anang.frontend.objects;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

// Soal 3: Tambahkan implements Collidable
public abstract class GameObject implements Collidable {
    // Soal 1: Attributes dengan modifier protected
    protected float x;
    protected float y;
    protected float width;
    protected float height;
    protected float speed;
    protected Color color;

    // Soal 2: Constructor
    public GameObject(float x, float y, float width, float height, float speed, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        this.color = color;
    }

    // Getters & Setters (dengan perbaikan typo)
    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y; // Diberbaiki dari return x
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        if (width > 0) this.width = width;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        if (height > 0) this.height = height;
    }

    public float getSpeed() {
        return speed; // Diberbaiki dari return height
    }

    public void setSpeed(float speed) {
        if (speed >= 0) this.speed = speed;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) { // Diberbaiki nama method dari setX
        this.color = color;
    }

    // ==========================================
    // IMPLEMENTASI INTERFACE COLLIDABLE (MODUL 3)
    // ==========================================

    // Soal 4: Core Hitbox (sesuai ukuran x, y, width, height)
    @Override
    public Rectangle getCoreHitbox() {
        return new Rectangle(this.x, this.y, this.width, this.height);
    }

    // Soal 5: Graze Hitbox (10px lebih besar di setiap sisi)
    @Override
    public Rectangle getGrazeHitbox() {
        return new Rectangle(this.x - 10, this.y - 10, this.width + 20, this.height + 20);
    }

    // Soal 6: Base collision handler (default kosong)
    @Override
    public void onCollision(Collidable other) {
        // Kosong secara sengaja
    }

    // Soal 3 (Modul 2): Method update & render
    public void update(float delta) {
        // Kosong secara sengaja
    }

    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(this.color);
        shapeRenderer.rect(this.x, this.y, this.width, this.height);
    }
}
