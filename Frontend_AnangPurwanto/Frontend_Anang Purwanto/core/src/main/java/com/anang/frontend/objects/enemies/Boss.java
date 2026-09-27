package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.Collidable;
import com.anang.frontend.objects.Player;
import com.badlogic.gdx.graphics.Color;

/*
 * Penjelasan Tipe Inheritance (Soal 7):
 * Tipe inheritance yang terbentuk dari GameObject -> Enemy -> Fairy/Boss adalah
 * Multilevel Inheritance combined with Hierarchical Inheritance.
 * - Multilevel: Fairy/Boss mewarisi Enemy, dan Enemy mewarisi GameObject.
 * - Hierarchical: GameObject diturunkan ke banyak subclass (Player, Enemy, Item),
 *   dan Enemy diturunkan ke Fairy dan Boss.
 */
public class Boss extends Enemy {
    // Soal 7a: Constructor Posisi Default
    public Boss(String name, int hp) {
        super(380, 400, 48, 48, Color.BLUE, name, hp, 5000L);
    }

    // Soal 7b: Constructor Posisi Custom
    public Boss(float x, float y, String name, int hp) {
        super(x, y, 48, 48, Color.BLUE, name, hp, 5000L);
    }

    @Override
    public void onCollision(Collidable other) {
        // TODO: Cek apakah other yang diterima method ini adalah Player
        if (other instanceof Player) {
            // TODO: Cetak "Player touches boss"
            System.out.println("Player touches boss");
        }

    }
}
