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

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Called right before the data of a player is saved, so other plugins using
 * VaultAPI2 can save their data before the plugin/service provider does.
 * <p>
 * This event must be fired by the plugin/service provider.
 */
public class ProfileManagementQuitEvent extends Event {
    private final Player player;
    private final String currentProfileIdentification;
    private final String currentProfileName;

    /**
     * @param player                        the player whose data is about to be saved
     * @param currentProfileIdentification the identification of the profile the player is currently using
     * @param currentProfileName           the name of the profile the player is currently using
     * @param isAsync                       if the event should be fired asynchronously
     */
    public ProfileManagementQuitEvent(Player player,
                                      String currentProfileIdentification,
                                      String currentProfileName,
                                      boolean isAsync) {
        super(isAsync);
        this.player = player;
        this.currentProfileIdentification = currentProfileIdentification;
        this.currentProfileName = currentProfileName;
    }

    private static final HandlerList HANDLERS_LIST = new HandlerList();

    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    /**
     * Gets the player whose data is about to be saved.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Gets the identification of the profile the player is currently using.
     *
     * @return the current profile identification
     */
    public String getCurrentProfileIdentification() {
        return currentProfileIdentification;
    }

    /**
     * Gets the name of the profile the player is currently using.
     *
     * @return the current profile name
     */
    public String getCurrentProfileName() {
        return currentProfileName;
    }
}
