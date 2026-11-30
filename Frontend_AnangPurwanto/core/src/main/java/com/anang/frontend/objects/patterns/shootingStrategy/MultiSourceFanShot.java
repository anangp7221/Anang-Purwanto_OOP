package com.anang.frontend.objects.patterns.shootingStrategy;

import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.systems.BulletManager;
import com.badlogic.gdx.math.MathUtils;

public class MultiSourceFanShot implements ShootingPattern {
    private final float[] sourceOffsetsX;
    private final float[] sourceOffsetsY;
    private final int bulletsPerSource;
    private final float centerAngleDeg;
    private final float arcAngleDeg;
    private final float speed;
    private final int damage;
    private final String spriteKey;

    public MultiSourceFanShot(float[] sourceOffsetsX, float[] sourceOffsetsY, int bulletsPerSource,
                              float centerAngleDeg, float arcAngleDeg, float speed, int damage, String spriteKey) {
        this.sourceOffsetsX = (sourceOffsetsX != null && sourceOffsetsX.length > 0)
            ? sourceOffsetsX
            : new float[]{-90f, 0f, 90f};
        this.sourceOffsetsY = (sourceOffsetsY != null && sourceOffsetsY.length == this.sourceOffsetsX.length)
            ? sourceOffsetsY
            : new float[this.sourceOffsetsX.length];
        this.bulletsPerSource = Math.max(1, bulletsPerSource);
        this.centerAngleDeg = centerAngleDeg;
        this.arcAngleDeg = Math.max(0f, arcAngleDeg);
        this.speed = speed;
        this.damage = damage;
        this.spriteKey = (spriteKey != null) ? spriteKey : "bullet_danmaku_blue";
    }

    @Override
    public void execute(float originX, float originY, BulletManager bulletManager, boolean isPlayer) {
        if (bulletManager == null) return;

        for (int s = 0; s < sourceOffsetsX.length; s++) {
            float sx = originX + sourceOffsetsX[s];
            float sy = originY + sourceOffsetsY[s];

            for (int i = 0; i < bulletsPerSource; i++) {
                float angleDeg;
                if (bulletsPerSource == 1) {
                    angleDeg = centerAngleDeg;
                } else {
                    float t = (float) i / (bulletsPerSource - 1) - 0.5f;
                    angleDeg = centerAngleDeg + (t * arcAngleDeg);
                }

                float rad = MathUtils.degRad * angleDeg;
                float vx = MathUtils.cos(rad) * speed;
                float vy = MathUtils.sin(rad) * speed;

                if (isPlayer) {
                    bulletManager.spawnPlayerBullet(sx, sy, vx, vy, damage, spriteKey);
                } else {
                    bulletManager.spawnEnemyBullet(sx, sy, vx, vy, damage, spriteKey);
                }
            }
        }
    }
}
