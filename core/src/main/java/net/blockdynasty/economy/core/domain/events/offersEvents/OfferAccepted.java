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

package net.blockdynasty.economy.core.domain.events.offersEvents;

import net.blockdynasty.economy.core.domain.entities.offers.IOffer;
import net.blockdynasty.economy.core.domain.services.IOfferService;

public class OfferAccepted extends OfferEvent{

    public OfferAccepted(IOffer offer) {
        super(offer);
    }

    @Override
    public void syncOffer(IOfferService offerService) {
        IOffer offer = getOffer();
        offerService.acceptOffer(offer.getComprador().getUuid(),offer.getVendedor().getUuid());
    }

}
