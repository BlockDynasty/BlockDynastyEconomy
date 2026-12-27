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

package net.blockdynasty.economy.engine.platform.files;
import net.blockdynasty.economy.engine.utils.UtilTime;
import net.blockdynasty.economy.libs.abstractions.platform.scheduler.ContextualTask;
import net.blockdynasty.economy.libs.abstractions.platform.scheduler.IScheduler;
import net.blockdynasty.economy.libs.services.Console;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZipProcessor {
    private final DateTimeFormatter ARCHIVE_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);
    private int transaction_log_retention_days = 0;
    private int transaction_log_max_archives = 0;
    private File folder;
    private boolean zipping = false;
    private final IScheduler scheduler;

    public ZipProcessor(IConfigurationEngine config, IScheduler scheduler,File folder) {
        this.folder = folder;
        this.scheduler = scheduler;
        this.transaction_log_max_archives = config.getInt("transaction_log_max_archives");
        this.transaction_log_retention_days = config.getInt("transaction_log_retention_days");
    }

    public void zipAndReplace(File latest, Set<String> toAdd) {
        zipping = true;

        scheduler.runAsync( ContextualTask.build(() -> {
            cleanupArchives(LocalDate.now());

            try {
                if (!latest.isFile() || latest.length() == 0) {
                    return;
                }

                String date = UtilTime.date();
                date = date.replace("/", "-");
                File zFile = new File(folder, date + ".zip");
                int link = 1;
                while (zFile.exists()) {
                    zFile = new File(folder, (date + '[') + link + (']' + ".zip"));
                    link++;
                }
                FileOutputStream fos = new FileOutputStream(zFile);
                ZipOutputStream zipOut = new ZipOutputStream(fos);
                FileInputStream fis = new FileInputStream(latest);
                ZipEntry zipEntry = new ZipEntry(date + ".log");
                zipOut.putNextEntry(zipEntry);
                final byte[] bytes = new byte[1024];
                int length;
                while ((length = fis.read(bytes)) >= 0) {
                    zipOut.write(bytes, 0, length);
                }
                zipOut.close();
                fis.close();
                fos.close();
                latest.delete();
                latest.createNewFile();
                PrintWriter writer = new PrintWriter(new FileWriter(latest, true));
                toAdd.forEach(writer::println);
                toAdd.clear();
                writer.close();

            } catch (Exception e) {
                Console.logError(e.getMessage());
            }finally {
                zipping = false;
            }
        }));
    }

    private LocalDate getArchiveDate(File archive) {
        String name = archive.getName();

        if (!name.toLowerCase(Locale.ROOT).endsWith(".zip")) {
            return null;
        }

        String datePart = name.substring(0, name.length() - 4);
        int suffixIndex = datePart.indexOf('[');

        if (suffixIndex >= 0) {
            String suffix = datePart.substring(suffixIndex);
            if (!suffix.matches("\\[\\d+]")) {
                return null;
            }
            datePart = datePart.substring(0, suffixIndex);
        }

        try {
            return LocalDate.parse(datePart, ARCHIVE_DATE_FORMAT);
        } catch (DateTimeParseException ex) {
            return null;
        }
    }

    private void cleanupArchives(LocalDate today) {
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase(Locale.ROOT).endsWith(".zip"));

        if (files == null) return;

        List<File> retained = new ArrayList<>();
        LocalDate cutoff = today.minusDays(transaction_log_retention_days);

        for (File file : files) {
            LocalDate archiveDate = getArchiveDate(file);
            if (archiveDate == null) {
                continue;
            }

            if (transaction_log_retention_days > 0 && archiveDate.isBefore(cutoff)) {
                file.delete();
            } else {
                retained.add(file);
            }
        }

        if (transaction_log_max_archives > 0 && retained.size() > transaction_log_max_archives) {
            retained.sort(Comparator
                    .comparing(this::getArchiveDate).reversed()
                    .thenComparing(File::lastModified, Comparator.reverseOrder())
            );

            for (int i = transaction_log_max_archives; i < retained.size(); i++) {
                retained.get(i).delete();
            }
        }
    }

    public boolean isZipping() {
        return zipping;
    }
}
