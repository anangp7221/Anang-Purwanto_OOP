package com.anang.frontend.objects.patterns.bulletStrategy;

import com.anang.frontend.objects.bullets.Bullet;

public interface BulletMovementPattern {
    void move(Bullet bullet, float delta);
}
