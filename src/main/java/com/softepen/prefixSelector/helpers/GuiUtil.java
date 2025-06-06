package com.softepen.prefixSelector.helpers;

import com.softepen.prefixSelector.PrefixSelector;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.context.DefaultContextKeys;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.types.InheritanceNode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.*;
import java.util.stream.Collectors;

public class GuiUtil {

    public static ItemStack getFillerItemStack() {

        Material material = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getFiller().getItem();
        String name = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getFiller().getName();
        List<String> lore = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getFiller().getLore();

        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();

        if (itemMeta != null && name != null) itemMeta.setDisplayName(ChatUtil.color(name));
        if (itemMeta != null && lore != null) itemMeta.setLore(ChatUtil.color(lore));

        itemStack.setItemMeta(itemMeta);

        return itemStack;
    }

    public static Map<String, String> getPlayerGroupsWithPrefix(Player player) {

        User user = PrefixSelector.getLuckperms().getUserManager().getUser(player.getUniqueId());
        if (user == null) return Map.of();

        Map<String, String> groupPrefixes = new LinkedHashMap<>();
        for (Node node : user.getNodes()) {
            if (node instanceof InheritanceNode inheritanceNode) {
                String groupName = inheritanceNode.getGroupName();
                if (PrefixSelector.getInstance().getConfigFile().getSettings().getExcludedGroups().contains(groupName)) continue;

                Group group = PrefixSelector.getLuckperms().getGroupManager().getGroup(groupName);
                if (group == null) continue;

                String prefix = group.getCachedData().getMetaData().getPrefix();
                if (prefix != null) {
                    groupPrefixes.put(groupName, prefix);
                }
            }
        }

        return groupPrefixes.entrySet().stream()
                .sorted(Comparator.comparingInt((Map.Entry<String, String> e) -> {
                    Group group = PrefixSelector.getLuckperms()
                            .getGroupManager()
                            .getGroup(e.getKey());
                    if (group == null) return 0;
                    return group.getWeight().orElse(0);
                }).reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> b,
                        LinkedHashMap::new
                ));
    }

    public static ItemStack getGroupItemStack(String prefix, String playerName) {

        Material material = PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getGroupItem();

        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();

        String name = prefix + " " + playerName;
        List<String> lore = List.of(PrefixSelector.getInstance().getConfigFile().getSettings().getMenu().getClickToSelect());

        if (itemMeta != null) itemMeta.setDisplayName(ChatUtil.color(name));
        if (itemMeta != null) itemMeta.setLore(ChatUtil.color(lore));

        itemStack.setItemMeta(itemMeta);

        return itemStack;
    }

    public static void applyPrefix(Player player, String selectedGroupName) {

        LuckPerms luckPerms = PrefixSelector.getLuckperms();

        User user = luckPerms.getUserManager().getUser(player.getUniqueId());
        if (user == null) return;

        for (Node node : user.getNodes()) {
            if (node instanceof InheritanceNode inheritanceNode) {
                String groupName = inheritanceNode.getGroupName();
                if (PrefixSelector.getInstance().getConfigFile().getSettings().getExcludedGroups().contains(groupName)) continue;

                Group group = luckPerms.getGroupManager().getGroup(groupName);
                if (group == null) continue;

                boolean isSelectedGroup = groupName.equals(selectedGroupName);

                String serverContext = luckPerms.getContextManager().getStaticContext().getAnyValue(DefaultContextKeys.SERVER_KEY).orElse("global");

                for (Node groupNode : group.getNodes()) {
                    if (groupNode.getType() == NodeType.PREFIX) {
                        if (isSelectedGroup) {
                            Node nodeToRemove = groupNode.toBuilder()
                                    .withContext(DefaultContextKeys.SERVER_KEY, serverContext)
                                    .build();

                            user.data().remove(nodeToRemove);
                        } else {
                            user.data().add(
                                    groupNode.toBuilder()
                                            .value(false)
                                            .withContext(DefaultContextKeys.SERVER_KEY, serverContext)
                                            .build());
                        }

                    }
                }
            }
        }

        luckPerms.getUserManager().saveUser(user);
    }
}
