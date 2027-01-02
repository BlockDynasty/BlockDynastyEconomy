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

package net.blockdynasty.economy.gui.commands.templates.administrators.EconomySubcommand.CurrencySubcommand;

import net.blockdynasty.economy.core.aplication.useCase.currency.SearchCurrencyUseCase;
import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;
import net.blockdynasty.economy.gui.commands.abstractions.IEntityCommands;
import net.blockdynasty.economy.gui.commands.abstractions.AbstractCommand;
import net.blockdynasty.economy.libs.util.colors.ChatColor;

import java.util.List;

public class ListCommand extends AbstractCommand {
    private final SearchCurrencyUseCase searchCurrencyUseCase;

    public ListCommand(SearchCurrencyUseCase searchCurrencyUseCase){
        super("list","");
        this.searchCurrencyUseCase = searchCurrencyUseCase;
    }

    @Override
    public boolean executeDelegation(IEntityCommands sender, String[] args) {
        List<ICurrency> currencies = searchCurrencyUseCase.getCurrencies();
        sender.sendMessage( "There are " + currencies.size() + " currencies.");
        for (ICurrency currency : currencies) {
            sender.sendMessage(">> " + ChatColor.stringValueOf(currency.getColor()) + currency.getSingular());
        }
        return true;
    }
}
