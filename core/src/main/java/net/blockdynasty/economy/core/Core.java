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

package net.blockdynasty.economy.core;

import net.blockdynasty.economy.core.aplication.services.ServicesManager;
import net.blockdynasty.economy.core.aplication.useCase.UseCaseFactory;
import net.blockdynasty.economy.core.domain.persistence.entities.IRepository;
import net.blockdynasty.economy.core.domain.services.courier.Courier;
import net.blockdynasty.economy.core.domain.services.log.Log;

public class Core {
    private final IRepository repository;
    private final Courier courier;
    private final UseCaseFactory useCaseFactory;

    private final ServicesManager services;

    public Core(IRepository repository, int cacheTopMinutes, Courier courier, Log log) {
        this.repository = repository;
        this.courier = courier;
        this.services = new ServicesManager( repository, cacheTopMinutes, courier);
        this.useCaseFactory = new UseCaseFactory(services, repository, courier, log);
    }

    public ServicesManager getServicesManager() {
        return this.services;
    }
    public UseCaseFactory getUseCaseFactory() {
        return this.useCaseFactory;
    }
}
