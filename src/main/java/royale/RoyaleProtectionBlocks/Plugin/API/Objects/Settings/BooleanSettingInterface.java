package royale.RoyaleProtectionBlocks.Plugin.API.Objects.Settings;

public interface BooleanSettingInterface extends SettingInterface<Boolean> {

	@Override
	public default Boolean parseStringToValue(String value) {
		return Boolean.valueOf(value);
	}

}
