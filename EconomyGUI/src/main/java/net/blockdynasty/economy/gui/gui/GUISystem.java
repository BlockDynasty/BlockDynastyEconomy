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

package net.blockdynasty.economy.gui.gui;

import net.blockdynasty.economy.core.aplication.useCase.UseCaseFactory;
import net.blockdynasty.economy.gui.abstractions.IConfigurationGUI;
import net.blockdynasty.economy.gui.gui.components.*;
import net.blockdynasty.economy.libs.services.messages.IMessages;
import net.blockdynasty.economy.gui.gui.components.factory.Inventory;
import net.blockdynasty.economy.gui.gui.components.factory.Item;
import net.blockdynasty.economy.libs.services.messages.Message;

import java.util.UUID;

public class GUISystem {
    private static final IGUIService guiService = new GUIService();

    public static void init(UseCaseFactory useCaseFactory, PlatformGUI adapter, IMessages messages, IConfigurationGUI config) {
        Item.init(adapter);
        Inventory.init(adapter);
        Message.addLang(messages);
        GUIFactory.init(useCaseFactory, adapter, config);
    }


    public static void registerGUI(IEntityGUI entity, IGUI gui){
        GUISystem.guiService.registerGUI(entity,gui);
    }

    public static void unregisterGUI(IEntityGUI entity){
        GUISystem.guiService.unregisterGUI(entity);
    }

    public static void refresh(UUID playerUUID){
        GUISystem.guiService.refresh(playerUUID);
    }

    public static void handleClick(IEntityGUI player, ClickType clickType, int slot){
        GUISystem.guiService.handleClick(player, clickType, slot);
    }

    public static boolean hasOpenedGUI(IEntityGUI entity){
        return GUISystem.guiService.hasOpenedGUI(entity);
    }
}
