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

package net.blockdynasty.economy.gui.gui.templates.administrators.subMenus.accounts;

import net.blockdynasty.economy.core.aplication.useCase.account.DeleteAccountUseCase;
import net.blockdynasty.economy.core.aplication.useCase.account.EditAccountUseCase;
import net.blockdynasty.economy.core.aplication.useCase.account.getAccountUseCase.GetAccountByPlayerUseCase;
import net.blockdynasty.economy.core.domain.entities.account.Account;
import net.blockdynasty.economy.core.domain.entities.account.Player;
import net.blockdynasty.economy.core.domain.result.Result;
import net.blockdynasty.economy.libs.abstractions.platform.entity.IPlayer;
import net.blockdynasty.economy.libs.abstractions.platform.scheduler.ContextualTask;
import net.blockdynasty.economy.gui.gui.components.PlatformGUI;
import net.blockdynasty.economy.gui.gui.GUIFactory;
import net.blockdynasty.economy.gui.gui.components.IGUI;
import net.blockdynasty.economy.gui.gui.components.IEntityGUI;
import net.blockdynasty.economy.gui.gui.components.ITextInput;
import net.blockdynasty.economy.gui.gui.components.factory.Item;
import net.blockdynasty.economy.gui.gui.components.generics.Button;
import net.blockdynasty.economy.libs.abstractions.platform.recipes.RecipeItem;
import net.blockdynasty.economy.libs.abstractions.platform.materials.Materials;
import net.blockdynasty.economy.gui.gui.components.generics.AbstractPanel;
import net.blockdynasty.economy.libs.util.colors.ChatColor;
import net.blockdynasty.economy.libs.util.colors.Colors;

public class EditAccountPanel extends AbstractPanel {
    private final DeleteAccountUseCase deleteAccountUseCase;
    private final EditAccountUseCase editAccountUseCase;
    private final GetAccountByPlayerUseCase getAccountByPlayerUseCase;
    private final PlatformGUI platformAdapter;
    private final ITextInput textInput;

    public EditAccountPanel(
            DeleteAccountUseCase deleteAccountUseCase,
            EditAccountUseCase editAccountUseCase,
            GetAccountByPlayerUseCase getAccountByPlayerUseCase,
            PlatformGUI platformAdapter,
            IEntityGUI sender, Player target, IGUI parent, ITextInput textInput) {
        super("Edit Account: "+target.getNickname(), 5,sender,parent);
        this.platformAdapter = platformAdapter;
        this.deleteAccountUseCase = deleteAccountUseCase;
        this.editAccountUseCase = editAccountUseCase;
        this.getAccountByPlayerUseCase = getAccountByPlayerUseCase;
        this.textInput = textInput;

        buttons(sender,target);
    }

    private void buttons(IEntityGUI sender, Player target) {
        setButton(15, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.REDSTONE)
                        .setName(ChatColor.stringValueOf(Colors.RED) + "Delete account")
                        .setLore("The player's account is deleted,before a confirmation")
                        .build()))
                .setLeftClickAction(f -> {
                    textInput.open(this, sender, "Delete: " + target.getNickname(), "Confirm yes/no", s -> {
                        if (s.equals("yes")) {
                            Result<Void> result = deleteAccountUseCase.execute(target);
                            if (result.isSuccess()) {
                                sender.sendMessage("The player has been eliminated " + target.getNickname());
                                IPlayer p = platformAdapter.getPlayer(target.getNickname());
                                if (p != null) {
                                    p.kickPlayer("Your economy account has been deleted.");
                                }
                                return null;
                            } else {
                                sender.sendMessage(result.getErrorMessage() + " " + result.getErrorCode());
                                return null;
                            }
                        } else {
                            this.open();
                            return null;
                        }
                    });
                })
                .build());

        setButton(22, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.PAPER)
                        .setName(ChatColor.stringValueOf(Colors.AQUA) + "Sell Command")
                        .setLore("Sell a command to a player", "Example: give <playername> <itemname> [amount]",
                                ChatColor.stringValueOf(Colors.RED) + "IMPORTANT: Enter the full command", ChatColor.stringValueOf(Colors.RED) + "including any necessary parameters, such as player name.")
                        .build()))
                .setLeftClickAction(f -> {
                    GUIFactory.sellCommandPanel(sender, target, this).open();
                })
                .build());

        setButton(40, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.BARRIER)
                        .setName(ChatColor.stringValueOf(Colors.RED) + "Back")
                        .setLore("Click to go back")
                        .build()
                ))
                .setLeftClickAction(f -> {
                    GUIFactory.accountSelectorToEdit(sender, this.getParent().getParent()).open();
                })
                .build());

        setButton(29, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.PAPER)
                        .setName(ChatColor.stringValueOf(Colors.AQUA) + "Deposit Currency")
                        .setLore("Deposit currency into the player's account")
                        .build()))
                .setLeftClickAction(f -> {
                    GUIFactory.depositPanel(sender, target, this).open();
                })
                .build());

        setButton(31, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.PAPER)
                        .setName(ChatColor.stringValueOf(Colors.AQUA) + "Set balance currency")
                        .setLore("Set the balance of a currency in the player's account")
                        .build()))
                .setLeftClickAction(f -> {
                    GUIFactory.setPanel(sender, target, this).open();
                })
                .build());

        setButton(33, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.PAPER)
                        .setName(ChatColor.stringValueOf(Colors.AQUA) + "Withdraw Currency")
                        .setLore("Withdraw currency from the player's account")
                        .build()))
                .setLeftClickAction(f -> {
                    GUIFactory.withdrawPanel(sender, target, this).open();
                })
                .build());

        setButton(11, Button.builder()
                .setItemStack(Item.of(RecipeItem.builder()
                        .setMaterial(Materials.BOOK)
                        .setName(ChatColor.stringValueOf(Colors.YELLOW) + "See Balance")
                        .setLore("See the balance of the player's account")
                        .build()))
                .setLeftClickAction(f -> {
                    GUIFactory.balancePanel(sender, target, this).open();
                })
                .build());

        //async
        setButton(13, Button.builder().
                setItemStack(Item.of(RecipeItem.builder().setMaterial(Materials.ICE).setName("Loading...").build()))
                .build());

        Runnable r = () -> {
            Result<Account> accRes = getAccountByPlayerUseCase.execute(target);
            if (accRes.isSuccess()) {
                boolean isBlocked = accRes.getValue().isBlocked();
                if (isBlocked) {
                    setButton(13, Button.builder()
                            .setItemStack(Item.of(RecipeItem.builder()
                                    .setMaterial(Materials.RED_CONCRETE)
                                    .setName(ChatColor.stringValueOf(Colors.RED)+"Account is blocked")
                                    .setLore("Click to unblock transactions","This affects:","Withdraw","Deposit","Transfer", "Pay","Trade","Exchange","All economy op")
                                    .build()))
                            .setLeftClickAction(  f -> {
                                Result<Void>result= editAccountUseCase.unblockAccount(target.getUuid());
                                if (result.isSuccess()){
                                    GUIFactory.editAccountPanel( sender, target, this.getParent()).open();
                                }
                                else {
                                    sender.sendMessage(result.getErrorMessage()+" "+ result.getErrorCode());
                                }
                            })
                            .build());
                } else {
                    setButton(13, Button.builder()
                            .setItemStack(Item.of(RecipeItem.builder()
                                    .setMaterial(Materials.LIME_CONCRETE)
                                    .setName(ChatColor.stringValueOf(Colors.GREEN)+"Account is enabled")
                                    .setLore("Click to block transactions Account","This affects:","Withdraw","Deposit","Transfer", "Pay","Trade","Exchange","All economy op")
                                    .build()))
                            .setLeftClickAction(f -> {
                                Result<Void>result= editAccountUseCase.blockAccount(target.getUuid());
                                if (result.isSuccess()){
                                    GUIFactory.editAccountPanel( sender, target, this.getParent()).open();
                                }
                                else {
                                    sender.sendMessage(result.getErrorMessage()+" "+ result.getErrorCode());
                                }
                            })
                            .build());
                }
            }
        };
        platformAdapter.getScheduler().runAsync(ContextualTask.build(r, sender));
    }
}