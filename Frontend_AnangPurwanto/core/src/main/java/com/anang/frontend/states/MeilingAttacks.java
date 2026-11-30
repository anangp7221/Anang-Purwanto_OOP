package com.anang.frontend.states;

import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.objects.patterns.shootingStrategy.AlternatingRingShot;
import com.anang.frontend.objects.patterns.shootingStrategy.DirectionalRainShot;
import com.anang.frontend.objects.patterns.shootingStrategy.MultiSourceFanShot;
import com.anang.frontend.objects.patterns.shootingStrategy.SpreadShot;

public final class MeilingAttacks {
    private MeilingAttacks() {}

    public static ShootingPattern windChimeRainbow() {
        return new AlternatingRingShot(135f, 12, 12, 3, 22f);
    }

    public static ShootingPattern colorfulStreamAndSpread() {
        return new MultiSourceFanShot(
            new float[]{-65f, 0f, 65f},
            new float[]{0f, 10f, 0f},
            3,
            -90f,
            38f,
            155f,
            12,
            "bullet_danmaku_blue"
        );
    }

    public static ShootingPattern colorfulRain() {
        return new DirectionalRainShot(
            4,
            100f,
            -90f,
            14f,
            145f,
            12,
            "bullet_danmaku_purple"
        );
    }

    public static ShootingPattern rainbowTyphoon() {
        return new SpreadShot(
            160f,
            4,
            24f,
            14,
            0f,
            null,
            null,
            "bullet_danmaku_orange"
        );
    }
}
