package royale.RoyaleProtectionBlocks.Plugin.API.Objects.Settings;

import java.util.ArrayList;
import java.util.Arrays;

public interface StringListSettingInterface extends SettingInterface<ArrayList<String>> {

	@Override
	public default ArrayList<String> parseStringToValue(String value) {
		return new ArrayList<>(Arrays.asList(value.split(System.lineSeparator())));
	}

}
