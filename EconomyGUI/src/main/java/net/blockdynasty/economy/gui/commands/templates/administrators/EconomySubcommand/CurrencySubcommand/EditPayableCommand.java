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

package net.blockdynasty.economy.gui.commands.templates.administrators.EconomySubcommand.CurrencySubcommand;

import net.blockdynasty.economy.core.aplication.useCase.currency.EditCurrencyUseCase;
import net.blockdynasty.economy.core.domain.entities.currency.Exceptions.CurrencyNotFoundException;
import net.blockdynasty.economy.core.domain.persistence.Exceptions.TransactionException;
import net.blockdynasty.economy.gui.commands.abstractions.IEntityCommands;
import net.blockdynasty.economy.gui.commands.abstractions.AbstractCommand;

import java.util.List;

public class EditPayableCommand extends AbstractCommand {
    private final EditCurrencyUseCase toggleFeaturesUseCase;

    public EditPayableCommand(EditCurrencyUseCase toggleFeaturesUseCase) {
        super("payable","", List.of("currency"));
        this.toggleFeaturesUseCase = toggleFeaturesUseCase;
    }

    @Override
    public boolean executeDelegation(IEntityCommands sender, String[] args) {
        String currencyName = args[0];

        try {
            toggleFeaturesUseCase.togglePayable(currencyName);
            sender.sendMessage( "Toggled payability for " + currencyName);
        } catch (CurrencyNotFoundException e) {
            sender.sendMessage("Unknown currency.");
        } catch (TransactionException e) {
            sender.sendMessage("An error occurred while toggling payability for " + currencyName);
        }

        return true;
    }
}
