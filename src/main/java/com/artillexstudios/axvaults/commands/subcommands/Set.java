package com.artillexstudios.axvaults.commands.subcommands;

import com.artillexstudios.axvaults.BxVaults;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import static com.artillexstudios.axvaults.BxVaults.MESSAGEUTILS;

public enum Set {
    INSTANCE;

    public void execute(Player sender, @Nullable Integer number) {
        Block block = sender.getTargetBlockExact(5);
        if (block == null) {
            MESSAGEUTILS.sendLang(sender, "set.no-block");
            return;
        }

        BxVaults.getThreadedQueue().submit(() -> {
            if (BxVaults.getDatabase().isVault(block.getLocation())) {
                MESSAGEUTILS.sendLang(sender, "set.already");
                return;
            }

            BxVaults.getDatabase().setVault(block.getLocation(), number);
            MESSAGEUTILS.sendLang(sender, "set.success");
        });
    }
}
