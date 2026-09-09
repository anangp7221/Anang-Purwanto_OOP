package com.anang.frontend;

import com.badlogic.gdx.graphics.Color;

public class Item extends GameObject {
    private String itemType;
    private long scoreValue;

    // Soal 8a: Constructor Minimal
    public Item(float x, float y, String itemType) {
        super(x, y, 16, 16, 100f, Color.WHITE);
        this.itemType = itemType;
        this.scoreValue = 1000L;
    }

    // Soal 8b: Constructor Ukuran & Kecepatan Custom
    public Item(float x, float y, float width, float height, float speed, String itemType) {
        super(x, y, width, height, speed, Color.WHITE);
        this.itemType = itemType;
        this.scoreValue = 1000L;
    }

    // Soal 8c: Constructor Paling Lengkap
    public Item(float x, float y, float width, float height, float speed, String itemType, long scoreValue) {
        super(x, y, width, height, speed, Color.WHITE);
        this.itemType = itemType;
        this.scoreValue = scoreValue;
    }

    // Soal 9: Override update
    /*
     * Penjelasan: Method update perlu di-override karena Item memiliki mekanisme pergerakan
     * pasif/otomatis (jatuh ke bawah seiring waktu/delta), sedangkan GameObject generik,
     * Player, dan Enemy digerakkan oleh kontrol pemain atau AI secara terpisah.
     */
    @Override
    public void update(float delta) {
        this.y -= this.speed * delta;
    }
}
