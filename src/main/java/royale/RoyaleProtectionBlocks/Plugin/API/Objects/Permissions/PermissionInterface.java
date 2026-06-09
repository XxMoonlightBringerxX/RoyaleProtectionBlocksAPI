package royale.RoyaleProtectionBlocks.Plugin.API.Objects.Permissions;

import org.bukkit.inventory.ItemStack;

import royale.RoyaleProtectionBlocks.Plugin.API.Enums.PermissionGroup;
import royale.RoyaleProtectionBlocks.Plugin.API.Interfaces.Protections.IProtection;

public interface PermissionInterface {

	public abstract String getId();

	public abstract boolean isEnabled();

	public abstract boolean isEditable();

	public abstract String getPermission();

	public abstract Double getCost();

	public abstract String getDisplayName();

	public abstract ItemStack getDisplayItem();

	public abstract Boolean getDefaultNonMembersValue();

	public abstract Boolean getDefaultMembersValue();

	public abstract Boolean getDefaultOwnersValue();

	public abstract Boolean getNonMembersValue();

	public abstract Boolean getMembersValue();

	public abstract Boolean getOwnersValue();

	public abstract boolean isNonMembersValueEditable();

	public abstract boolean isMembersValueEditable();

	public abstract boolean isOwnersValueEditable();

	public default Boolean getMainOwnerValue() {
		return getOwnersValue();
	}

	public default Boolean getStaffValue() {
		return getOwnersValue();
	}

	public default boolean isForSale() {
		return getCost() != null && getCost() > 0D;
	}

	public default Boolean getValue(IProtection protection, PermissionGroup group) {
		Boolean value = protection.getPermissionValue(this, group);

		if (value == null) {
			return getValue(group);
		}

		return value;
	}

	public default Boolean getValue(PermissionGroup group) {
		switch (group) {
		case STAFF:
			return getStaffValue();
		case MAIN_OWNER:
			return getMainOwnerValue();
		case OWNERS:
			return getOwnersValue();
		case MEMBERS:
			return getMembersValue();
		default:
			return getNonMembersValue();
		}
	}

	public default boolean isEditable(PermissionGroup permissionGroup) {
		switch (permissionGroup) {
		case NON_MEMBERS:
			return this.isNonMembersValueEditable();
		case MEMBERS:
			return this.isMembersValueEditable();
		case OWNERS:
			return this.isOwnersValueEditable();
		default:
			return false;
		}
	}

}
