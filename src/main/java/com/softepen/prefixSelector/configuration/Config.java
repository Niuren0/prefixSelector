package com.softepen.prefixSelector.configuration;

import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.NameModifier;
import eu.okaeri.configs.annotation.NameStrategy;
import eu.okaeri.configs.annotation.Names;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

@Getter @Setter
@Names(strategy = NameStrategy.HYPHEN_CASE, modifier = NameModifier.TO_LOWER_CASE)
public class Config extends OkaeriConfig {

    private Settings settings = new Settings();

    @Getter @Setter
    public static class Settings extends OkaeriConfig {

        private Menu menu = new Menu();

        private List<String> excludedGroups = List.of("default");

        @Getter @Setter
        public static class Menu extends OkaeriConfig {

            private String title = "&8Prefix Selection";

            private int rows = 4;

            private Filler filler = new Filler();

            @Getter @Setter
            public static class Filler extends OkaeriConfig {

                private boolean enabled = true;

                private Material item = Material.LIME_STAINED_GLASS_PANE;

                private String name = " ";

                private List<String> lore = List.of("", "&fwww.softepen.com");

                private List<Integer> slots = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 17, 18, 26, 27, 28, 29, 30, 31,32, 33, 34, 35);
            }

            private Material groupItem = Material.NAME_TAG;

            private String clickToSelect = "&aClick to select the prefix.";
        }
    }
}
