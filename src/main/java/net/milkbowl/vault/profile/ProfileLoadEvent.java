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
 * Called after the data of a player has been loaded, so other plugins using
 * VaultAPI2 can find out what profile a player is currently using.
 * <p>
 * This event must be fired by the plugin/service provider.
 */
public class ProfileLoadEvent extends Event {
    private final Player player;
    private final String identification;
    private final String name;

    /**
     * @param player         the player whose profile was loaded
     * @param identification the identification of the currently used profile
     * @param name           the name of the currently used profile
     * @param isAsync        if the event should be fired asynchronously
     */
    public ProfileLoadEvent(Player player,
                            String identification,
                            String name,
                            boolean isAsync) {
        super(isAsync);
        this.player = player;
        this.identification = identification;
        this.name = name;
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
     * Gets the player whose profile was loaded.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Gets the identification of the profile the player is currently using.
     *
     * @return the profile identification
     */
    public String getIdentification() {
        return identification;
    }

    /**
     * Gets the name of the profile the player is currently using.
     *
     * @return the profile name
     */
    public String getName() {
        return name;
    }
}
