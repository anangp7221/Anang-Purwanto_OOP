package com.anang.frontend.commands;

import com.anang.frontend.objects.Player;
import com.anang.frontend.systems.BulletManager;

public class ShootCommand implements Command {
    @Override
    public void execute(Player player, BulletManager bulletManager) {
        if (player != null && bulletManager != null) {
            player.shootBullet(bulletManager);
        }
    }
}
