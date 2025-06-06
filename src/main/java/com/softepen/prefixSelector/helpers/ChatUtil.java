package com.softepen.prefixSelector.helpers;

import com.softepen.prefixSelector.PrefixSelector;
import me.clip.placeholderapi.PlaceholderAPI;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ChatUtil {

    public static final DecimalFormat FORMATTER = (DecimalFormat) NumberFormat.getNumberInstance();

    static {
        FORMATTER.setMinimumIntegerDigits(1);
        FORMATTER.setMaximumIntegerDigits(20);
        FORMATTER.setMaximumFractionDigits(2);
        FORMATTER.setGroupingSize(3);
    }

    private final static Pattern HEX_PATTERN = Pattern.compile("#[a-fA-F0-9]{6}");

    public static String color(String message) {
        Matcher matcher = HEX_PATTERN.matcher(message);
        StringBuilder buffer = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(buffer, ChatColor.of(matcher.group()).toString());
        }

        return ChatColor.translateAlternateColorCodes('&', matcher.appendTail(buffer).toString());
    }

    public static String removeColorCode(String text) {
        String regex = "(&[a-zA-Z0-9]|§[a-zA-Z0-9]|#[0-9a-fA-F]{6})";

        text = text.replaceAll(regex, "");

        return text;
    }

    public static List<String> color(List<String> list) {
        return list.stream().map(ChatUtil::color).collect(Collectors.toList());
    }

    public static String getMessage(String message) {
        return ChatUtil.color(replacePlaceholders(message, new Placeholder("{prefix}", getPrefix())));
    }

    public static void sendMessage(@NotNull CommandSender player, String message) {
        player.sendMessage(ChatUtil.color(replacePlaceholders(message, new Placeholder("{prefix}", getPrefix()))));
    }

    private static String getPrefix() {
        return PrefixSelector.getInstance().getLangFile().getMessages().getPrefix();
    }

    public static String replacePlaceholders(String string, Placeholder... placeholders) {
        for (Placeholder placeholder : placeholders) {
            string = string.replace(placeholder.key(), placeholder.value());
        }
        return color(string);
    }

    public static String replacePlaceholders(String string) {
        if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI"))
            string = PlaceholderAPI.setPlaceholders(null, string);

        return color(string);
    }

    public static List<String> replacePlaceholders(List<String> list, Placeholder... placeholders) {
        return list.stream().map(s-> replacePlaceholders(s, placeholders)).collect(Collectors.toList());
    }
}
