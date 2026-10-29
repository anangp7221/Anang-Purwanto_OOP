package com.anang.frontend.systems;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CollisionReferee {
    public void resolveCollisions(Player player, List<GameObject> entities, BulletManager bulletManager) {
        if (player == null || entities == null || bulletManager == null) return;

        List<GameObject> newDrops = new ArrayList<>();

        // 1. Evaluasi bullet Pemain vs Musuh
        // TODO Kode Soal 3:
        // - Lakukan loop untuk setiap bullet yang ada di dalam list ActivePlayerBullets.
        //   - Jika bullet itu sudah dihancurkan, lewati (continue)
        //
        //   - Lakukan loop untuk setiap entity di dalam entities: (HINT: variabel `entities` ada parameter di atas)
        //     - Cek apakah entity merupakan instance dari Enemy enemy dan belum hancur.
        //     - Jika ya, cek apakah Core Hitbox bullet bertabrakan dengan Core Hitbox musuh.
        //     - Jika bertabrakan:
        //       1. Beri damage ke musuh: boolean defeated = enemy.takeDamage(bullet.getDamage());
        //       2. Jika musuh terbunuh (defeated):
        //          - Tambahkan skor (scoreValue) musuh ke player.
        //          - Buat item drop POWER melalui factory di koordinat x, y musuh itu mati.
        //            lalu masukkan item tersebut ke dalam list newDrops
        //       3. Tandai bullet hancur agar nanti didaur ulang oleh BulletManager
        List<Bullet> pBullets = bulletManager.getActivePlayerBullets();
        for (Bullet bullet : pBullets) {
            if (bullet.isDestroyed()) continue;
            for (GameObject entity : entities) {
                (entity instanceof Enemy Enemy && !Enemy.isDestroyed()) {
                    if (bullet.getCoreHitbox().overlaps(Enemy.getCoreHitbox())) {
                        boolean defeated = Enemy.takeDamage(bullet.getDamage());
                        bullet.destroy();

                        if (defeated) {
                            player.addScore(Enemy.getScoreValue());
                            Component enemy;
                            Item powerItem = EntityFactory.createItem(Enemy.getX(), Enemy.getY(), ItemType.POWER);
                            newDrops.add(powerItem);
                        }
                        break;
                    }
                }
            }
        }

        // 2. Evaluasi bullet Musuh vs Pemain (Core Hit vs Graze Hit)
        // TODO Kode Soal 4:
        // - Lakukan loop untuk setiap bullet yang di dalam ActiveEnemyBullets.
        //   - Jika bullet itu sudah dihancurkan, lewati (continue)
        //
        //   - Cek jika player belum hancur (destroyed), maka:
        //
        //     - PRIORITAS 1: Core Hit (Pemain Tertembak)
        //       - Cek apakah Core Hitbox bullet bertabrakan dengan Core Hitbox player.
        //       - Jika YA:
        //         * Berikan damage ke pemain: player.takeDamage(bullet.getDamage())
        //         * Tandai bullet hancur/hancurkan bullet.
        //
        //     - PRIORITAS 2: Graze Hit (bullet Menyerempet Pemain)
        //       - Cek jika bullet BELUM pernah di-graze
        //         DAN Core Hitbox bullet menyentuh Graze Hitbox pemain.
        //       - Jika YA:
        //         * Tandai bullet sudah di-graze.
        //         * Berikan bonus skor graze ke pemain: player.addScore(50)
        List<Bullet> eBullets = bulletManager.getActiveEnemyBullets();
        if (player.isAlive()) {
            for (Bullet bullet : eBullets) {
                if (bullet.isDestroyed()) continue;

                if (bullet.getCoreHitbox().overlaps(player.getCoreHitbox())) {
                    player.takeDamage(bullet.getDamage());
                    bullet.destroy();
                } else if (!bullet.hasBeenGrazed() && bullet.getCoreHitbox().overlaps(player.getCoreHitbox())) {
                    bullet.setGrazed(true);
                    player.addScore(50);
                    System.out.println("[CollisionReferee] GRAZE! " + player.getName() + " grazed an enemy bullet!");
                }
            }
        }

        // 3. Evaluasi Pemain vs Item dan Kontak Fisik Musuh
        // TODO Kode Soal 5:
        // - Lakukan loop untuk setiap entity di dalam entities:
        //   - Jika entity itu sudah dihancurkan, lewati (continue)
        //
        //   - KASUS A: Pengumpulan Item
        //     - Cek apakah entity adalah instance dari Item item
        //     - Cek apakah Core Hitbox item bersentuhan dengan Core Hitbox ATAU Graze Hitbox pemain.
        //     - Jika YA: panggil player.collectItem(item)
        //
        //   - KASUS B: Kontak Fisik dengan Musuh
        //     - Cek apakah entity adalah instance dari Enemy enemy
        //     - Jika Core Hitbox pemain menabrak Core Hitbox musuh.
        //     - Jika YA: berikan damage tabrakan badan sebesar 10 ke pemain: player.takeDamage(10)
        for (GameObject entity : entities) {
            if (entity.isDestroyed()) continue;
            if (entity instanceof Item item) {
                if (item.getCoreHitbox().overlaps(player.getCoreHitbox()) || item.getCoreHitbox().overlaps(player.getGrazeHitbox())) {
                    player.collectItem(item);
                }
            } else if (entity instanceof Enemy enemy) {
                if (player.getCoreHitbox().overlaps(enemy.getCoreHitbox())) {
                    player.takeDamage(10);
                }
            }
        }

        entities.addAll(newDrops);
    }

}


