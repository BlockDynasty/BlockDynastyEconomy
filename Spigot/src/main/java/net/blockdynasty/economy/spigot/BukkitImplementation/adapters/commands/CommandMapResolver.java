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

package net.blockdynasty.economy.spigot.BukkitImplementation.adapters.commands;

import net.blockdynasty.economy.spigot.BukkitImplementation.utils.Console;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

public final class CommandMapResolver {

    public CommandMapResolver() {
    }

    public CommandMap resolve() {
        Object server = Bukkit.getServer();
        List<Throwable> failures = new ArrayList<>();

        try {
            return Bukkit.getServer().getCommandMap();
        } catch (LinkageError | RuntimeException ex) {
            failures.add(ex);
        }

        CommandMap map = resolveFromMethod(server, failures);
        if (map == null) {
            map = resolveFromField(server, failures);
        }
        if (map != null) {
            return map;
        }

        IllegalStateException error = new IllegalStateException("No se pudo obtener CommandMap.");
        failures.forEach(error::addSuppressed);
        throw error;
    }
    private CommandMap resolveFromMethod(
            Object server,
            List<Throwable> failures
    ) {
        try {
            Method method = server.getClass().getMethod("getCommandMap");
            Object result = method.invoke(server);
            if (result instanceof CommandMap) {
                return (CommandMap) result;
            }
            failures.add(new IllegalStateException(
                    "getCommandMap() no devolvió un objeto CommandMap."
            ));
        } catch (ReflectiveOperationException | RuntimeException ex) {
            failures.add(ex);
        }

        for (Class<?> type = server.getClass(); type != null; type = type.getSuperclass()) {
            try {
                Method method = type.getDeclaredMethod("getCommandMap");
                method.setAccessible(true);

                Object result = method.invoke(server);
                if (result instanceof CommandMap) {
                    return (CommandMap) result;
                }
                failures.add(new IllegalStateException(
                        type.getName() + ".getCommandMap() no devolvió un CommandMap."
                ));
            } catch (ReflectiveOperationException | RuntimeException ex) {
                failures.add(ex);
            }
        }

        return null;
    }

    private CommandMap resolveFromField(
            Object server,
            List<Throwable> failures
    ) {
        for (int pass = 0; pass < 2; pass++) {
            for (Class<?> type = server.getClass(); type != null; type = type.getSuperclass()) {
                for (Field field : type.getDeclaredFields()) {
                    boolean preferredName = "commandMap".equalsIgnoreCase(field.getName());
                    boolean compatibleType =
                            CommandMap.class.isAssignableFrom(field.getType());

                    if (pass == 0 && !preferredName) {
                        continue;
                    }
                    if (pass == 1 && (preferredName || !compatibleType)) {
                        continue;
                    }
                    if (Modifier.isStatic(field.getModifiers())) {
                        continue;
                    }

                    try {
                        field.setAccessible(true);
                        Object result = field.get(server);
                        if (result instanceof CommandMap) {
                            return (CommandMap) result;
                        }
                        failures.add(new IllegalStateException(
                                "El campo " + type.getName() + "." + field.getName()
                                        + " no contiene un CommandMap."
                        ));
                    } catch (ReflectiveOperationException | RuntimeException ex) {
                        failures.add(ex);
                    }
                }
            }
        }

        return null;
    }
}
