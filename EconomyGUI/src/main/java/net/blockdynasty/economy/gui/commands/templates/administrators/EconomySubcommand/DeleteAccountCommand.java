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

package net.blockdynasty.economy.gui.commands.templates.administrators.EconomySubcommand;

import net.blockdynasty.economy.core.aplication.useCase.account.DeleteAccountUseCase;
import net.blockdynasty.economy.core.domain.result.Result;
import net.blockdynasty.economy.libs.abstractions.platform.entity.IPlayer;
import net.blockdynasty.economy.gui.commands.PlatformCommand;
import net.blockdynasty.economy.gui.commands.abstractions.IEntityCommands;
import net.blockdynasty.economy.gui.commands.abstractions.AbstractCommand;

import java.util.List;

public class DeleteAccountCommand extends AbstractCommand {
    private final DeleteAccountUseCase deleteAccountUseCase;
    private final PlatformCommand platformAdapter;

    public DeleteAccountCommand(DeleteAccountUseCase deleteAccountUseCase, PlatformCommand platformAdapter) {
        super("deleteAccount","", List.of("player"));
        this.platformAdapter = platformAdapter;
        this.deleteAccountUseCase = deleteAccountUseCase;
    }

    @Override
    public boolean executeDelegation(IEntityCommands sender, String[] args) {
        String playerName = args[0];
        IPlayer player = platformAdapter.getPlayer(playerName);
        Result<Void> result =deleteAccountUseCase.execute(playerName);
        if (result.isSuccess()) {
            sender.kickPlayer("Your account has been deleted by an administrator.");
        }
        return true;
    }
}
