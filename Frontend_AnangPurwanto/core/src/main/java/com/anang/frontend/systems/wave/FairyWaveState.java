package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.items.ItemType;
import com.anang.frontend.objects.patterns.ShootingPattern;
import com.anang.frontend.objects.patterns.entityStrategy.DiveAndBankMovement;
import com.anang.frontend.objects.patterns.entityStrategy.EntityMovementPattern;
import com.anang.frontend.objects.patterns.entityStrategy.SCurveMovement;
import com.anang.frontend.objects.patterns.entityStrategy.StopAndGoMovement;
import com.anang.frontend.objects.patterns.shootingStrategy.SpreadShot;
import com.anang.frontend.states.BossPhase1State;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FairyWaveState implements WaveState {
    private float waveTimer = 0f;
    private final Queue<SpawnEvent> timelineQueue = new LinkedList<>();

    // ====================================================
    // Core Methods
    // ====================================================
    @Override
    public void onEnter(LevelWaveManager manager) {
        waveTimer = 0f;
        timelineQueue.clear();
        buildStage1Timeline(manager != null ? manager.getPlayer() : null);
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        if (manager == null) return;

        waveTimer += delta;

        while (!timelineQueue.isEmpty() && timelineQueue.peek().getTriggerTime() <= waveTimer) {
            SpawnEvent event = timelineQueue.poll();
            if (event != null) {
                event.execute(manager);
            }
        }

        updateActiveFairies(manager, delta);

        boolean finished = (timelineQueue.isEmpty() && manager.areAllFairiesDefeated()) || waveTimer > 27.5f;
        if (finished) {
            manager.setState(new BossPhase1State());
        }
    }

    // ====================================================
    // Helper / Timeline Data
    // ====================================================
    private void buildStage1Timeline(Player player) {
        // --- Wave 1: Left S-Curve Stream (5 Blue Popcorn Fairies) ---
        float[] w1X = {60f, 68f, 76f, 84f, 92f};
        for (int i = 0; i < w1X.length; i++) {
            float time = 1.10f + i * 0.22f;
            timelineQueue.add(new SpawnEvent(time, w1X[i], 480f, "Left S-Curve Fairy", 8,
                new SCurveMovement(140f, (float) Math.toRadians(270), false),
                null));
        }

        // --- Wave 2: Right Mirrored S-Curve Stream (8 Blue Popcorn Fairies) ---
        float[] w2X = {324f, 316f, 308f, 300f, 292f, 284f, 276f, 268f};
        for (int i = 0; i < w2X.length; i++) {
            float time = 2.65f + i * 0.22f;
            timelineQueue.add(new SpawnEvent(time, w2X[i], 480f, "Right S-Curve Fairy", 8,
                new SCurveMovement(140f, (float) Math.toRadians(270), true),
                null));
        }

        // --- Wave 3: Dual Peeling Streams (10 pairs of Blue Popcorn Fairies) ---
        for (int i = 0; i < 10; i++) {
            float time = 4.90f + i * 0.22f;
            float leftX = 32f + i * 16f;
            float rightX = 352f - i * 16f;

            timelineQueue.add(new SpawnEvent(time, leftX, 480f, "Wave 3 Left Fairy", 8,
                new DiveAndBankMovement(140f, (float) Math.toRadians(270), 1.50f, -1.1781f, 1.50f),
                null));

            timelineQueue.add(new SpawnEvent(time, rightX, 480f, "Wave 3 Right Fairy", 8,
                new DiveAndBankMovement(140f, (float) Math.toRadians(270), 1.50f, 1.1781f, 1.50f),
                null));
        }

        // --- Wave 4: Aimed Red Fairies (16 fairies) ---
        float[][] snipers = {
            {7.80f, 32f, 0f, 1f},
            {8.55f, 256f, 1f, 0f},
            {9.20f, 128f, 0f, 0f},
            {9.85f, 352f, 1f, 1f},
            {10.50f, 24f, 0f, 0f},
            {11.05f, 304f, 1f, 0f},
            {11.60f, 144f, 0f, 1f},
            {12.05f, 344f, 1f, 0f},
            {12.50f, 32f, 0f, 0f},
            {12.95f, 240f, 1f, 1f},
            {13.30f, 24f, 0f, 0f},
            {13.65f, 304f, 1f, 0f},
            {14.00f, 144f, 0f, 1f},
            {14.25f, 344f, 1f, 0f},
            {14.50f, 32f, 0f, 1f},
            {14.75f, 240f, 1f, 1f}
        };

        for (float[] s : snipers) {
            float time = s[0];
            float x = s[1];
            boolean exitRight = (s[2] == 1f);
            boolean isSub2Shooter = (s[3] == 1f);

            ShootingPattern shootPat = isSub2Shooter
                ? new SpreadShot(160f, 5, 144f, 10, player, null)
                : null;

            timelineQueue.add(new SpawnEvent(time, x, 480f, isSub2Shooter ? "Red Sniper Fairy" : "Red Hover Fairy", 32,
                new StopAndGoMovement(140f, (float) Math.toRadians(270), 0.85f, 1.05f, exitRight, 150f),
                shootPat, isSub2Shooter ? ItemType.POWER : null, "RED"));
        }

        // --- Wave 5: High-Speed Popcorn Ambush ---
        boolean[] isSub1 = {
            false, false, true, false, true, false, false, true, true, false,
            false, false, false, true, true, false, false, true, true
        };
        boolean[] isMirrored = {
            true, false, true, false, true, false, true, false, true, false,
            false, true, false, true, false, true, false, true, false
        };
        float[] popcornX = {
            240f, 65f, 315f, 135f, 275f, 90f, 340f, 175f, 50f, 220f,
            300f, 110f, 260f, 80f, 330f, 190f, 70f, 285f, 150f
        };

        for (int i = 0; i < popcornX.length; i++) {
            float time = 16.20f + i * 0.14f;
            EntityMovementPattern mov = isSub1[i]
                ? new DiveAndBankMovement(150f, (float) Math.toRadians(270), 1.50f, isMirrored[i] ? 1.1781f : -1.1781f, 1.50f)
                : new SCurveMovement(150f, (float) Math.toRadians(270), isMirrored[i]);

            timelineQueue.add(new SpawnEvent(time, popcornX[i], 480f, "Popcorn Ambush Fairy", 8, mov, null));
        }

        // --- Wave 6: Pre-Boss Dual Flank Streams ---
        for (int i = 0; i < 6; i++) {
            float time = 19.30f + i * 0.22f;
            float x1 = 320f - i * 8f;
            float x2 = 352f - i * 8f;
            timelineQueue.add(new SpawnEvent(time, x1, 480f, "Pre-Boss Right Column", 3,
                new SCurveMovement(150f, (float) Math.toRadians(270), true), null));
            timelineQueue.add(new SpawnEvent(time, x2, 480f, "Pre-Boss Right Column", 3,
                new SCurveMovement(150f, (float) Math.toRadians(270), true), null));
        }

        for (int i = 0; i < 8; i++) {
            float time = 20.65f + i * 0.22f;
            float x1 = 64f + i * 8f;
            float x2 = 96f + i * 8f;
            timelineQueue.add(new SpawnEvent(time, x1, 480f, "Pre-Boss Left Column", 3,
                new SCurveMovement(150f, (float) Math.toRadians(270), false), null));
            timelineQueue.add(new SpawnEvent(time, x2, 480f, "Pre-Boss Left Column", 3,
                new SCurveMovement(150f, (float) Math.toRadians(270), false), null));
        }
    }

    private void updateActiveFairies(LevelWaveManager manager, float delta) {
        List<Fairy> fairies = manager.getFairies();
        if (fairies != null) {
            var fIter = fairies.iterator();
            while (fIter.hasNext()) {
                Fairy fairy = fIter.next();
                if (fairy == null || fairy.isDestroyed() || fairy.isOffScreen(416, 464)) {
                    if (fairy != null && !fairy.isDestroyed()) {
                        fairy.destroy();
                    }
                    fIter.remove();
                    continue;
                }

                boolean insidePlayfield = fairy.getX() >= 20 && fairy.getX() <= 420
                    && fairy.getY() >= 0 && fairy.getY() <= 464;

                if (fairy.getMovementPattern() instanceof StopAndGoMovement) {
                    StopAndGoMovement stopAndGo = (StopAndGoMovement) fairy.getMovementPattern();
                    if (stopAndGo.shouldFireSpread() && insidePlayfield && fairy.getShootingPattern() != null) {
                        fairy.shootBullet(manager.getBulletManager());
                    }
                } else {
                    if (fairy.getShootingPattern() != null && fairy.canShoot(delta) && insidePlayfield) {
                        fairy.shootBullet(manager.getBulletManager());
                    }
                }
            }
        }
    }
}
