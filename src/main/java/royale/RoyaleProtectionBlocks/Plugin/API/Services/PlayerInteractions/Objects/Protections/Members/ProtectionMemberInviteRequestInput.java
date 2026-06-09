package royale.RoyaleProtectionBlocks.Plugin.API.Services.PlayerInteractions.Objects.Protections.Members;

import java.util.UUID;

import org.bukkit.entity.Player;

import royale.RoyaleProtectionBlocks.Plugin.API.Interfaces.Protections.IProtection;
import royale.RoyaleProtectionBlocks.Plugin.API.Services.PlayerInteractions.Objects.PlayerRequestInput;

public class ProtectionMemberInviteRequestInput extends PlayerRequestInput {

	private IProtection protection;
	private UUID member;
	private boolean addAsOwner;

	public ProtectionMemberInviteRequestInput(Player player, IProtection protection, UUID member) {
		this(player, protection, member, false);
	}

	public ProtectionMemberInviteRequestInput(Player player, IProtection protection, UUID member, boolean addAsOwner) {
		super(player);
		this.protection = protection;
		this.member = member;
		this.addAsOwner = addAsOwner;
	}

	public IProtection getProtection() {
		return this.protection;
	}

	public UUID getMember() {
		return this.member;
	}

	public boolean isAddAsOwner() {
		return this.addAsOwner;
	}

	public static ProtectionMemberInviteRequestInput inst(Player player, IProtection protection, UUID member) {
		return new ProtectionMemberInviteRequestInput(player, protection, member);
	}

	public static ProtectionMemberInviteRequestInput inst(Player player, IProtection protection, UUID member,
			boolean addAsOwner) {
		return new ProtectionMemberInviteRequestInput(player, protection, member, addAsOwner);
	}

}
