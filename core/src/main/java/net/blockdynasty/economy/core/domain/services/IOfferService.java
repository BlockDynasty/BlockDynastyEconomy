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

package net.blockdynasty.economy.core.domain.services;

import net.blockdynasty.economy.core.domain.entities.account.Player;
import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;
import net.blockdynasty.economy.core.domain.entities.offers.IOffer;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface IOfferService {
    void addOffer(IOffer offer);

    IOffer createOffer(Player playerSender, Player playerReciber, BigDecimal amountCurrencyValue, BigDecimal amountCurrencyOffer, ICurrency currencyValue, ICurrency currencyOffer);

    IOffer getOfferBuyer(UUID playerId);

    IOffer getOfferSeller(UUID playerId);

    IOffer getOffer(UUID player1Id, UUID player2Id);

    List<IOffer> getOffersBuyer(UUID playerId);

    List<IOffer> getOffersSeller(UUID playerId);

    boolean cancelOffer(UUID player);

    boolean acceptOffer(UUID playerReceiver, UUID playerSender);

    boolean hasOfferTo(UUID player);

    void expireOffer(IOffer offer);

    void processNetworkEvent(String jsonEvent);

    void expireOfferFromEvent(IOffer offer);
}