package me.darkphantom1337.OLDRPpass;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinEvent implements Listener {

	@SuppressWarnings("unused")
	private Main plugin;

	public JoinEvent(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		if (!DataFile.getDataFile().isSet(("Passports." + e.getPlayer().getName())))
			DataFile.createNewPassport(e.getPlayer());
	}

}
