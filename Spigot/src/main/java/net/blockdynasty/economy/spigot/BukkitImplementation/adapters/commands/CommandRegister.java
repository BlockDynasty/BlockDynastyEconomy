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

import net.blockdynasty.economy.gui.commands.CommandService;
import net.blockdynasty.economy.gui.commands.abstractions.Command;
import net.blockdynasty.economy.spigot.BukkitImplementation.BlockDynastyEconomy;
import net.blockdynasty.economy.spigot.BukkitImplementation.utils.Console;
import org.bukkit.command.CommandMap;

import java.util.List;

public class CommandRegister {

    public static void registerAllEconomySystem(BlockDynastyEconomy plugin){
        List<Command> commands = CommandService.getMainCommands();
        CommandService.registerSubCommand("eco",new ReloadCommand(plugin));

        CommandMapResolver commandMapResolver = new CommandMapResolver();
        CommandMap commandMap = null;
        try{
            commandMap = commandMapResolver.resolve();
        }catch (IllegalArgumentException ex){
            Console.logError(ex.getMessage());
            for (Throwable cause : ex.getSuppressed()) {
                Console.logError("Suppressed: " + cause.getMessage());
            }
            throw ex;
        }

        for(Command command: commands){
            CommandAdapter commandAdapter = new CommandAdapter(command);
            commandMap.register(command.getName(), commandAdapter);
        }

      /*  List<Command> commands = CommandService.getMainCommands();
        CommandService.registerSubCommand("eco",new ReloadCommand(plugin));

        for(Command command: commands){
            CommandAdapter commandAdapter = new CommandAdapter(command);
            TabCompletionAdapter tabCompleterAdapter = new TabCompletionAdapter(command);
            PluginCommand pluginCommand = plugin.getCommand(command.getName());

            if (pluginCommand != null) {
                pluginCommand.setExecutor(commandAdapter);
                pluginCommand.setTabCompleter(tabCompleterAdapter);
                pluginCommand.setPermission(command.getPermission());
            }
        }*/
    }
}

/*  try {
            if(!Version.isLegacy()){
                CommandMap commandMap= plugin.getServer().getCommandMap();
                Console.log("CommandMap habilitado para esta version");
            }else {
                try {
                    // Funciona en Spigot 1.8, Paper y Folia sin depender de versiones de NMS
                    Field commandMapField = Bukkit.getServer().getClass().getDeclaredField("commandMap");
                    commandMapField.setAccessible(true);
                    CommandMap commandMap = (CommandMap) commandMapField.get(Bukkit.getServer());
                    Console.log("CommandMap Obtenido mediante reflección correctamente");
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    Console.log("Error al acceder al CommandMap por reflección: " + e.getMessage());
                }
            }

        }catch (Exception e){
            Console.logError("No se puedo traer command map: "+ e.getMessage());
        }*/