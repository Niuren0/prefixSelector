package com.softepen.prefixSelector;

import com.softepen.prefixSelector.commands.PrefixCommand;
import com.softepen.prefixSelector.configuration.Config;
import com.softepen.prefixSelector.configuration.Language;
import com.softepen.prefixSelector.helpers.ChatUtil;
import dev.triumphteam.cmd.bukkit.BukkitCommandManager;
import dev.triumphteam.cmd.bukkit.message.BukkitMessageKey;
import dev.triumphteam.cmd.core.message.MessageKey;
import eu.okaeri.configs.ConfigManager;
import eu.okaeri.configs.yaml.bukkit.YamlBukkitConfigurer;
import lombok.Getter;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class PrefixSelector extends JavaPlugin {

    @Getter
    private static PrefixSelector instance;

    @Getter
    private Config configFile;

    @Getter
    private Language langFile;

    @Getter
    private static BukkitCommandManager<CommandSender> commandManager;

    @Getter
    private static LuckPerms luckperms;

    @Override
    public void onLoad() {
        instance = this;
        setupFiles();
    }

    @Override
    public void onEnable() {
        commandManager = BukkitCommandManager.create(this);
        setupCommands();
        setupLuckPerms();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    private void setupCommands() {
        commandManager.registerCommand(new PrefixCommand());
        commandManager.registerMessage(MessageKey.INVALID_ARGUMENT, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getInvalidArgument()));

        commandManager.registerMessage(MessageKey.UNKNOWN_COMMAND, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getUnknownCommand()));

        commandManager.registerMessage(MessageKey.NOT_ENOUGH_ARGUMENTS, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getNotEnoughArguments()));

        commandManager.registerMessage(MessageKey.TOO_MANY_ARGUMENTS, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getTooManyArguments()));

        commandManager.registerMessage(BukkitMessageKey.NO_PERMISSION, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getNoPerm()));

        commandManager.registerMessage(BukkitMessageKey.CONSOLE_ONLY, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getNoPerm()));

        commandManager.registerMessage(BukkitMessageKey.PLAYER_ONLY, (sender, invalidArgumentContext) ->
                ChatUtil.sendMessage(sender, getLangFile().getMessages().getCommand().getNoPerm()));
    }

    public void setupFiles() {
        try {
            this.configFile = ConfigManager.create(Config.class, (it) -> {
                it.withConfigurer(new YamlBukkitConfigurer());
                it.withBindFile(new File(getDataFolder(), "config.yml"));
                it.saveDefaults();
                it.load(true);
            });

            this.langFile = ConfigManager.create(Language.class, (it) -> {
                it.withConfigurer(new YamlBukkitConfigurer());
                it.withBindFile(new File(getDataFolder(), "language.yml"));
                it.saveDefaults();
                it.load(true);
            });
        } catch (Exception exception) {
            getPluginLoader().disablePlugin(this);
            throw new RuntimeException("Error loading config.yml", exception);
        }
    }

    private void setupLuckPerms() {
        Plugin lp = Bukkit.getPluginManager().getPlugin("LuckPerms");
        if (lp != null && lp.isEnabled()) {
            luckperms = LuckPermsProvider.get();
            getLogger().info("sPvP LuckPerms expansion enabled.");
        } else {
            getLogger().warning("LuckPerms plugin not found or not enabled. Expansion disabled.");
        }
    }
}
