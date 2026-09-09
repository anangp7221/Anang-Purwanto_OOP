package com.anang.frontend;

import com.badlogic.gdx.graphics.Color;

public class Fairy extends Enemy {
    // Soal 6a: Constructor Posisi Default
    public Fairy(String name, int hp) {
        super(150, 380, 24, 24, Color.PINK, name, hp, 500L);
    }

    // Soal 6b: Constructor Posisi Custom
    public Fairy(float x, float y, String name, int hp) {
        super(x, y, 24, 24, Color.PINK, name, hp, 500L);
    }
}
