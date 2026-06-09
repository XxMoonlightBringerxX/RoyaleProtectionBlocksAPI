package royale.RoyaleProtectionBlocks.Plugin.API.Events.Player;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerToggleFlightEvent extends Event {

	private static final HandlerList handlerList = new HandlerList();

	public static HandlerList getHandlerList() {
		return handlerList;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public HandlerList getHandlers() {
		return handlerList;
	}

	private Player player;
	private boolean flying;

	public PlayerToggleFlightEvent(Player player, boolean flying) {
		super();
		this.player = player;
		this.flying = flying;
	}

	public Player getPlayer() {
		return this.player;
	}

	public boolean isFlying() {
		return this.flying;
	}

}
