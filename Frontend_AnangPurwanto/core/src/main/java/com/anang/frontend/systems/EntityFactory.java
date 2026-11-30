package com.anang.frontend.systems;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.BulletType;
import com.anang.frontend.objects.bullets.Bullet;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.enemies.MeilingBoss;
import com.anang.frontend.objects.enemies.Stage3Midboss;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.items.ItemType;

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

    public static Stage3Midboss createStage3Midboss(float x, float y, String name, int hp) {
        Stage3Midboss midboss = new Stage3Midboss(x, y, name, hp);
        Animation<TextureRegion> idleAnim = AssetManager.getInstance().getAnimation("meiling_idle");
        if (idleAnim == null) {
            idleAnim = AssetManager.getInstance().getAnimation("boss_idle");
        }
        midboss.setAnimation(idleAnim);
        return midboss;
    }

    public static MeilingBoss createMeilingBoss(float x, float y, String name, int hp) {
        MeilingBoss boss = new MeilingBoss(x, y, name, hp);
        Animation<TextureRegion> idleAnim = AssetManager.getInstance().getAnimation("meiling_idle");
        if (idleAnim == null) {
            idleAnim = AssetManager.getInstance().getAnimation("boss_idle");
        }
        boss.setAnimation(idleAnim);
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

    public static Bullet createEnemyBullet(float x, float y, int damage, String spriteKey) {
        String key = (spriteKey != null) ? spriteKey : "bullet_danmaku";
        TextureRegion sprite = AssetManager.getInstance().getTextureRegion(key);
        Bullet bullet = new Bullet(x, y, 0f, BulletType.DANMAKU, damage);
        bullet.setSprite(sprite);
        return bullet;
    }

    public static Bullet createEnemyBullet(float x, float y, int damage) {
        return createEnemyBullet(x, y, damage, "bullet_danmaku");
    }

    public static Bullet createPlayerBullet(float x, float y, int damage, String spriteKey) {
        TextureRegion sprite = AssetManager.getInstance().getTextureRegion(spriteKey);
        Bullet bullet = new Bullet(x, y, BulletType.AMULET, damage);
        bullet.setSprite(sprite);
        return bullet;
    }

    public static Bullet createPlayerBullet(float x, float y, int damage) {
        return createPlayerBullet(x, y, damage, "bullet_amulet");
    }
}
