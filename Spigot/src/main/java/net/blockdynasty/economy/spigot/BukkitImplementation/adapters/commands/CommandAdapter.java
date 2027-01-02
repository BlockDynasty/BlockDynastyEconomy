/**
 * Copyright 2026 Federico Barrionuevo "@federkone"
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package net.blockdynasty.economy.spigot.BukkitImplementation.adapters.commands;

import net.blockdynasty.economy.gui.commands.abstractions.IEntityCommands;
import net.blockdynasty.economy.spigot.BukkitImplementation.adapters.platformAdapter.EntityConsoleAdapter;
import net.blockdynasty.economy.spigot.BukkitImplementation.adapters.platformAdapter.EntityPlayerAdapter;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CommandAdapter extends Command {
    private final net.blockdynasty.economy.gui.commands.abstractions.Command commandLib;

    protected CommandAdapter(net.blockdynasty.economy.gui.commands.abstractions.Command command) {
        super(command.getName(), command.getDescription(), "/"+command.getName(), command.getAliases());
        this.setPermission(command.getPermission());
        this.commandLib = command;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String s, @NotNull String[] args) {
        IEntityCommands source= null;
        if (sender instanceof Player){
            source= EntityPlayerAdapter.of((Player) sender);
        }else if (sender instanceof ConsoleCommandSender){
            source= EntityConsoleAdapter.of((ConsoleCommandSender)sender);
        }
        if (source != null){
            return commandLib.execute(source, args);
        }
        return true;
    }

    @Override
    public List<String> tabComplete(@NotNull CommandSender sender, @NotNull String alias, @NotNull String[] args) {
        // Start with the root command
        net.blockdynasty.economy.gui.commands.abstractions.Command currentCommand = commandLib;
        int subcommandEndPosition = 0;

        // Navigate through the command tree based on arguments
        for (int i = 0; i < args.length - 1; i++) {
            String arg = args[i];
            net.blockdynasty.economy.gui.commands.abstractions.Command nextCommand = findSubCommand(currentCommand, arg);
            if (nextCommand == null) {
                // We've reached the end of subcommands
                break;
            }
            currentCommand = nextCommand;
            subcommandEndPosition = i + 1;
        }

        // Check if we should suggest subcommands
        if (args.length - 1 == subcommandEndPosition) {
            // We're at the position to suggest subcommands
            if (!currentCommand.getSubCommands().isEmpty()) {
                String partialArg = args[args.length - 1].toLowerCase();
                return currentCommand.getSubCommands().stream()
                        .map(net.blockdynasty.economy.gui.commands.abstractions.Command::getName)
                        .filter(name -> name.toLowerCase().startsWith(partialArg))
                        .collect(Collectors.toList());
            }
        }

        // Get the list of arguments for the current command
        List<String> commandArgs = currentCommand.getArgs();
        if (commandArgs == null || commandArgs.isEmpty()) {
            return new ArrayList<>();
        }

        // Calculate which argument we're currently processing
        int argIndex = args.length - 1 - subcommandEndPosition;

        // If we've run out of defined arguments, return empty list
        if (argIndex >= commandArgs.size()) {
            return new ArrayList<>();
        }

        // Get the current argument type
        String currentArgType = commandArgs.get(argIndex);

        // Process based on argument type
        if (currentArgType.equals("player")) {
            String partialArg = args[args.length - 1].toLowerCase();
            return Bukkit.getOnlinePlayers().stream()
                    .map(Player::getName)
                    .filter(name -> name.toLowerCase().startsWith(partialArg))
                    .collect(Collectors.toList());
        } else {
            // For other argument types, suggest the argument name itself
            String partialArg = args[args.length - 1].toLowerCase();
            if (currentArgType.toLowerCase().startsWith(partialArg)) {
                List<String> result = new ArrayList<>();
                result.add(currentArgType);
                return result;
            }
        }

        // Default: no suggestions
        return new ArrayList<>();
    }

    private net.blockdynasty.economy.gui.commands.abstractions.Command findSubCommand(net.blockdynasty.economy.gui.commands.abstractions.Command parent, String commandName) {
        if (parent == null || parent.getSubCommands() == null || parent.getSubCommands().isEmpty()) {
            return null;
        }

        return parent.getSubCommands().stream()
                .filter(cmd -> cmd.getName().equalsIgnoreCase(commandName))
                .findFirst()
                .orElse(null);
    }
}
