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

package net.blockdynasty.economy.core.aplication.services;

import net.blockdynasty.economy.core.aplication.events.EventManager;
import net.blockdynasty.economy.core.aplication.events.EventManagerProvider;
import net.blockdynasty.economy.core.domain.persistence.entities.IRepository;
import net.blockdynasty.economy.core.domain.services.IAccountService;
import net.blockdynasty.economy.core.domain.services.ICurrencyService;
import net.blockdynasty.economy.core.domain.services.IOfferService;
import net.blockdynasty.economy.core.domain.services.courier.Courier;

//todo make private
public class ServicesManager {
    private final ICurrencyService currencyService;
    private final IAccountService accountService;
    private final IOfferService offerService;
    private final EventManager eventManager;

    public ServicesManager(IRepository repository, int cacheTopMinutes, Courier courier) {
        this.currencyService = new CurrencyService(repository);
        this.accountService = new AccountService(cacheTopMinutes,repository,currencyService);
        this.eventManager = EventManagerProvider.get();
        this.offerService = new OfferService(courier,eventManager);
    }

    public ICurrencyService getCurrencyService() {
        return currencyService;
    }
    public IAccountService getAccountService() {
        return accountService;
    }
    public IOfferService getOfferService() {
        return offerService;
    }
    public EventManager getEventManager() {
        return eventManager;
    }
}
