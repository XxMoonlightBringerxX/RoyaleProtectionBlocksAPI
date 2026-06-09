package royale.RoyaleProtectionBlocks.Plugin.API.Services.FlightControl;

import java.util.Collection;

import org.bukkit.entity.Player;

public interface FlightControlService {

	public void checkFlightAvailability(Player player);

	public void checkFlightAvailability(Collection<? extends Player> players);

}
