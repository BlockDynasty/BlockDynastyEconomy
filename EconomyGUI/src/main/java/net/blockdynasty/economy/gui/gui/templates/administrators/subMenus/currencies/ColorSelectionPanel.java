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

package net.blockdynasty.economy.gui.gui.templates.administrators.subMenus.currencies;

import net.blockdynasty.economy.core.aplication.useCase.currency.EditCurrencyUseCase;
import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;
import net.blockdynasty.economy.gui.gui.GUIFactory;
import net.blockdynasty.economy.gui.gui.components.IEntityGUI;
import net.blockdynasty.economy.gui.gui.components.IGUI;
import net.blockdynasty.economy.gui.gui.components.IItemStack;
import net.blockdynasty.economy.gui.gui.components.ITextInput;
import net.blockdynasty.economy.gui.gui.components.factory.Item;
import net.blockdynasty.economy.gui.gui.components.generics.AbstractPanel;
import net.blockdynasty.economy.gui.gui.components.generics.Button;
import net.blockdynasty.economy.libs.abstractions.platform.recipes.RecipeItem;
import net.blockdynasty.economy.libs.util.colors.ChatColor;
import net.blockdynasty.economy.libs.util.colors.Colors;
import net.blockdynasty.economy.libs.abstractions.platform.materials.Materials;

public class ColorSelectionPanel extends AbstractPanel {
    private final IEntityGUI player;
    private final ICurrency currency;
    private final EditCurrencyUseCase editCurrencyUseCase;
    private final ITextInput textInput;

    public ColorSelectionPanel(IEntityGUI player, ICurrency currency, EditCurrencyUseCase editCurrencyUseCase, IGUI parent, ITextInput textInput) {
        super("Select color", 5,player,parent);
        this.player = player;
        this.currency = currency;
        this.editCurrencyUseCase = editCurrencyUseCase;
        this.textInput = textInput;
        setupColorGUI();
    }

    private void setupColorGUI() {
        setButton(4, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.PAPER)
                        .setName("List Vanilla Colors")
                        .setLore("These colors ensure maximum compatibility between versions","Additionally you can enter Hexadecimal color for modern versions")
                        .build()))
                .build());

        setButton(10, Button.builder()
                .setItemStack(createColorItem(Materials.WHITE_WOOL, ChatColor.stringValueOf("WHITE"), "WHITE"))
                .setLeftClickAction(unused -> handleColorSelection("WHITE"))
                .build());

        setButton(11, Button.builder()
                .setItemStack(createColorItem(Materials.YELLOW_WOOL, ChatColor.stringValueOf("YELLOW"), "YELLOW"))
                .setLeftClickAction(unused -> handleColorSelection("YELLOW"))
                .build());

        setButton(12, Button.builder()
                .setItemStack(createColorItem(Materials.RED_WOOL, ChatColor.stringValueOf("RED"), "RED"))
                .setLeftClickAction(unused -> handleColorSelection("RED"))
                .build());

        setButton(13, Button.builder()
                .setItemStack(createColorItem(Materials.PINK_WOOL, ChatColor.stringValueOf("LIGHT_PURPLE"), "LIGHT_PURPLE"))
                .setLeftClickAction(unused -> handleColorSelection("LIGHT_PURPLE"))
                .build());
        
        setButton(14, Button.builder()
                .setItemStack(createColorItem(Materials.PURPLE_WOOL, ChatColor.stringValueOf("DARK_PURPLE"), "DARK_PURPLE"))
                .setLeftClickAction( unused -> handleColorSelection("DARK_PURPLE"))
                .build());

        setButton(15, Button.builder()
                .setItemStack(createColorItem(Materials.ORANGE_WOOL, ChatColor.stringValueOf("GOLD"), "GOLD"))
                .setLeftClickAction(unused -> handleColorSelection("GOLD"))
                .build());

        setButton(16, Button.builder()
                .setItemStack(createColorItem(Materials.LIME_WOOL, ChatColor.stringValueOf("GREEN"), "GREEN"))
                .setLeftClickAction(unused -> handleColorSelection("GREEN"))
                .build());

        setButton(19, Button.builder()
                .setItemStack(createColorItem(Materials.GRAY_WOOL, ChatColor.stringValueOf("GRAY"), "GRAY"))
                .setLeftClickAction(unused -> handleColorSelection("GRAY"))
                .build());

        setButton(20, Button.builder()
                .setItemStack(createColorItem(Materials.LIGHT_GRAY_WOOL, ChatColor.stringValueOf("DARK_GRAY"), "DARK_GRAY"))
                .setLeftClickAction(unused -> handleColorSelection("DARK_GRAY"))
                .build());

        setButton(21, Button.builder()
                .setItemStack(createColorItem(Materials.CYAN_WOOL, ChatColor.stringValueOf("AQUA"), "AQUA"))
                .setLeftClickAction(unused -> handleColorSelection("AQUA"))
                .build());

        setButton(22, Button.builder()
                .setItemStack(createColorItem(Materials.LIGHT_BLUE_WOOL, ChatColor.stringValueOf("BLUE"), "BLUE"))
                .setLeftClickAction(unused -> handleColorSelection("BLUE"))
                .build());

        setButton(23, Button.builder()
                .setItemStack(createColorItem(Materials.BLUE_WOOL, ChatColor.stringValueOf("DARK_BLUE"), "DARK_BLUE"))
                .setLeftClickAction(unused -> handleColorSelection("DARK_BLUE"))
                .build());

        setButton(24, Button.builder()
                .setItemStack(createColorItem(Materials.BROWN_WOOL, ChatColor.stringValueOf("DARK_RED"), "DARK_RED"))
                .setLeftClickAction(unused -> handleColorSelection("DARK_RED"))
                .build());

        setButton(25, Button.builder()
                .setItemStack(createColorItem(Materials.GREEN_WOOL, ChatColor.stringValueOf("DARK_GREEN"), "DARK_GREEN"))
                .setLeftClickAction(unused -> handleColorSelection("DARK_GREEN"))
                .build());

        setButton(32, Button.builder()
                .setItemStack(createColorItem(Materials.GRAY_WOOL, ChatColor.stringValueOf("BLACK"), "BLACK"))
                .setLeftClickAction(unused -> handleColorSelection("BLACK"))
                .build());

        setButton(30, Button.builder()
                .setItemStack(createColorItem(Materials.CYAN_WOOL, ChatColor.stringValueOf("DARK_AQUA"), "DARK_AQUA"))
                .setLeftClickAction(unused -> handleColorSelection("DARK_AQUA"))
                .build());

        setButton(39,Button.builder()
                .setItemStack( Item.of(RecipeItem.builder()
                        .setMaterial(Materials.NAME_TAG)
                        .setName("Input color Hex (#..)")
                        .build()))
                .setLeftClickAction(unused -> {
                    textInput.open(this, player, "Hexadecimal Color", "#", s -> {
                                try {
                                    editCurrencyUseCase.editColor(currency.getSingular(), s);
                                    player.sendMessage(ChatColor.stringValueOf(Colors.GREEN) + "[Bank] " + ChatColor.stringValueOf(Colors.GRAY) + "Color updated successfully to " + s + ".");
                                    GUIFactory.editCurrencyPanel(player, currency, getParent().getParent()).open();
                                } catch (Exception e) {
                                    player.sendMessage(ChatColor.stringValueOf(Colors.GREEN) + "[Bank]" + ChatColor.stringValueOf(Colors.RED) + " Error: " + ChatColor.stringValueOf(Colors.YELLOW) + e.getMessage());
                                    this.openParent();
                                }
                                return null;
                            });
                    })
                .build());

        setButton(40, Button.builder()
                .setItemStack( Item.of(RecipeItem.builder()
                        .setMaterial(Materials.BARRIER)
                        .setName(ChatColor.stringValueOf(Colors.RED) + "Back")
                        .setLore(ChatColor.stringValueOf(Colors.GRAY) + "Click to go back")
                        .build()))
                .setLeftClickAction(unused -> {this.openParent();})
                .build());
    }

    private void handleColorSelection(String colorName) {
        try {
            editCurrencyUseCase.editColor(currency.getSingular(), colorName);
            player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY) +"Color updated successfully to " + colorName + ".");
            GUIFactory.editCurrencyPanel(player,currency,getParent().getParent()).open();
        } catch (Exception e) {
            player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: "+ ChatColor.stringValueOf(Colors.YELLOW)+ e.getMessage());
            this.openParent();
        }
    }

    private IItemStack createColorItem(Materials material, String chatColor, String colorName) {
        return Item.of(RecipeItem.builder()
                .setMaterial(material)
                .setName(chatColor + colorName)
                .setLore(ChatColor.stringValueOf(Colors.GRAY)+"Click to select this color.",
                        chatColor + "Example: " + currency.getSingular())
                .build());
    }
}