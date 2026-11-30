// Stage3Midboss.java
package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.objects.patterns.entityStrategy.TargetPointMovement;
import com.anang.frontend.objects.patterns.shootingStrategy.SpreadShot;
import com.anang.frontend.systems.BulletManager;

public class Stage3Midboss extends Boss {
    private float fireInterval = 1.35f;
    private float fireTimer = 0f;
    private float moveTimer = 0f;
    private boolean movedRight = false;

    public Stage3Midboss(float x, float y, String name, int hp) {
        super(x, y, name, hp);
        setMovementPattern(new TargetPointMovement(224f, 355f, 120f));
        setShootingPattern(new SpreadShot(150f, 3, 20f, 12, 0f, null, null, "bullet_danmaku_red"));
    }

    @Override
    public void update(float delta) {
        super.update(delta);
        fireTimer += delta;
        moveTimer += delta;

        if (moveTimer >= 2.6f) {
            moveTimer = 0f;
            movedRight = !movedRight;
            float targetX = movedRight ? 290f : 155f;
            setMovementPattern(new TargetPointMovement(targetX, 350f, 115f));
        }
    }

    @Override
    public void shootBullet(BulletManager bulletManager) {
        if (bulletManager == null || isDestroyed()) return;
        if (fireTimer < fireInterval) return;

        fireTimer = 0f;
        ShootingPattern pattern = getShootingPattern();
        if (pattern != null) {
            pattern.execute(
                getX() + getWidth() / 2f,
                getY() + getHeight() / 2f,
                bulletManager,
                false
            );
        }
    }
}
