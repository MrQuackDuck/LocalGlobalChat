package mrquackduck.localglobalchat.server.listeners;

import mrquackduck.localglobalchat.LocalGlobalChatPlugin;
import mrquackduck.localglobalchat.configuration.Configuration;
import mrquackduck.localglobalchat.utils.ComponentTemplateUtil;
import mrquackduck.localglobalchat.utils.VaultUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinQuitListener implements Listener {
    private final LocalGlobalChatPlugin plugin;
    private final Configuration config;

    public JoinQuitListener(LocalGlobalChatPlugin plugin) {
        this.plugin = plugin;
        this.config = new Configuration(plugin);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        var template = LegacyComponentSerializer.legacyAmpersand().deserialize(config.joinMessage());
        event.joinMessage(render(template, event.getPlayer()));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        var template = LegacyComponentSerializer.legacyAmpersand().deserialize(config.quitMessage());
        event.quitMessage(render(template, event.getPlayer()));
    }

    private Component render(Component template, Player player) {
        return ComponentTemplateUtil.replacePrefixNameSuffix(
                template,
                VaultUtil.getPrefix(plugin, player),
                Component.text(player.getName()),
                VaultUtil.getSuffix(plugin, player)
        );
    }
}