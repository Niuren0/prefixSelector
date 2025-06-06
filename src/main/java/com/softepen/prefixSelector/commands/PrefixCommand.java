package com.softepen.prefixSelector.commands;

import com.softepen.prefixSelector.PrefixSelector;
import com.softepen.prefixSelector.gui.PrefixSelectionGui;
import com.softepen.prefixSelector.helpers.ChatUtil;
import dev.triumphteam.cmd.bukkit.annotation.Permission;
import dev.triumphteam.cmd.core.BaseCommand;
import dev.triumphteam.cmd.core.annotation.Command;
import dev.triumphteam.cmd.core.annotation.Default;
import dev.triumphteam.cmd.core.annotation.SubCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command(value = "prefix", alias = "tag")
public class PrefixCommand extends BaseCommand {

    @Default
    @Permission("prefixselector.command.prefix")
    public void prefixCommand(Player sender) {
        new PrefixSelectionGui(sender);
    }

    @Permission("prefixselector.command.reload")
    @SubCommand("reload")
    public void reloadCommand(CommandSender sender) {
        PrefixSelector.getInstance().getConfigFile().load(true);
        PrefixSelector.getInstance().getLangFile().load(true);

        ChatUtil.sendMessage(sender, PrefixSelector.getInstance().getLangFile().getMessages().getReload());
    }
}
