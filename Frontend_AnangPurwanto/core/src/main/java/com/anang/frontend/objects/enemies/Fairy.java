package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.Collidable;
import com.anang.frontend.objects.Player;
import com.badlogic.gdx.graphics.Color;

public class Fairy extends Enemy {
    // Soal 6a: Constructor Posisi Default (8 parameter)
    public Fairy(String name, int hp) {
        super(name, 150f, 380f, 24f, 24f, 50f, Color.PINK, hp);
    }

    // Soal 6b: Constructor Posisi Custom (8 parameter)
    public Fairy(float x, float y, String name, int hp) {
        super(name, x, y, 24f, 24f, 50f, Color.PINK, hp);
    }

    @Override
    public void onCollision(Collidable other) {
        if (other instanceof Player) {
            System.out.println("Player touches fairy");
        }
    }
}
