package com.proauth.proauth.utils;

import com.proauth.proauth.ProAuth;
import com.proauth.proauth.logging.SensitiveCommandLog;
import org.bukkit.entity.Player;

public class ProAuthCommandLogger {
    private final ProAuth plugin;

    public ProAuthCommandLogger(ProAuth plugin) {
        this.plugin = plugin;
    }

    public void logCommand(Player player, String command, String[] args) {
        String safeCommand = SensitiveCommandLog.formatForAudit(command, args);
        plugin.getLogger().info("[ProAuth] " + player.getName() + " ran " + safeCommand);
    }
}
