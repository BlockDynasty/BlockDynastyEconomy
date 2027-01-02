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

package net.blockdynasty.economy.hardcash.aplication.useCase.items.service;

import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;
import net.blockdynasty.economy.hardcash.domain.entity.currency.ItemStackCurrency;
import net.blockdynasty.economy.hardcash.domain.entity.currency.RecipeItemCurrency;
import net.blockdynasty.economy.hardcash.domain.entity.platform.HardCashCreator;
import net.blockdynasty.economy.hardcash.domain.service.ItemCreator;

import java.math.BigDecimal;

public class ItemBase64Creator implements ItemCreator {
    private HardCashCreator platform;
    public ItemBase64Creator(HardCashCreator platform) {
        this.platform = platform;
    }

    @Override
    public ItemStackCurrency create(ICurrency currency, BigDecimal amount) {
        return platform.createItemBase64(RecipeItemCurrency.builder()
                .setBase64ITEM(currency.getBase64Item())
                .build()
        );
    }

    @Override
    public ItemStackCurrency create(ICurrency currency) {
        return create(currency, null);
    }
}
