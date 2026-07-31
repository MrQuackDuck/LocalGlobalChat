package mrquackduck.localglobalchat.utils;

import mrquackduck.localglobalchat.LocalGlobalChatPlugin;
import org.bukkit.entity.Player;

public class VaultUtil {
    public static String getPrefix(LocalGlobalChatPlugin plugin, Player player) {
        if (plugin.getVaultChat() == null) return "";
        return MessageColorizer.colorize(plugin.getVaultChat().getPlayerPrefix(player));
    }

    public static String getSuffix(LocalGlobalChatPlugin plugin, Player player) {
        if (plugin.getVaultChat() == null) return "";
        return MessageColorizer.colorize(plugin.getVaultChat().getPlayerSuffix(player));
    }
}