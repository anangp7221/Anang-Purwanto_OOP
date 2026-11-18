package com.anang.frontend.systems;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;

import java.util.ArrayList;
import java.util.List;

public class CollisionReferee {
    private int defeatCounter = 0;
    private int itemDropCount = 0;

    public void resolveCollisions(Player player, List<GameObject> entities, BulletManager bulletManager) {
        if (player == null || entities == null || bulletManager == null) return;

        List<GameObject> newDrops = new ArrayList<>();

        // 1. Evaluasi bullet Pemain vs Musuh
        List<Bullet> pBullets = bulletManager.getActivePlayerBullets();
        for (Bullet bullet : pBullets) {
            if (bullet.isDestroyed()) continue;
            for (GameObject entity : entities) {
                if (entity instanceof Enemy enemy && !enemy.isDestroyed()) {
                    if (bullet.getShotHitbox().overlaps(enemy.getShotHitbox())) {
                        bullet.destroy();
                        if (enemy.isDamageable()) {
                            boolean defeated = enemy.takeDamage(bullet.getDamage());
                            if (defeated) {
                                player.addScore(enemy.getScoreValue());
                                ItemType dropType = null;
                                if (enemy.getItemDrop() != null) {
                                    dropType = enemy.getItemDrop();
                                } else if (defeatCounter++ % 3 == 0) {
                                    dropType = (itemDropCount++ % 2 == 0) ? ItemType.POWER : ItemType.POINT;
                                }
                                if (dropType != null) {
                                    Item drop = EntityFactory.createItem(enemy.getX(), enemy.getY(), dropType);
                                    newDrops.add(drop);
                                    System.out.println("[CollisionReferee] Defeated " + enemy.getName() + "! Dropped " + dropType + " item at (" + enemy.getX() + ", " + enemy.getY() + ")");
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }

        // 2. Evaluasi bullet Musuh vs Pemain (Core Hit vs Graze Hit dengan sistem invulnerable & life stock)
        List<Bullet> eBullets = bulletManager.getActiveEnemyBullets();
        for (Bullet bullet : eBullets) {
            if (bullet.isDestroyed()) continue;

            // Ganti player.isAlive() dengan !player.isDestroyed()
            if (!player.isDestroyed()) {
                // Priority A: Direct Core Hitbox Collision
                if (bullet.getCoreHitbox().overlaps(player.getCoreHitbox())) {
                    if (!player.isInvulnerable()) {
                        System.out.println("[CollisionReferee] CORE HIT! Enemy Bullet hit " + player.getName() + " for " + bullet.getDamage() + " DMG!");
                        bullet.destroy();
                        player.takeDamage(100, bulletManager, entities);
                        break;
                    }
                }
                // Priority B: Graze Hitbox Collision
                else if (!bullet.hasBeenGrazed() && bullet.getCoreHitbox().overlaps(player.getGrazeHitbox())) {
                    bullet.setGrazed(true);
                    player.addGraze();
                    System.out.println("[CollisionReferee] GRAZE! " + player.getName() + " grazed an enemy bullet (+50 pts)!");
                }
            }
        }

        // 3. Evaluasi Pemain vs Item dan Kontak Fisik Musuh
        for (GameObject entity : entities) {
            if (entity.isDestroyed()) continue;

            if (entity instanceof Item item) {
                if (item.getCoreHitbox().overlaps(player.getCoreHitbox()) || item.getCoreHitbox().overlaps(player.getGrazeHitbox())) {
                    player.collectItem(item);
                }
            } else if (entity instanceof Enemy enemy && enemy.isCollidable()) {
                if (player.getCoreHitbox().overlaps(enemy.getCoreHitbox())) {
                    if (!player.isInvulnerable()) {
                        System.out.println("[CollisionReferee] CORE COLLISION! Player collided with " + enemy.getName() + "!");
                        player.takeDamage(100, bulletManager, entities);
                    }
                }
            }
        }

        entities.addAll(newDrops);
    }
}
