package com.anang.frontend.objects.patterns.entityStrategy;

import com.anang.frontend.objects.GameObject;

public interface EntityMovementPattern {
    void move(GameObject entity, float delta);
}
