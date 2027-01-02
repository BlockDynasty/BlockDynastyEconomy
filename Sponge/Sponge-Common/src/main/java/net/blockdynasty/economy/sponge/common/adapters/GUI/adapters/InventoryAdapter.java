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

package net.blockdynasty.economy.sponge.common.adapters.GUI.adapters;

import net.blockdynasty.economy.gui.gui.components.IInventory;
import net.blockdynasty.economy.gui.gui.components.IItemStack;
import net.blockdynasty.economy.libs.abstractions.platform.recipes.RecipeInventory;
import org.spongepowered.api.item.inventory.ItemStack;
import org.spongepowered.api.item.inventory.type.ViewableInventory;

public class InventoryAdapter implements IInventory {
    private ViewableInventory inventory;
    private RecipeInventory recipeInventory;

    public InventoryAdapter(ViewableInventory inventory, RecipeInventory recipeInventory) {
        this.inventory = inventory;
        this.recipeInventory = recipeInventory;
    }

    @Override
    public void set(int slot, IItemStack item) {
        this.inventory.set(slot, (ItemStack) item.getHandle());
    }

    public RecipeInventory getRecipe() {
        return this.recipeInventory;
    }

    @Override
    public Object getHandle() {
        return inventory;
    }
}
