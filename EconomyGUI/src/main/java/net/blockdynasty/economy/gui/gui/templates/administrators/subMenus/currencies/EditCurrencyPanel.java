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
import net.blockdynasty.economy.hardcash.aplication.useCase.HardCashUseCaseFactory;
import net.blockdynasty.economy.hardcash.domain.entity.currency.ItemStackCurrency;
import net.blockdynasty.economy.gui.gui.GUIFactory;
import net.blockdynasty.economy.gui.gui.components.IEntityGUI;
import net.blockdynasty.economy.gui.gui.components.IGUI;
import net.blockdynasty.economy.gui.gui.components.ITextInput;
import net.blockdynasty.economy.gui.gui.components.factory.Item;
import net.blockdynasty.economy.gui.gui.components.generics.Button;
import net.blockdynasty.economy.libs.abstractions.platform.recipes.RecipeItem;
import net.blockdynasty.economy.gui.util.TextureValidator;
import net.blockdynasty.economy.libs.abstractions.platform.materials.Materials;
import net.blockdynasty.economy.gui.gui.components.generics.AbstractPanel;
import net.blockdynasty.economy.libs.util.colors.ChatColor;
import net.blockdynasty.economy.libs.util.colors.Colors;
import net.blockdynasty.economy.libs.services.messages.Message;

import java.util.Map;

public class EditCurrencyPanel extends AbstractPanel {
    private final IEntityGUI player;
    private final ICurrency currency;
    private final EditCurrencyUseCase editCurrencyUseCase;
    private final ITextInput textInput;

    public EditCurrencyPanel(IEntityGUI player, ICurrency currency, EditCurrencyUseCase editCurrencyUseCase, IGUI parentGUI, ITextInput textInput) {
        super(Message.process(Map.of("currency",currency.getSingular()),"EditCurrencyPanel.title"), 5,player, parentGUI);
        this.player = player;
        this.currency = currency;
        this.textInput = textInput;
        this.editCurrencyUseCase =editCurrencyUseCase;

        setupGUI();
    }

    private void setupGUI() {
        // Current currency info
        String color = ChatColor.stringValueOf(currency.getColor());
        setButton(4, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setBase64Item(currency.getBase64Item())
                        .setMaterial(Materials.match(currency.getMaterial()))
                        .setName(Message.process(Map.of("currency", color + currency.getSingular() + " / " + currency.getPlural()), "EditCurrencyPanel.button1.nameItem"))
                        .setTexture(currency.getTexture())
                        .setLore(Message.processLines(Map.of(
                                "symbol", color + currency.getSymbol(),
                                "Icon", color + currency.getMaterial(),
                                "color", color + currency.getColor(),
                                "balance", color + currency.getDefaultBalance(),
                                "rate", color + currency.getExchangeRate(),
                                "transferable", (currency.isTransferable() ? ChatColor.stringValueOf(Colors.GREEN) + "Yes" : ChatColor.stringValueOf(Colors.RED) + "No"),
                                "default", (currency.isDefaultCurrency() ? ChatColor.stringValueOf(Colors.GREEN) + "Yes" : ChatColor.stringValueOf(Colors.RED) + "No"),
                                "decimals", (currency.isDecimalSupported() ? ChatColor.stringValueOf(Colors.GREEN) + "Yes" : ChatColor.stringValueOf(Colors.RED) + "No")), "EditCurrencyPanel.button1.lore"))
                        .build()))
                .build());

        // Edit Start Balance button
        setButton(10, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.EMERALD_BLOCK)
                        .setName(Message.process(Map.of("color", ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button2.nameItem"))
                        .setLore(Message.process(Map.of("color", ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button2.lore"))
                        .build()))
                .setLeftClickAction(f -> {
                    openStartBalanceInput();
                })
                .build());

        // Set Currency Rate button
        setButton(11, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.GOLD_NUGGET)
                        .setName(Message.process(Map.of("color", ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button3.nameItem"))
                        .setLore(Message.process(Map.of("color", ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button3.lore"))
                        .build()))
                .setLeftClickAction(unused -> {
                    openExchangeRateInput();
                })
                .build());

        setButton(20, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.BOOK)
                        .setName(ChatColor.stringValueOf(Colors.GREEN) + "Whitelist currencies for Exchange")
                        .setLore("In this section you can decide which currencies ", "you will allow this currency to be exchanged with.")
                        .build()))
                .setLeftClickAction(f -> {
                    GUIFactory.currencyListExchange(player, currency, this).open();
                })
                .build());

        // Edit Color button
        setButton(15, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.LIME_DYE)
                        .setName(Message.process(Map.of("color", ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button4.nameItem"))
                        .setLore(Message.process(Map.of("color", ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button4.lore"))
                        .build()))
                .setLeftClickAction(f -> {
                    openColorSelectionGUI();
                })
                .build());

        // Edit Texture URL button
        setButton(16, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.EMERALD)
                        .setName(ChatColor.stringValueOf(Colors.GREEN) + "Add texture URL or Base64")
                        .setLore("This option allows you to add custom",
                                "heads for this currency",
                                "example url: http://textures.minecraft.net/texture/...",
                                "You can find them at:" + ChatColor.stringValueOf(Colors.GREEN) + "https://minecraft-heads.com", "For developers")
                        .build()))
                .setLeftClickAction(f -> {
                    textInput.asInputChat().open(this, player, "Texture URL or Base64: " + currency.getSingular(), currency.getTexture()+ChatColor.stringValueOf(Colors.WHITE)+" Type: "+ChatColor.stringValueOf(Colors.RED)+"clear"+ChatColor.stringValueOf(Colors.WHITE)+" to clear texture.", s -> {
                        String stringUrl = TextureValidator.validateInput(s);
                        if(stringUrl != null){
                            try {
                                editCurrencyUseCase.editTexture(currency.getSingular(), stringUrl);
                                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN) + "[Bank] " + ChatColor.stringValueOf(Colors.GRAY) + "Texture updated successfully.");
                                openEditCurrencyGUI();
                            } catch (Exception e) {
                                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN) + "[Bank] " + ChatColor.stringValueOf(Colors.RED) + "Error: " + e.getMessage());
                                openEditCurrencyGUI();
                            }
                        }else{
                            player.sendMessage(ChatColor.stringValueOf(Colors.GREEN) + "[Bank] " + ChatColor.stringValueOf(Colors.RED) + "Error: Invalid texture URL or Base64 input.");
                            openEditCurrencyGUI();
                        }
                        return null;
                    });
                })
                .build());

        // Edit Symbol button
        setButton(19,Button.builder()
                .setItemStack( Item.of(RecipeItem.builder()
                        .setMaterial(Materials.NAME_TAG)
                        .setName(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button5.nameItem"))
                        .setLore(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button5.lore"))
                        .build()))
                .setLeftClickAction(f -> {openSymbolInput();})
                .build());

        // Set Default Currency button
        setButton(13, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.NETHER_STAR)
                        .setName(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button6.nameItem"))
                        .setLore(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button6.lore"))
                        .build()))
                .setLeftClickAction(f -> {
                    try {
                        editCurrencyUseCase.setDefaultCurrency(currency.getSingular());
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY) + currency.getSingular() + " is now the default currency.");
                        openEditCurrencyGUI();
                    } catch (Exception e) {
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                        openEditCurrencyGUI();
                    }
                }).build());

        setButton(33, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(currency.isPhysicalItemSupported() ? Materials.LIME_CONCRETE: Materials.RED_CONCRETE)
                        .setName(currency.isPhysicalItemSupported() ? "Physical item support: "+ ChatColor.stringValueOf(Colors.GREEN)+"Activated" : "Physical item support: "+ChatColor.stringValueOf(Colors.RED)+"Disabled")
                        .setLore(ChatColor.stringValueOf(Colors.GRAY)+"Click to " + (currency.isPhysicalItemSupported() ? "Disable" : "Enable"),
                                "This option enable or disable the possibility ",
                                "of using physical items to Withdraw an Deposit this currency")
                        .build()))
                .setLeftClickAction( f -> {
                    try {
                        editCurrencyUseCase.editPhysicalItemSupported(currency.getSingular(), !currency.isPhysicalItemSupported());
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] Physical item support option changed.");
                        openEditCurrencyGUI();
                    } catch (Exception e) {
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                        openEditCurrencyGUI();
                    }
                })
                .build());

        // Toggle Payable button
        setButton(22, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(currency.isTransferable() ? Materials.LIME_CONCRETE: Materials.RED_CONCRETE)
                        .setName(currency.isTransferable() ? "Transferable: "+ ChatColor.stringValueOf(Colors.GREEN)+"Activated" : "Transferable: "+ChatColor.stringValueOf(Colors.RED)+"Disabled")
                        .setLore(ChatColor.stringValueOf(Colors.GRAY)+"Click to " + (currency.isTransferable() ? "Disable" : "Enable"),"This option affects:","Transfer","Pay","Trade/Offers")
                        .build()))
                .setLeftClickAction(f -> {
                    try {
                        editCurrencyUseCase.togglePayable(currency.getSingular());
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY)+"Transfer option changed");
                        openEditCurrencyGUI();
                    } catch (Exception e) {
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] Error: " + e.getMessage());
                        openEditCurrencyGUI();
                    }
                }).build());
        // Edit Singular Name button
        setButton(28, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.PAPER)
                        .setName(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button7.nameItem"))
                        .setLore(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button7.lore"))
                        .build()))
                .setLeftClickAction(f -> {openSingularNameInput();})
                .build());

        // Edit Plural Name button

        setButton(29, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.BOOK)
                        .setName(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.GREEN)), "EditCurrencyPanel.button8.nameItem"))
                        .setLore(Message.process(Map.of("color",ChatColor.stringValueOf(Colors.WHITE)), "EditCurrencyPanel.button8.lore"))
                        .build()))
                .setLeftClickAction(f -> {openPluralNameInput();})
                .build());

        // Toggle Decimals button
        setButton(31, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(currency.isDecimalSupported() ? Materials.LIME_CONCRETE : Materials.RED_CONCRETE)
                        .setName(currency.isDecimalSupported() ? "Decimals support: "+ ChatColor.stringValueOf(Colors.GREEN)+"Activated" : "Decimals support: "+ChatColor.stringValueOf(Colors.RED)+"Disabled")
                        .setLore("Click to " + (currency.isDecimalSupported() ? "Disable" : "Enable") + " decimal support")
                        .build()))
                .setLeftClickAction(f -> {
                    try {
                        editCurrencyUseCase.toggleDecimals(currency.getSingular());
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] Decimal support changed.");
                        openEditCurrencyGUI();
                    } catch (Exception e) {
                        player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] Error: " + e.getMessage());
                        openEditCurrencyGUI();
                    }
                }).build());

        setButton(34, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder().setMaterial(Materials.BEDROCK)
                        .setName("Select item to represent Physical currency")
                        .setLore("Click to select an item that will represent",
                                "this currency when using the ItemsBasedEconomy",
                                "Physical item support: "+(currency.isPhysicalItemSupported() ? ChatColor.stringValueOf(Colors.GREEN)+"Activated" : ChatColor.stringValueOf(Colors.RED)+"Disabled"),
                                ChatColor.stringValueOf(Colors.GREEN)+"#Use the item in your hand, item or Empty to clear")
                        .build()))
                .setLeftClickAction(
                        e ->{
                            try {
                                ItemStackCurrency item = e.asEntityHardCash().takeHandItem();
                                if (item.isNull()) {
                                    editCurrencyUseCase.editBase64Item(currency.getSingular(), "");
                                }else{
                                    editCurrencyUseCase.editBase64Item(currency.getSingular(), item.asBase64());
                                }
                                HardCashUseCaseFactory.getCacheCurrencyItems().updateCurrencies();
                                player.sendMessage("Material updated successfully.");
                                GUIFactory.editCurrencyPanel(player,currency, parent.getParent()).open();
                            }catch (Exception ex){
                                player.sendMessage("Error: "+ ex.getMessage());
                            }
                        })
                .build());

        setButton(25, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setName("Select ICON Material")
                        .setLore("Select Material to represent this currency",
                                "this is only representative")
                        .setMaterial(Materials.LAPIS_LAZULI).build()))
                .setLeftClickAction(f -> {
                    GUIFactory.materialSelectorPanel(player,this,currency).open();
                })
                .build()
        );

        // Back button
        setButton(40, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.BARRIER)
                        .setName(ChatColor.stringValueOf(Colors.RED)+"Back")
                        .setLore(ChatColor.stringValueOf(Colors.GRAY)+"Click to go back")
                        .build()))
                .setLeftClickAction(f -> {GUIFactory.currencyListToEditPanel(player, this.getParent().getParent()).open();})
                .build());
    }

    private void openEditCurrencyGUI() {
        GUIFactory.editCurrencyPanel(player, currency, this.getParent()).open();
    }

    private void openColorSelectionGUI() {
        GUIFactory.colorSelectorPanel(player,currency,this).open();
    }

    private void openStartBalanceInput(){
        textInput.open(this,player,"Initial balance:"+currency.getSingular(),currency.getDefaultBalance().toString(), s->{
            try {
                double startBal = Double.parseDouble(s);
                try {
                    editCurrencyUseCase.editStartBal(currency.getSingular(), startBal);
                    player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY)+"Initial balance updated correctly.");
                    openEditCurrencyGUI();
                } catch (Exception e) {
                    player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                    openEditCurrencyGUI();
                }
            }catch (NumberFormatException e){
                return "Invalid format";
            }
            return null;
        });
    }

    private void openExchangeRateInput(){
        textInput.open(this,player,"Exchange rate:"+currency.getSingular(),String.valueOf(currency.getExchangeRate()),s->{
            try {
                double rate = Double.parseDouble(s);
                try {
                    editCurrencyUseCase.setCurrencyRate(currency.getSingular(), rate);
                    player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY)+"Exchange rate updated correctly.");
                    openEditCurrencyGUI();
                } catch (Exception e) {
                    player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                    openEditCurrencyGUI();
                }
            } catch (NumberFormatException e) {
                return "Invalid format";
            }
            return null;
        });
    }

    private void openSymbolInput(){
        textInput.open(this,player,"Symbol:"+currency.getSingular(),currency.getSymbol(),s ->{
            try {
                editCurrencyUseCase.editSymbol(currency.getSingular(), s);
                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY)+"Symbol updated successfully.");
                openEditCurrencyGUI();
            } catch (Exception e) {
                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                openEditCurrencyGUI();
            }
            return null;
        });
    }

    private void openSingularNameInput(){
        textInput.open(this,player,"Singular Name",currency.getSingular(), s ->{
            try {
                editCurrencyUseCase.setSingularName(currency.getSingular(), s);
                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY)+"Singular name updated correctly.");
                openEditCurrencyGUI();
            } catch (Exception e) {
                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                openEditCurrencyGUI();
            }
            return null;
        });
    }

    private void openPluralNameInput() {
        textInput.open(this,player,"Plural Name", currency.getPlural(),s->{
            try {
                editCurrencyUseCase.setPluralName(currency.getSingular(), s);
                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.GRAY)+"Plural noun updated correctly.");
                openEditCurrencyGUI();
            } catch (Exception e) {
                player.sendMessage(ChatColor.stringValueOf(Colors.GREEN)+"[Bank] "+ChatColor.stringValueOf(Colors.RED)+"Error: " + e.getMessage());
                openEditCurrencyGUI();
            }
            return null;
        });
    }
}
