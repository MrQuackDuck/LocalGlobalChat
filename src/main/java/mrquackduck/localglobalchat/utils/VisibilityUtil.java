package mrquackduck.localglobalchat.utils;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public class VisibilityUtil {
    public static boolean isVisible(Player player) {
        if (player.hasPotionEffect(PotionEffectType.INVISIBILITY)) return false;

        for (var metadata : player.getMetadata("vanished")) {
            if (metadata.asBoolean()) return false;
        }

        return true;
    }
}