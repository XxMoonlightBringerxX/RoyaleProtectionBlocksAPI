package royale.RoyaleProtectionBlocks.Plugin.API.Objects.Settings;

public interface StringSettingInterface extends SettingInterface<String> {

	@Override
	public default String parseStringToValue(String value) {
		return value;
	}

}
