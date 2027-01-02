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

package net.blockdynasty.economy.engine.platform.listeners;

import net.blockdynasty.economy.core.aplication.events.EventManager;
import net.blockdynasty.economy.core.aplication.events.EventManagerProvider;
import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;
import net.blockdynasty.economy.core.domain.entities.offers.IOffer;
import net.blockdynasty.economy.core.domain.events.Context;
import net.blockdynasty.economy.core.domain.events.Event;
import net.blockdynasty.economy.core.domain.events.EventHandler;
import net.blockdynasty.economy.core.domain.events.offersEvents.OfferAccepted;
import net.blockdynasty.economy.core.domain.events.offersEvents.OfferCanceled;
import net.blockdynasty.economy.core.domain.events.offersEvents.OfferCreated;
import net.blockdynasty.economy.core.domain.events.offersEvents.OfferExpired;
import net.blockdynasty.economy.libs.abstractions.platform.entity.IPlayer;
import net.blockdynasty.economy.gui.gui.GUISystem;
import net.blockdynasty.economy.libs.abstractions.platform.scheduler.ContextualTask;
import net.blockdynasty.economy.core.domain.events.transactionsEvents.*;
import net.blockdynasty.economy.libs.services.Console;
import net.blockdynasty.economy.libs.util.colors.ChatColor;
import net.blockdynasty.economy.engine.platform.IPlatform;
import net.blockdynasty.economy.engine.services.Message;

import java.math.BigDecimal;
import java.util.Map;

public class EventListener {
    private static final Map<Class<? extends Event>, EventHandler<? extends Event>> handlers = new java.util.LinkedHashMap<>();

    public static void register(EventManager eventManager, IPlatform platformAdapter) {
        EventHandler<PayEvent> payHandler = event ->{
            IPlayer player = platformAdapter.getPlayer(event.getPayer().getNickname());
            IPlayer target = platformAdapter.getPlayer(event.getReceived().getNickname());

            ICurrency currency = event.getCurrency();
            String format = currency.format(event.getAmount());
            String receiverName = event.getReceived().getNickname();
            String senderName = event.getPayer().getNickname();

            if (player != null){
                player.sendMessage(Message.process(Map.of("currency",ChatColor.stringValueOf(currency.getColor())+format, "playerName",receiverName),"pay1"));
                player.playNotificationSound();

                Runnable task=()->{
                    GUISystem.refresh(player.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , player));
            }

            if (target != null){
                target.sendMessage(Message.process(Map.of("currency",ChatColor.stringValueOf(currency.getColor())+format,"playerName",senderName),"pay2"));
                target.playNotificationSound();

                Runnable task=()->{
                    GUISystem.refresh(target.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , target));
            }
        };
        handlers.put(PayEvent.class, payHandler);

        EventHandler<TransferEvent> transferHandler = event ->  {
            IPlayer player = platformAdapter.getPlayer(event.getFromPlayer().getNickname());
            IPlayer target = platformAdapter.getPlayer(event.getToPlayer().getNickname());

            ICurrency currency = event.getCurrency();
            String format = currency.format(event.getAmount());
            String receiverName = event.getToPlayer().getNickname();
            String senderName = event.getFromPlayer().getNickname();


            if (player != null) {
                player.sendMessage(Message.process(Map.of("currency",ChatColor.stringValueOf(currency.getColor())+format, "playerName",receiverName),"transfer1"));
                player.playNotificationSound();

                Runnable task=()->{
                    GUISystem.refresh(player.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , player));
            }

            if (target != null) {
                target.sendMessage(Message.process(Map.of("currency",ChatColor.stringValueOf(currency.getColor())+format, "playerName",senderName),"transfer2"));
                target.playNotificationSound();

                Runnable task=()->{
                    GUISystem.refresh(target.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , target));
            }
        };
        handlers.put(TransferEvent.class, transferHandler);

        EventHandler<ExchangeEvent> exchangeHandler = event -> {
            IPlayer player = platformAdapter.getPlayer(event.getPlayer().getNickname());

            ICurrency fromCurrency = event.getFromCurrency();
            String fromFormat = fromCurrency.format(event.getAmount());

            ICurrency toCurrency = event.getToCurrency();
            String toFormat = toCurrency.format(event.getExchangedAmount());

            if (player != null) {
                player.sendMessage(Message.process(Map.of("fromCurrency",ChatColor.stringValueOf(fromCurrency.getColor())+fromFormat,"toCurrency",ChatColor.stringValueOf(toCurrency.getColor())+toFormat),"exchange"));
                player.playNotificationSound();
            }
        };
        handlers.put(ExchangeEvent.class, exchangeHandler);

        EventHandler<TradeEvent> tradeHandler = event -> {
            IPlayer sender = platformAdapter.getPlayer(event.getFromPlayer().getNickname());
            IPlayer receiver = platformAdapter.getPlayer(event.getToPlayer().getNickname());

            ICurrency fromCurrency = event.getCurrencyFrom();
            String fromFormat = fromCurrency.format(event.getAmountFrom());

            ICurrency toCurrency = event.getCurrencyTo();
            String toFormat = toCurrency.format(event.getAmountTo());

            if (sender != null ) {
                sender.sendMessage(Message.process(
                        Map.of("fromCurrency",ChatColor.stringValueOf(fromCurrency.getColor())+fromFormat,
                                "toCurrency",ChatColor.stringValueOf(toCurrency.getColor())+toFormat,
                                "playerName",event.getToPlayer().getNickname()
                        ),"trade1"));
                sender.playNotificationSound();

                Runnable task=()->{
                    GUISystem.refresh(sender.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , sender));

            }
            if (receiver != null){
                receiver.sendMessage(Message.process(
                        Map.of("fromCurrency",ChatColor.stringValueOf(fromCurrency.getColor())+fromFormat,
                                "toCurrency",ChatColor.stringValueOf(toCurrency.getColor())+toFormat,
                                "playerName",event.getFromPlayer().getNickname()
                        ),"trade2"));
                receiver.playNotificationSound();

                Runnable task=()->{
                    GUISystem.refresh(receiver.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , receiver));
            }

        };
        handlers.put(TradeEvent.class, tradeHandler);

        EventHandler<DepositEvent> depositHandler = event -> {
            if (event.getContext() == Context.COMMAND){
                IPlayer player = platformAdapter.getPlayer(event.getPlayer().getNickname());
                if (player != null) {
                    player.sendMessage(Message.process(Map.of(
                            "currency",ChatColor.stringValueOf(event.getCurrency().getColor()) +event.getCurrency().format(event.getAmount())
                    ),"deposit"));
                    player.playNotificationSound();

                    Runnable task=()->{
                        GUISystem.refresh(player.getUniqueId());
                    };
                    platformAdapter.getScheduler().run(ContextualTask.build(task , player));
                }
            }

        };
        handlers.put(DepositEvent.class, depositHandler);

        EventHandler<WithdrawEvent> withdrawHandler = event -> {
            if (event.getContext() == Context.COMMAND){
                IPlayer player = platformAdapter.getPlayer(event.getPlayer().getNickname());
                if (player != null) {
                    player.sendMessage(Message.process(Map.of(
                            "currency",ChatColor.stringValueOf(event.getCurrency().getColor()) +event.getCurrency().format(event.getAmount())
                    ),"withdraw"));
                    player.playNotificationSound();

                    Runnable task=()->{
                        GUISystem.refresh(player.getUniqueId());
                    };
                    platformAdapter.getScheduler().run(ContextualTask.build(task , player));
                }
            }
        };
        handlers.put(WithdrawEvent.class, withdrawHandler);

        EventHandler<SetEvent> setHandler = event -> {
            if (event.getContext() == Context.COMMAND){
                IPlayer player = platformAdapter.getPlayer(event.getPlayer().getNickname());
                if (player != null) {
                    player.sendMessage(Message.process(Map.of(
                            "currency",ChatColor.stringValueOf(event.getCurrency().getColor()) +event.getCurrency().format(event.getAmount())
                    ),"set"));
                    player.playNotificationSound();

                    Runnable task=()->{
                        GUISystem.refresh(player.getUniqueId());
                    };
                    platformAdapter.getScheduler().run(ContextualTask.build(task , player));
                }
            }
        };
        handlers.put(SetEvent.class, setHandler);

        EventHandler<OfferCreated> offerHandler = event -> {
            IOffer offer = event.getOffer();
            IPlayer receiver = platformAdapter.getPlayerByUUID(offer.getComprador().getUuid());
            IPlayer sender = platformAdapter.getPlayerByUUID(offer.getVendedor().getUuid());

            ICurrency currencyOffered = offer.getTipoCantidad();
            BigDecimal amountOffered = offer.getCantidad();
            ICurrency currencyValue = offer.getTipoMonto();
            BigDecimal amountValue = offer.getMonto();

            String fromFormat = currencyOffered.format(amountOffered);
            String toFormat = currencyValue.format(amountValue);

            if (sender != null) {
                sender.sendMessage(Message.process(
                        Map.of("playerName", offer.getComprador().getNickname(),
                                "fromCurrency",ChatColor.stringValueOf(currencyOffered.getColor()) + fromFormat,
                                "toCurrency",ChatColor.stringValueOf(currencyValue.getColor()) + toFormat
                        ),"offerCreated1"));
            }
            if (receiver != null){
                receiver.sendMessage(Message.process(
                        Map.of("playerName", offer.getVendedor().getNickname(),
                                "fromCurrency",ChatColor.stringValueOf(currencyOffered.getColor())+ fromFormat,
                                "toCurrency",ChatColor.stringValueOf(currencyValue.getColor()) + toFormat
                        ),"offerCreated2"));
                receiver.playNotificationSound();

                Runnable task1=()->{
                    GUISystem.refresh(offer.getComprador().getUuid());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task1 , receiver));
            }
        };
        handlers.put(OfferCreated.class, offerHandler);

        EventHandler<OfferCanceled> offerCanceledHandler = event -> {
            IOffer offer = event.getOffer();
            IPlayer receiver = platformAdapter.getPlayerByUUID(offer.getComprador().getUuid());
            IPlayer sender = platformAdapter.getPlayerByUUID(offer.getVendedor().getUuid());

            if (receiver != null ) {
                receiver.sendMessage(Message.process(Map.of("playerName",offer.getVendedor().getNickname()),"offerCanceled1"));

                Runnable task = () -> {
                    GUISystem.refresh(receiver.getUniqueId());
                };

                platformAdapter.getScheduler().run(ContextualTask.build(task , receiver));
            }

            if (sender != null){
                sender.sendMessage(Message.process(Map.of("playerName",offer.getComprador().getNickname()),"offerCanceled2"));

                Runnable task = () -> {
                    GUISystem.refresh(sender.getUniqueId());
                };

                platformAdapter.getScheduler().run(ContextualTask.build(task , sender));
            }
        };
        handlers.put(OfferCanceled.class, offerCanceledHandler);

        EventHandler<OfferExpired> offerExpiredHandler = event ->  {
            IOffer offer = event.getOffer();
            IPlayer receiver = platformAdapter.getPlayerByUUID(offer.getComprador().getUuid());
            IPlayer sender = platformAdapter.getPlayerByUUID(offer.getVendedor().getUuid());

            if (receiver != null ) {
                receiver.sendMessage(Message.process(Map.of("playerName", offer.getVendedor().getNickname()),"offerExpired1"));
                Runnable task = () -> {
                    GUISystem.refresh(receiver.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , receiver));
            }

            if (sender != null){
                sender.sendMessage(Message.process(Map.of("playerName", offer.getComprador().getNickname()),"offerExpired2"));
                Runnable task = () -> {
                    GUISystem.refresh(sender.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , sender));
            }
        };
        handlers.put(OfferExpired.class, offerExpiredHandler);

        EventHandler<OfferAccepted> offerAcceptedHandler = event ->  {
            IOffer offer = event.getOffer();
            IPlayer receiver = platformAdapter.getPlayerByUUID(offer.getComprador().getUuid());
            IPlayer sender = platformAdapter.getPlayerByUUID(offer.getVendedor().getUuid());

            if (receiver != null ) {
                Runnable task=()->{
                    GUISystem.refresh(receiver.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , receiver));
            }

            if (sender != null){
                Runnable task=()->{
                    GUISystem.refresh(sender.getUniqueId());
                };
                platformAdapter.getScheduler().run(ContextualTask.build(task , sender));
            }
        };
        handlers.put(OfferAccepted.class, offerAcceptedHandler);

        handlers.forEach((eventClass, handler) ->
                subscribeUnsafe(eventManager, eventClass, handler)
        );
        Console.log("Event listeners registered: " + handlers.size());
    }

    public static void unregisterAll() {
        EventManager eventManager = EventManagerProvider.get();
        handlers.forEach((eventClass, handler) ->
                unsubscribeUnsafe(eventManager, eventClass, handler)
        );
        Console.log("Event listeners unregistered: " + handlers.size());
        handlers.clear();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Event> void subscribeUnsafe(
            EventManager eventManager,
            Class<? extends Event> eventClass,
            EventHandler<? extends Event> handler
    ) {
        eventManager.subscribe((Class<T>) eventClass, (EventHandler<T>) handler);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Event> void unsubscribeUnsafe(
            EventManager eventManager,
            Class<? extends Event> eventClass,
            EventHandler<? extends Event> handler
    ) {
        eventManager.unsubscribe((Class<T>) eventClass, (EventHandler<T>) handler);
    }
}
