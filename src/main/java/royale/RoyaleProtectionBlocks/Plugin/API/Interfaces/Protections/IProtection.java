package royale.RoyaleProtectionBlocks.Plugin.API.Interfaces.Protections;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import royale.RoyaleProtectionBlocks.Plugin.API.Enums.BlockReason;
import royale.RoyaleProtectionBlocks.Plugin.API.Enums.PermissionGroup;
import royale.RoyaleProtectionBlocks.Plugin.API.Exceptions.RoyaleProtectionBlocksException;
import royale.RoyaleProtectionBlocks.Plugin.API.Interfaces.ProtectionBlocks.IProtectionBlock;
import royale.RoyaleProtectionBlocks.Plugin.API.Objects.SimpleLocation;
import royale.RoyaleProtectionBlocks.Plugin.API.Objects.SimpleLocation.SimpleLocationArea;
import royale.RoyaleProtectionBlocks.Plugin.API.Objects.Permissions.PermissionInterface;
import royale.RoyaleProtectionBlocks.Plugin.API.Objects.Settings.SettingInterface;
import royale.RoyaleProtectionBlocks.Plugin.API.Services.Protections.Objects.ProtectionInvitation;

public interface IProtection {

	public abstract String getProtectionId();

	public abstract String getDisplayName();

	public abstract String getDisplayNameWithoutFormat();

	public abstract String getWorldName();

	public abstract UUID getOwnerUuid();

	public abstract long getCreatedDate();

	public abstract String getOwnerName();

	public abstract long getOwnerLastPlayed();

	public abstract ItemStack getDisplayItem();

	public abstract ItemStack getDisplayItemOrDefault();

	public abstract void setDisplayItemAndSave(ItemStack displayItem);

	public default void resetItemAndSave() {
		setDisplayItemAndSave(null);
	}

	public abstract double getPrice();

	public abstract boolean isPublicAccess();

	public abstract boolean isForSale();

	public abstract void updateOwnerData();

	public abstract boolean isOwnerOnline();

	public abstract boolean isCreationInProgress();

	public abstract SimpleLocation getSimpleLocation();

	public abstract Location getBukkitLocation();

	public abstract int getPriority();

	public abstract boolean isBlocked();

	public abstract boolean isDeleted();

	public abstract BlockReason getBlockReason();

	public abstract long getGuardExpirationDate();

	public abstract boolean isGuardActive();

	public abstract boolean isMainOwner(UUID uuid);

	public abstract boolean isOwner(UUID uuid);

	public abstract boolean isMember(UUID uuid);

	public abstract boolean isBanned(UUID uuid);

	public abstract List<UUID> getMembers();

	public abstract List<UUID> getOwners();

	public abstract List<UUID> getBanneds();

	public abstract void addMemberAndSave(UUID memberUuid) throws RoyaleProtectionBlocksException;

	public abstract void removeMemberAndSave(UUID memberUuid) throws RoyaleProtectionBlocksException;

	public abstract void addOwnerAndSave(UUID ownerUuid) throws RoyaleProtectionBlocksException;

	public abstract void removeOwnerAndSave(UUID ownerUuid) throws RoyaleProtectionBlocksException;

	public abstract void addBannedAndSave(UUID bannedUuid) throws RoyaleProtectionBlocksException;

	public abstract void removeBannedAndSave(UUID bannedUuid) throws RoyaleProtectionBlocksException;

	public default ProtectionInvitation addInvitedPlayerAndSave(UUID playerUuid)
			throws RoyaleProtectionBlocksException {
		return addInvitedPlayerAndSave(playerUuid, false);
	}

	public abstract ProtectionInvitation addInvitedPlayerAndSave(UUID playerUuid, boolean asOwner)
			throws RoyaleProtectionBlocksException;

	public abstract void acceptInvitationAndSave(UUID playerUuid) throws RoyaleProtectionBlocksException;

	public abstract ProtectionInvitation removeInvitedPlayerAndSave(UUID playerUuid)
			throws RoyaleProtectionBlocksException;

	public abstract boolean isInvitedPlayer(UUID playerUuid);

	public abstract boolean kickPlayer(Player player) throws RoyaleProtectionBlocksException;

	public abstract void setHome(Location location) throws Exception;

	public abstract void teleport(Player player, boolean ignoreCost, boolean ignoreUnsafeWarning)
			throws RoyaleProtectionBlocksException;

	public abstract void rename(String displayName) throws RoyaleProtectionBlocksException;

	public abstract void setPriority(int priority) throws RoyaleProtectionBlocksException;

	public abstract void hideBlock();

	public abstract void showBlock();

	public abstract boolean isBlockShown();

	public abstract void setParentProtectionAndSave(IProtection parentProtection)
			throws RoyaleProtectionBlocksException;

	public abstract void unsetParentProtectionAndSave() throws RoyaleProtectionBlocksException;

	public abstract IProtection getParentProtection();

	public abstract List<IProtection> getChildProtections();

	public abstract List<IProtection> getChildProtectionsRecursively();

	public abstract List<IProtection> getChildProtectionsRecursively(List<IProtection> list);

	public abstract boolean isInside(SimpleLocation location, boolean includeBorder);

	public abstract boolean isInside(SimpleLocationArea locationArea, boolean includeBorder);

	public abstract boolean isInsideAny(SimpleLocation location, boolean includeBorder);

	public abstract boolean isInsideAny(SimpleLocationArea locationArea, boolean includeBorder);

	public abstract SimpleLocationArea getProtectionArea();

	public abstract SimpleLocationArea getProtectionAreaWithoutBorder();

	public abstract void setGuardExpirationDateAndSave(long guardExpirationDate);

	public abstract void removeGuardExpirationDateAndSave();

	public abstract IProtectionBlock getProtectionBlock();

	public abstract String getProtectionBlockId();

	public abstract IProtectionFlags getFlags();

	public abstract void blockAndSave(BlockReason blockReason);

	public abstract void unblockAndSave();

	public abstract void setOwnerUuidAndSave(UUID ownerUuid) throws RoyaleProtectionBlocksException;

	public abstract void setPriceAndSave(double price);

	public abstract void setPublicAccessAndSave(boolean publicAccess) throws RoyaleProtectionBlocksException;

	public abstract boolean isProtectionBlock(Block block);

	public abstract boolean isProtectionBlock(Location location);

	public abstract boolean isProtectionBlock(SimpleLocation simpleLocation);

	public abstract <T extends Serializable> T getSettingValue(SettingInterface<T> setting, Player player);

	public abstract <T extends Serializable> T getSettingValue(SettingInterface<T> setting, PermissionGroup group);

	public abstract String getSettingValueAsString(SettingInterface<?> setting, Player player)
			throws RoyaleProtectionBlocksException;

	public abstract String getSettingValueAsString(SettingInterface<?> setting, PermissionGroup group)
			throws RoyaleProtectionBlocksException;

	public abstract String getSettingValueAsStringSafely(SettingInterface<?> setting, Player player);

	public abstract String getSettingValueAsStringSafely(SettingInterface<?> setting, PermissionGroup group);

	public abstract <T extends Serializable> void setSettingValue(SettingInterface<T> setting, PermissionGroup group,
			T value) throws RoyaleProtectionBlocksException;

	public abstract void setUnparsedSettingValue(SettingInterface<?> setting, PermissionGroup group, String value)
			throws RoyaleProtectionBlocksException;

	public abstract Boolean getPermissionValue(PermissionInterface setting, Player player);

	public abstract Boolean getPermissionValue(PermissionInterface setting, UUID playerUuid);

	public abstract Boolean getPermissionValue(PermissionInterface setting, PermissionGroup group);

	public abstract void setPermissionValue(PermissionInterface permission, PermissionGroup group, Boolean value);

	public abstract boolean canTeleport(Player player);

	public abstract boolean canFly(Player player);

	public abstract boolean canToggleBlockVisibility(Player player);

	public abstract boolean canBreak(Player player);

	public abstract boolean canPlace(Player player);

	public abstract boolean canInteract(Player player);

	public abstract boolean canOpenInventories(Player player);

	public abstract boolean canPvP(Player player);

	public abstract PermissionGroup getGroup(Player player);

	public default PermissionGroup getGroup(UUID playerUuid) {
		PermissionGroup permissionGroup = PermissionGroup.GENERIC;

		if (playerUuid != null) {
			if (isMainOwner(playerUuid)) {
				permissionGroup = PermissionGroup.MAIN_OWNER;
			} else if (isOwner(playerUuid)) {
				permissionGroup = PermissionGroup.OWNERS;
			} else if (isMember(playerUuid)) {
				permissionGroup = PermissionGroup.MEMBERS;
			} else {
				permissionGroup = PermissionGroup.NON_MEMBERS;
			}
		}

		return permissionGroup;
	}

	public default void teleport(Player player) throws RoyaleProtectionBlocksException {
		teleport(player, false, false);
	}

	public default void performAllProtections(CatchableConsumer<IProtection> perform) throws Throwable {
		try {
			perform.accept(this);
			getChildProtections().forEach(child -> {
				try {
					child.performAllProtections(perform);
				} catch (Throwable e) {
					throw new RuntimeException(e);
				}
			});
		} catch (RuntimeException e) {
			if (e.getCause() != null) {
				throw e.getCause();
			}
			throw e;
		}
	}

	public default boolean checkAnyMatchAllProtections(CatchableFunction<IProtection, Boolean> check) throws Throwable {
		try {
			if (check.apply(this)) {
				return true;
			}
			return getChildProtections().stream().anyMatch(child -> {
				try {
					return child.checkAnyMatchAllProtections(check);
				} catch (Throwable e) {
					throw new RuntimeException(e);
				}
			});
		} catch (RuntimeException e) {
			if (e.getCause() != null) {
				throw e.getCause();
			}
			throw e;
		}
	}

	public default boolean checkAllMatchAllProtections(CatchableFunction<IProtection, Boolean> check) throws Throwable {
		try {
			if (!check.apply(this)) {
				return false;
			}
			return getChildProtections().stream().allMatch(child -> {
				try {
					return child.checkAllMatchAllProtections(check);
				} catch (Throwable e) {
					throw new RuntimeException(e);
				}
			});
		} catch (RuntimeException e) {
			if (e.getCause() != null) {
				throw e.getCause();
			}
			throw e;
		}
	}

	public static interface CatchableConsumer<T> {

		public void accept(T obj) throws Throwable;

	}

	public static interface CatchableFunction<T, R> {

		public R apply(T obj) throws Throwable;

	}

}
