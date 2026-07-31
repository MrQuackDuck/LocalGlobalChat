package mrquackduck.localglobalchat.server.commands;

import mrquackduck.localglobalchat.configuration.Configuration;
import mrquackduck.localglobalchat.utils.ComponentTemplateUtil;
import mrquackduck.localglobalchat.utils.VisibilityUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles /msg (aliases: /w, /tell) for private, player-to-player messages.
 */
public class MessageCommand implements CommandExecutor, TabCompleter {
    private final Configuration config;

    public MessageCommand(Configuration config) {
        this.config = config;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (!(sender instanceof Player senderPlayer)) {
            sender.sendMessage(config.getMessage("only-players"));
            return true;
        }

        if (args.length < 2) {
            sender.sendMessage(config.getMessage("usage-guide-msg"));
            return true;
        }

        var targetPlayer = Bukkit.getPlayer(args[0]);
        if (targetPlayer == null) {
            sender.sendMessage(config.getMessage("player-not-found"));
            return true;
        }

        var message = String.join(" ", Arrays.copyOfRange(args, 1, args.length));

        var outgoing = buildMessage(config.privateMessageOutgoingFormat(), targetPlayer.getName(), message);
        var incoming = buildMessage(config.privateMessageIncomingFormat(), senderPlayer.getName(), message);

        senderPlayer.sendMessage(outgoing);
        targetPlayer.sendMessage(incoming);

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, String[] args) {
        if (args.length != 1) return Collections.emptyList();

        var input = args[0].toLowerCase();

        return Bukkit.getOnlinePlayers().stream()
                .filter(VisibilityUtil::isVisible)
                .map(Player::getName)
                .filter(name -> name.toLowerCase().startsWith(input))
                .collect(Collectors.toList());
    }

    private Component buildMessage(String format, String name, String message) {
        var template = LegacyComponentSerializer.legacyAmpersand().deserialize(format);

        var messageReplacementConfig = TextReplacementConfig.builder()
                .matchLiteral("<message>")
                .replacement(message)
                .build();

        return ComponentTemplateUtil.replaceName(template, Component.text(name))
                .replaceText(messageReplacementConfig);
    }
}