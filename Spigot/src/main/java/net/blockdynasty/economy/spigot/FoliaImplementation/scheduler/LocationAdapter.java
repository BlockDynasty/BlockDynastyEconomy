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

package net.blockdynasty.economy.spigot.FoliaImplementation.scheduler;

import net.blockdynasty.economy.libs.abstractions.platform.scheduler.ILocation;
import org.bukkit.Location;

public class LocationAdapter implements ILocation {
    Location location;

    public LocationAdapter(Location location) {
        this.location = location;
    }

    public Location getRoot(){
        return location;
    }

    public static LocationAdapter of(Location location) {
        return new LocationAdapter(location);
    }
}
