package com.anang.frontend.systems.wave;

import com.anang.frontend.objects.GameObject;
import com.anang.frontend.systems.BulletManager;
import com.anang.frontend.ui.GameHUD;
import com.anang.frontend.objects.Player;

import java.util.List;

public interface WaveState {
    void enter();
    void update(float delta, Player player, List<GameObject> entities, BulletManager bulletManager, GameHUD hud, LevelWaveManager context);
    void exit();
    boolean isFinished();

    // Ketika baru masuk State:
    // 1. Pakai LevelWaveManager untuk *get* `Boss`!
    // 2. Kalau Boss gaada, atau hancur, coba *spawn* di koordinat (320, 464) atas nama "Rumia", dengan HP sesuai fase saat ini.
    // 3. Tetapkan nyawa bos agar sesuai HP fase saat ini.
    // 4. Tetapkan agar boss hidup saat zero HP.
    // 5. Cek *introSeconds* sekarang apakah lebih dari 0:
    //    - Apabila YA: Boss tidak bisa kena *damage*, *collidable*-nya sesuai dengan *ketentuan collidable di intro*, dan buatlah intro movement untuk *movementPattern*-nya.
    //    - Apabila TIDAK: Boss bisa kena *damage*, bisa *collidable*, dan *movementPattern*-nya adalah `BossGlide.random(boss, GLIDE_DISTANCE, GLIDE_SECONDS, random)`.
    // 6. Isi variabel `attacks` dengan cara membuat attack.
    //    Player untuk parameter pembuatan attack diambil dari `manager`.
    // 7. Tetapkan agar `currentAttack` adalah `null`.
    void onEnter(LevelWaveManager manager);
}
