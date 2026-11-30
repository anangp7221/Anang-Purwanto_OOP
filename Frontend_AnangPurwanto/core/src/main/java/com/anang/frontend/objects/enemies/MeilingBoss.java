package com.anang.frontend.objects.enemies;

import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.systems.BulletManager;

public class MeilingBoss extends Boss {
    private String currentSpellName = "Rainbow Gatekeeper";
    private float fireInterval = 1.0f;
    private float fireTimer = 0f;

    public MeilingBoss(float x, float y, String name, int hp) {
        super(x, y, name, hp);
    }

    public String getCurrentSpellName() {
        return currentSpellName;
    }

    public void setCurrentSpellName(String currentSpellName) {
        this.currentSpellName = currentSpellName;
    }

    public void setFireInterval(float fireInterval) {
        this.fireInterval = Math.max(0.1f, fireInterval);
    }

    public float getFireInterval() {
        return fireInterval;
    }

    public void resetFireTimer() {
        this.fireTimer = 0f;
    }

    @Override
    public void update(float delta) {
        super.update(delta);
        fireTimer += delta;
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
