package com.anang.frontend.systems;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.BulletType;
import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;

import static com.anang.frontend.objects.BulletType.AMULET;

public class EntityFactory {

    public static Player createPlayer(float x, float y, String name, int hp, int power, int spellCards) {
        Player player = new Player(x, y, name, hp, power, spellCards);
        Animation<TextureRegion> anim = AssetManager.getInstance().getAnimation("player_idle");
        player.setAnimation(anim);
        return player;
    }

    public static Boss createBoss(float x, float y, String name, int hp) {
        Boss boss = new Boss(x, y, name, hp);
        Animation<TextureRegion> idleanim = AssetManager.getInstance().getAnimation("boss_idle");
        boss.setAnimation(idleanim);
        return boss;
    }

    public static Fairy createFairy(float x, float y, String name, int hp) {
        Fairy fairy = new Fairy(x, y, name, hp);
        Animation<TextureRegion> idleanim = AssetManager.getInstance().getAnimation("fairy_idle_red");
        fairy.setAnimation(idleanim);
        return fairy;
    }

    public static Fairy createFairy(float x, float y, String name, int hp, String keyString) {
        Fairy fairy = new Fairy(x, y, name, hp);
        Animation<TextureRegion> idleanim = AssetManager.getInstance().getAnimation(keyString);
        fairy.setAnimation(idleanim);
        return fairy;
    }

    public static Item createItem(float x, float y, ItemType itemType) {
        Item item = new Item(x, y, itemType);
        String key = switch (itemType) {
            case POWER -> "item_power";
            case POINT -> "item_point";
            case BOMB  -> "item_bomb";
            case LIFE  -> "item_life";
        };
        TextureRegion sprite = AssetManager.getInstance().getTextureRegion(key);
        item.setSprite(sprite);
        return item;
    }

    public static Bullet createEnemyBullet(float x, float y, int damage, String spriteKey) { // Tambahin String spriteKey sebagai parameter
        String key = (spriteKey != null) ? spriteKey : "bullet_danmaku"; // Tambahkan variabel String lokal key
        TextureRegion sprite = AssetManager.getInstance().getTextureRegion(key); // Ganti "bullet_danmaku" menjadi key tadi
        Bullet bullet = new Bullet(x, y, 0f, BulletType.DANMAKU, damage);
        bullet.setSprite(sprite);
        return bullet;
    }

    public static Bullet createEnemyBullet(float x, float y, int damage) {
        return createEnemyBullet(x, y, damage, "bullet_danmaku");
    }

    public static Bullet createPlayerBullet(float x, float y, int damage, String spriteKey) {
        // TODO 1: Ambil TextureRegion untuk spriteKey melalui getTextureRegion dari
        // AssetManager.getInstance(), lalu masukkan ke variabel lokal `sprite`.
        TextureRegion sprite = AssetManager.getInstance().getTextureRegion(spriteKey);

        // TODO 2:
        // Buat Bullet baru dengan x, y, BulletType.AMULET, dan damage;
        // simpan pada variabel lokal `bullet`.
        Bullet bullet = new Bullet(x, y, BulletType.AMULET, damage);

        // TODO 3:
        // Pasang sprite pada bullet melalui bullet.setSprite(...).
        bullet.setSprite(sprite);

        // TODO 4:
        // Kembalikan bullet.
        return bullet;
    }

    public static Bullet createPlayerBullet(float x, float y, int damage) {
        // TODO 5:
        // Kembalikan hasil call function createPlayerBullet sebelumnya tapi dengan parameter spriteKey diganti dengan "bullet_amulet".
        return createPlayerBullet(x, y, damage, "bullet_amulet");
    }

}
