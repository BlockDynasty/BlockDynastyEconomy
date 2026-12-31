/**
 * Copyright 2025 Federico Barrionuevo "@federkone"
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
import net.blockdynasty.economy.spigot.BukkitImplementation.adapters.platformAdapter.EntityPlayerAdapter;
import net.blockdynasty.economy.spigot.BukkitImplementation.adapters.platformAdapter.EntityConsoleAdapter;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Deprecated
public class CommandAdapterDeprecated implements CommandExecutor {
    private final net.blockdynasty.economy.gui.commands.abstractions.Command commandLib;

    public CommandAdapterDeprecated(net.blockdynasty.economy.gui.commands.abstractions.Command command) {
        this.commandLib = command;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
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
}
