package royale.RoyaleProtectionBlocks.Plugin.API.Events.Player;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerToggleFlightAttemptEvent extends Event implements Cancellable {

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
	private boolean cancelled;

	public PlayerToggleFlightAttemptEvent(Player player, boolean flying) {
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

	public boolean isCancelled() {
		return this.cancelled;
	}

	public void setCancelled(boolean cancelled) {
		this.cancelled = cancelled;
	}

}
