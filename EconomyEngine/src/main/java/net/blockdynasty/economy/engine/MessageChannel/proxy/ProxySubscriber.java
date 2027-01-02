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

package net.blockdynasty.economy.engine.MessageChannel.proxy;

import net.blockdynasty.economy.core.aplication.events.EventManager;
import net.blockdynasty.economy.core.domain.services.IAccountService;
import net.blockdynasty.economy.core.domain.services.ICurrencyService;
import net.blockdynasty.economy.core.domain.services.IOfferService;
import net.blockdynasty.economy.engine.MessageChannel.Subscriber;
import net.blockdynasty.economy.libs.abstractions.platform.IProxySubscriber;
import net.blockdynasty.economy.engine.platform.IPlatform;
import net.blockdynasty.economy.libs.services.Console;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

public class ProxySubscriber extends Subscriber implements IProxySubscriber {
    public ProxySubscriber(IPlatform platformAdapter, IOfferService offerService, ICurrencyService currencyService, IAccountService accountService, EventManager eventManager) {
        super(platformAdapter, offerService, currencyService, accountService, eventManager);
        platformAdapter.registerMessageChannel(this);
    }

    @Override
    public void onPluginMessageReceived(String channel, byte[] bytecode) {
        if (!channel.equals(ProxyData.getChannelName())) {
            return;
        }
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytecode))) {
            String message = in.readUTF();
            super.processMessage(message);
        }catch (IOException exception){
            Console.logError(exception.getMessage());
        }
    }
}
