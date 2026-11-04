package com.anang.frontend.commands;

import com.anang.frontend.objects.Player;
import com.anang.frontend.systems.BulletManager;

public interface Command {
    void execute(Player player, BulletManager bulletManager);
}

