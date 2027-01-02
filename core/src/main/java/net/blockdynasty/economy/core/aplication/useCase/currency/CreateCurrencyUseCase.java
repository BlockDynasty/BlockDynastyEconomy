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

package net.blockdynasty.economy.core.aplication.useCase.currency;

import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;
import net.blockdynasty.economy.core.domain.services.IAccountService;
import net.blockdynasty.economy.core.domain.services.courier.Courier;
import net.blockdynasty.economy.core.domain.entities.currency.Currency;
import net.blockdynasty.economy.core.domain.entities.currency.Exceptions.CurrencyAlreadyExist;
import net.blockdynasty.economy.core.domain.persistence.Exceptions.TransactionException;
import net.blockdynasty.economy.core.domain.persistence.entities.IRepository;
import net.blockdynasty.economy.core.domain.services.ICurrencyService;
import net.blockdynasty.economy.core.domain.services.courier.Message;

public class CreateCurrencyUseCase {
    private final ICurrencyService currencyService;
    private final IRepository dataStore;
    private final Courier updateForwarder;
    private final IAccountService accountService;

    public CreateCurrencyUseCase(ICurrencyService currencyService, IAccountService accountService, Courier updateForwarder, IRepository dataStore) {
        this.currencyService = currencyService;
        this.accountService = accountService;
        this.dataStore = dataStore;
        this.updateForwarder = updateForwarder;
    }

    public void execute(String singular, String plural){
        if (currencyService.currencyExist(singular) || currencyService.currencyExist(plural)){
            throw new CurrencyAlreadyExist("Currency already exist");
        }
        ICurrency currency = Currency.builder().setSingular(singular).setPlural(plural).build();
        currency.setExchangeRate(1.0);
        if(currencyService.getCurrencies().isEmpty()) {  //setear por defecto si es la unica moneda en el sistema
            currency.setDefaultCurrency(true);
        }
        try {
            dataStore.saveCurrency(currency);
            currencyService.add(currency);//cache
            accountService.syncDbWithOnlineAccounts();
            if (updateForwarder != null){
                updateForwarder.sendUpdateMessage(Message.builder()
                        .setType(Message.Type.CURRENCY)
                        .setTarget(currency.getUuid())
                        .build());
            }
        }catch (TransactionException e){
            throw new TransactionException("Error creating currency");
        }
    }
}
