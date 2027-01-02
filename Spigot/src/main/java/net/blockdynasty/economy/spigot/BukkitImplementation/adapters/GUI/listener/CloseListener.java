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

package net.blockdynasty.economy.spigot.BukkitImplementation.adapters.GUI.listener;

import net.blockdynasty.economy.gui.gui.GUISystem;
import net.blockdynasty.economy.spigot.BukkitImplementation.adapters.platformAdapter.EntityPlayerAdapter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;

public class CloseListener implements Listener {
    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) { //solo cuando el usuario cierra con ESC
       GUISystem.unregisterGUI(EntityPlayerAdapter.of((Player) event.getPlayer()));
    }
}
