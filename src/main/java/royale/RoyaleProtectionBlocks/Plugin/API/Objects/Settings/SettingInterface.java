package royale.RoyaleProtectionBlocks.Plugin.API.Objects.Settings;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

import org.bukkit.inventory.ItemStack;

import royale.RoyaleProtectionBlocks.Plugin.API.Enums.PermissionGroup;

public interface SettingInterface<T extends Serializable> {

	public abstract String getId();

	public abstract boolean isEnabled();

	public abstract boolean isEditable();

	public abstract String getPermission();

	public abstract Double getCost();

	public abstract String getDisplayName();

	public abstract ItemStack getDisplayItem();

	public abstract T getGenericValue();

	public abstract T getNonMembersValue();

	public abstract T getMembersValue();

	public abstract T getOwnersValue();

	public abstract T parseStringToValue(String value);

	public default T getMainOwnerValue() {
		return getOwnersValue();
	}

	public default T getStaffValue() {
		return getStaffValue();
	}

	public default T getValue(PermissionGroup group) {
		switch (group) {
		case GENERIC:
			return this.getGenericValue();
		case NON_MEMBERS:
			return this.getNonMembersValue();
		case MEMBERS:
			return this.getMembersValue();
		case OWNERS:
			return this.getOwnersValue();
		case MAIN_OWNER:
			return this.getMainOwnerValue();
		case STAFF:
			return this.getStaffValue();
		}
		return null;
	}

	public default boolean isForSale() {
		return getCost() != null && getCost() > 0D;
	}

	public default List<PermissionGroup> getManagedGroups() {
		return Arrays.asList(PermissionGroup.values());
	}

}
