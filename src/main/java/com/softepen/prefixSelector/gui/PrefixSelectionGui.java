package com.softepen.prefixSelector.gui;

import com.softepen.prefixSelector.PrefixSelector;
import com.softepen.prefixSelector.helpers.ChatUtil;
import com.softepen.prefixSelector.helpers.GuiUtil;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Map;

public class PrefixSelectionGui {

    public PrefixSelectionGui(Player player) {
        Gui gui = Gui.gui()
                .title(Component.text(ChatUtil.color(PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getTitle())))
                .rows(PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getRows())
                .create();

        if (PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getFiller().isEnabled()) {
            ItemStack fillerItemStack = GuiUtil.getFillerItemStack();

            GuiItem fillerItem = ItemBuilder.from(fillerItemStack).asGuiItem();

            List<Integer> slots = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getFiller().getSlots();
            for (Integer slot : slots) {
                gui.setItem(slot, fillerItem);
            }
        }

        int slotCount = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getRows() * 9;
        List<Integer> fillerSlots = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getFiller().getSlots();

        for (Map.Entry<String, String> entry : GuiUtil.getPlayerGroupsWithPrefix(player).entrySet()) {
            String groupName = entry.getKey();
            String prefix = entry.getValue();

            GuiItem groupItem = ItemBuilder.from(GuiUtil.getGroupItemStack(prefix, player.getName())).asGuiItem( event -> {
                GuiUtil.applyPrefix(player, groupName);
                gui.close(player);
                ChatUtil.sendMessage(player, PrefixSelector.getInstance().getLangFile().getMessages().getSuccess());
            });

            for (int i = 0; i < slotCount; i++) {
                if (fillerSlots.contains(i)) continue;

                GuiItem currentItem = gui.getGuiItem(i);
                if (currentItem != null && currentItem.getItemStack().getType() != Material.AIR) continue;

                gui.setItem(i, groupItem);
                break;
            }
        }

        gui.setDefaultClickAction(event -> event.setCancelled(true));
        gui.open(player);
    }
}
