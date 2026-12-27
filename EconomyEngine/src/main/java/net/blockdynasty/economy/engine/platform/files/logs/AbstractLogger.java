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

package net.blockdynasty.economy.engine.platform.files.logs;

import net.blockdynasty.economy.core.domain.services.log.Log;
import net.blockdynasty.economy.engine.platform.files.ZipProcessor;
import net.blockdynasty.economy.engine.platform.files.IConfigurationEngine;
import net.blockdynasty.economy.libs.services.Console;
import net.blockdynasty.economy.libs.abstractions.platform.scheduler.IScheduler;
import net.blockdynasty.economy.engine.utils.UtilTime;

import java.io.*;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public abstract class AbstractLogger implements Log {
    private static boolean firstInstanceCreated = false;
    private final File folder;
    private final File latest;
    private final Set<String> toAdd;

    private final ZipProcessor zip;

    public AbstractLogger(IConfigurationEngine config, IScheduler scheduler) {
        this.folder = new File(config.getLogsPath());
        this.zip = new ZipProcessor(config, scheduler, folder);
        this.latest = new File(folder, "LATEST.log");
        if (!folder.exists()) {
            folder.mkdirs();
        }
        if (!latest.exists()) {
            try {
                latest.createNewFile();
            } catch (IOException ex) {
                Console.logError(ex.getMessage());
            }
        }
        this.toAdd = ConcurrentHashMap.newKeySet();

        if (!firstInstanceCreated) {
            this.zip.zipAndReplace(latest, toAdd);
            firstInstanceCreated = true;
        }
    }

    public void log(String message) {
        try {
            StringBuilder builder = new StringBuilder();
            appendDate(builder);
            builder.append(getName());
            builder.append(message);
            writeToFile(builder.toString());
        } catch (IOException ex) {
            Console.logError(ex.getMessage());
        }
    }

    public abstract String getName();

    public void save() {
        this.zip.zipAndReplace(latest,toAdd);
    }

    private void appendDate(StringBuilder builder) {
        builder.append('[').append(getDateAndTime()).append(']').append(' ');
    }

    private void writeToFile(String string) throws IOException {
        if (this.zip.isZipping()) {
            toAdd.add(string);
            return;
        }
        PrintWriter writer = new PrintWriter(new FileWriter(latest, true));
        writer.println(string);
        writer.close();
    }

    private String getDateAndTime() {
        return UtilTime.now();
    }
}