package com.anang.frontend.systems;

import com.anang.frontend.objects.BulletType;
import com.anang.frontend.objects.bullets.Bullet;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.*;

public class BulletManager {
    private Queue<Bullet> playerBulletPool;
    private Queue<Bullet> enemyBulletPool;
    private List<Bullet> activePlayerBullets;
    private List<Bullet> activeEnemyBullets;

    public BulletManager() {
        this.playerBulletPool = new LinkedList<>();
        this.enemyBulletPool = new LinkedList<>();
        this.activePlayerBullets = new ArrayList<>();
        this.activeEnemyBullets = new ArrayList<>();
    }

    // Peminjaman bullet Pemain dari Pool (5 poin)
    public Bullet spawnPlayerBullet(float x, float y, float vx, float vy, int damage) {
        Bullet bullet;
        // TODO:
        // 1. Cek apakah playerBulletPool tidak kosong.
        //    Kalau ya, poll dari pool. Kalau tidak, buat baru menggunakan Factory.
        // 2. Re-initialize bullet.
        // 3. Tambahkan bullet ke dalam daftar activePlayerBullets.
        // 4. Kembalikan instance bullet tersebut.
        if (!playerBulletPool.isEmpty()) {
            bullet = playerBulletPool.poll();
            bullet.init(x, y, vx, vy, BulletType.DEFAULT, damage, true);
        } else {
            bullet = EntityFactory.createPlayerBullet(x, y, damage);
            bullet.init(x, y, vx, vy, BulletType.DEFAULT, damage, true);
        }
        activePlayerBullets.add(bullet);
        return bullet;
    }

    // Peminjaman bullet Musuh dari Pool (5 poin)
    public Bullet spawnEnemyBullet(float x, float y, float vx, float vy, int damage) {
        Bullet bullet;
        // TODO:
        // 1. Cek apakah enemyBulletPool tidak kosong:
        //    Kalau ya, poll dari pool. Kalau tidak, buat baru menggunakan Factory.
        // 2. Re-initialize bullet.
        // 3. Tambahkan bullet ke dalam daftar activeEnemyBullets
        // 4. Kembalikan instance bullet tersebut
        if (!enemyBulletPool.isEmpty()) {
            bullet = enemyBulletPool.poll();
            bullet.init(x, y, vx, vy, BulletType.DEFAULT, damage, false);
        } else {
            bullet = EntityFactory.createEnemyBullet(x, y, damage);
            bullet.init(x, y, vx, vy, BulletType.DEFAULT, damage, false);
        }
        activeEnemyBullets.add(bullet);
        return bullet;
    }

    public void update(float delta, float screenWidth, float screenHeight) {
        // 1. Daur ulang & pergerakan bullet pemain (5 poin)
        // TODO:
        // - Copy-paste loop iterator yang ada di updateAndClean() di Main.java
        // - Ubah class yang di-referensikan oleh iterator sebagai `Bullet` daripada T
        //   dan ganti list yang direferensikan menjadi activePlayerBullets
        // - Ganti pengecekannya menjadi apakah bullet berada di luar layar
        //   ATAU bullet sudah ditandai hancur
        //   - Jika YA:
        //     * Tandai bullet sebagai hancur (destroy)
        //     * Hapus bullet dari daftar bullet aktif secara aman
        //     * Kembalikan bullet ke antrean pool
        java.util.Iterator<Bullet> playerIter = activePlayerBullets.iterator();
        while (playerIter.hasNext()) {
            Bullet bullet = playerIter.next();
            bullet.update(delta);
            if (bullet.isOffScreen(screenWidth, screenHeight) || bullet.isDestroyed()) {
                bullet.destroy();
                playerIter.remove();
                playerBulletPool.offer(bullet);
            }
        }

        // 2. Daur ulang & pergerakan bullet musuh (5 poin)
        // TODO:
        // - Lakukan prosedur yang sama persis seperti di atas terhadap activeEnemyBullets
        // - bullet musuh yang keluar layar atau hancur dikembalikan ke enemyBulletPool via offer()
        java.util.Iterator<Bullet> enemyIter = activeEnemyBullets.iterator();
        while (enemyIter.hasNext()) {
            Bullet bullet = enemyIter.next();
            bullet.update(delta);
            if (bullet.isOffScreen(screenWidth, screenHeight) || bullet.isDestroyed()) {
                bullet.destroy();
                enemyIter.remove();
                enemyBulletPool.offer(bullet);
            }
        }
    }

    public void render(SpriteBatch batch) {
        for (Bullet b : activePlayerBullets) {
            if (!b.isDestroyed()) b.render(batch);
        }
        for (Bullet b : activeEnemyBullets) {
            if (!b.isDestroyed()) b.render(batch);
        }
    }

    public List<Bullet> getActivePlayerBullets() {
        return activePlayerBullets;
    }

    public List<Bullet> getActiveEnemyBullets() {
        return activeEnemyBullets;
    }

    public int getPlayerPoolSize() {
        return playerBulletPool.size();
    }

    public int getEnemyPoolSize() {
        return enemyBulletPool.size();
    }
}
