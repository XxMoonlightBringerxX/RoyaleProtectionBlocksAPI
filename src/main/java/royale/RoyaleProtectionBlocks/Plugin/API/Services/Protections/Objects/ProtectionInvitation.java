package royale.RoyaleProtectionBlocks.Plugin.API.Services.Protections.Objects;

import java.util.UUID;

import royale.RoyaleProtectionBlocks.Plugin.API.Interfaces.Protections.IProtection;

public class ProtectionInvitation {

	private IProtection protection;
	private UUID playerUuid;
	private boolean addAsOwner;
	private long createdDate;

	public ProtectionInvitation(IProtection protection, UUID playerUuid, boolean addAsOwner) {
		this(protection, playerUuid, addAsOwner, System.currentTimeMillis());
	}

	public ProtectionInvitation(IProtection protection, UUID playerUuid, boolean addAsOwner, long createdDate) {
		this.protection = protection;
		this.playerUuid = playerUuid;
		this.addAsOwner = addAsOwner;
		this.createdDate = createdDate;
	}

	public IProtection getProtection() {
		return this.protection;
	}

	public UUID getPlayerUuid() {
		return this.playerUuid;
	}

	public boolean isAddAsOwner() {
		return this.addAsOwner;
	}

	public long getCreatedDate() {
		return this.createdDate;
	}

}
