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

package net.milkbowl.vault.profile;

import net.milkbowl.vault.profile.wrappers.ProfileWrapper;
import org.bukkit.OfflinePlayer;

/**
 * The main profile API.
 * Allows plugin/service providers to give access to the profiles of a player.
 * <p>
 * Profiles are identified by an integer index, which is a positive number that
 * starts from 0. A player is expected to have at least one profile available.
 * <p>
 * In order to register/provide it, you should use {@link ProfileWrapper#registerProviders()}.
 * <p>
 * Implementations are expected to fire {@link ProfileLoadEvent} once a profile
 * has been loaded for a player, and {@link ProfileManagementQuitEvent} right
 * before saving the data of a player.
 */
public interface Profile {

    /**
     * Checks if the profile method is enabled.
     *
     * @return Success or Failure
     */
    public boolean isEnabled();

    /**
     * Gets the name of the profile method.
     *
     * @return Name of the profile method
     */
    public String getName();

    /**
     * Gets the amount of profiles a player has.
     *
     * @param player to check
     * @return the amount of profiles the player has
     */
    public int getProfileCount(OfflinePlayer player);

    /**
     * Gets the identification of the profile of a player at the given index.
     * The identification should stay the same regardless of the player's name
     * or any other mutable attribute of the profile.
     *
     * @param player the owner of the profile
     * @param index  the index of the profile
     * @return the identification of the profile
     */
    public String getProfileIdentification(OfflinePlayer player, int index);

    /**
     * Gets the name of the profile of a player at the given index.
     *
     * @param player the owner of the profile
     * @param index  the index of the profile
     * @return the name of the profile
     */
    public String getProfileName(OfflinePlayer player, int index);

    /**
     * Checks if the profile of a player at the given index has played before.
     * In other words, if the profile is not a new profile.
     *
     * @param player the owner of the profile
     * @param index  the index of the profile
     * @return true if the profile has played before, false otherwise
     */
    public boolean hasProfilePlayedBefore(OfflinePlayer player, int index);

    /**
     * Gets the index of the profile a player is currently using.
     * Should return a positive integer or 0.
     *
     * @param player to check
     * @return the index of the profile currently in use
     */
    public int getCurrentProfileIndex(OfflinePlayer player);

    /**
     * Attempts to switch the current profile of a player to the one at the
     * given index.
     *
     * @param player the owner of the profiles
     * @param index  the index of the profile to switch to
     * @return true if the switch was successful, false otherwise
     */
    public boolean switchProfile(OfflinePlayer player, int index);
}
