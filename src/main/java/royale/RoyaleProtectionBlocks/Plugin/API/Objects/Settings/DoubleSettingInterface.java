package royale.RoyaleProtectionBlocks.Plugin.API.Objects.Settings;

public interface DoubleSettingInterface extends SettingInterface<Double> {

	@Override
	public default Double parseStringToValue(String value) {
		return Double.parseDouble(value);
	}

}
