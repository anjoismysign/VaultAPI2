/* This file is part of Vault.

    Vault is free software: you can redistribute it and/or modify
    it under the terms of the GNU Lesser General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    Vault is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public License
    along with Vault.  If not, see <http://www.gnu.org/licenses/>.
 */

package net.milkbowl.vault.profile.wrappers;

import net.milkbowl.vault.profile.Profile;
import org.bukkit.Bukkit;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.ServicesManager;

public class ProfileWrapper {
    private final Profile profile;

    public ProfileWrapper(Profile profile) {
        this.profile = profile;
    }

    /**
     * Will register Profile to Vault
     *
     * @param force if true, will override existing Profile providers
     * @return true if registered successfully, false if already registered
     */
    public boolean registerProviders(boolean force) {
        ServicesManager manager = Bukkit.getServicesManager();
        if (!force) {
            if (manager.isProvidedFor(Profile.class))
                return false;
        }
        manager.register(Profile.class, profile,
                Bukkit.getPluginManager().getPlugin("Vault"), ServicePriority.Normal);
        return true;
    }

    /**
     * Will register Profile to Vault
     * If a provider is already registered, it won't proceed
     *
     * @return true if registered successfully, false if already registered
     */
    public boolean registerProviders() {
        return registerProviders(false);
    }
}
