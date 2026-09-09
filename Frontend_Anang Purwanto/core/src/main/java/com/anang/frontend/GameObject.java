package com.anang.frontend;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public abstract class GameObject {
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

    // Soal 3: Method update & render
    /*
     * Penjelasan: Method update() dibiarkan kosong (bukan abstract) agar subclass yang tidak
     * membutuhkan pergerakan/logika otomatis (seperti Player atau static object) tidak wajib
     * meng-override method ini. Hanya subclass yang membutuhkan logika pergerakan spesifik
     * (seperti Item) yang perlu meng-overridenya.
     */
    public void update(float delta) {
        // Kosong secara sengaja
    }

    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(this.color);
        shapeRenderer.rect(this.x, this.y, this.width, this.height);
    }
}
