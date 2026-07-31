package mrquackduck.localglobalchat.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextReplacementConfig;

public class ComponentTemplateUtil {
    public static Component replacePrefixNameSuffix(Component template, String prefix, ComponentLike name, String suffix) {
        var prefixReplacementConfig = TextReplacementConfig.builder()
                .matchLiteral("<prefix>")
                .replacement(prefix)
                .build();

        var nameReplacementConfig = TextReplacementConfig.builder()
                .matchLiteral("<name>")
                .replacement(name)
                .build();

        var suffixReplacementConfig = TextReplacementConfig.builder()
                .matchLiteral("<suffix>")
                .replacement(suffix)
                .build();

        return template
                .replaceText(prefixReplacementConfig)
                .replaceText(nameReplacementConfig)
                .replaceText(suffixReplacementConfig);
    }

    public static Component replaceName(Component template, ComponentLike name) {
        var nameReplacementConfig = TextReplacementConfig.builder()
                .matchLiteral("<name>")
                .replacement(name)
                .build();

        return template.replaceText(nameReplacementConfig);
    }
}