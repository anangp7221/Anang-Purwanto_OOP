package com.anang.frontend.objects.patterns.shootingStrategy;

import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.systems.BulletManager;
import com.badlogic.gdx.math.MathUtils;

public class DirectionalRainShot implements ShootingPattern {
    private final int count;
    private final float spreadWidth;
    private final float baseAngleDeg;
    private final float angleJitterDeg;
    private final float speed;
    private final int damage;
    private final String spriteKey;

    public DirectionalRainShot(int count, float spreadWidth, float baseAngleDeg, float angleJitterDeg,
                               float speed, int damage, String spriteKey) {
        this.count = Math.max(1, count);
        this.spreadWidth = Math.max(0f, spreadWidth);
        this.baseAngleDeg = baseAngleDeg;
        this.angleJitterDeg = Math.max(0f, angleJitterDeg);
        this.speed = speed;
        this.damage = damage;
        this.spriteKey = (spriteKey != null) ? spriteKey : "bullet_danmaku_red";
    }

    @Override
    public void execute(float originX, float originY, BulletManager bulletManager, boolean isPlayer) {
        if (bulletManager == null) return;

        for (int i = 0; i < count; i++) {
            float ratio = (count == 1) ? 0.5f : (float) i / (count - 1);
            float spawnX = originX - (spreadWidth / 2f) + (ratio * spreadWidth);
            float jitter = MathUtils.random(-angleJitterDeg, angleJitterDeg);
            float angleRad = MathUtils.degRad * (baseAngleDeg + jitter);

            float vx = MathUtils.cos(angleRad) * speed;
            float vy = MathUtils.sin(angleRad) * speed;

            if (isPlayer) {
                bulletManager.spawnPlayerBullet(spawnX, originY, vx, vy, damage, spriteKey);
            } else {
                bulletManager.spawnEnemyBullet(spawnX, originY, vx, vy, damage, spriteKey);
            }
        }
    }
}
