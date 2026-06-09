package royale.RoyaleProtectionBlocks.Plugin.API.Events.Permissions;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import royale.RoyaleProtectionBlocks.Plugin.API.Enums.PermissionGroup;
import royale.RoyaleProtectionBlocks.Plugin.API.Objects.Permissions.PermissionInterface;

public class PermissionCheckingEvent extends Event {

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
	private PermissionInterface permission;
	private PermissionGroup permissionGroup;
	private Boolean allowed;

	public PermissionCheckingEvent(Player player, PermissionInterface permission, PermissionGroup permissionGroup,
			Boolean allowed) {
		super(!Bukkit.isPrimaryThread());
		this.player = player;
		this.permission = permission;
		this.permissionGroup = permissionGroup;
		this.allowed = allowed;
	}

	public Player getRelatedPlayer() {
		return this.player;
	}

	public PermissionInterface getPermission() {
		return this.permission;
	}

	public PermissionGroup getPermissionGroup() {
		return this.permissionGroup;
	}

	public Boolean isAllowed() {
		return this.allowed;
	}

	public void setAllowed(Boolean allowed) {
		this.allowed = allowed;
	}

}