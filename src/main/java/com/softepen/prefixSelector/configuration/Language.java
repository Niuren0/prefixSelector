package com.softepen.prefixSelector.configuration;

import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.NameModifier;
import eu.okaeri.configs.annotation.NameStrategy;
import eu.okaeri.configs.annotation.Names;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Names(strategy = NameStrategy.HYPHEN_CASE, modifier = NameModifier.TO_LOWER_CASE)
public class Language extends OkaeriConfig {

    private Messages messages = new Messages();

    @Getter @Setter
    public static class Messages extends OkaeriConfig {

        private String prefix = "&3PrefixSelector &8»";

        private String reload = "{prefix} &aPlugin reloaded successfully.";

        private String success = "{prefix} &aNew prefix successfully selected.";

        private String error = "{prefix} &cAn error occurred while selecting a new prefix.";

        private Command command = new Command();

        @Getter @Setter
        public static class Command extends OkaeriConfig {

            private String invalidArgument = "{prefix} &cInvalid argument!";

            private String unknownCommand = "{prefix} &cUnknown command!";

            private String notEnoughArguments = "{prefix} &cNot enough arguments!";

            private String tooManyArguments = "{prefix} &cToo many arguments!";

            private String noPerm = "{prefix} &cYou do not have permission to do this!";

            private String consoleOnly = "{prefix} &cOnly the console can use this command!";

            private String playerOnly = "{prefix} &cOnly players can use this command!";
        }
    }
}
