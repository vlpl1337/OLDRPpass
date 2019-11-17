package me.darkphantom1337.OLDRPpass;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import net.milkbowl.vault.economy.Economy;

public class Main extends JavaPlugin {
	
	public ConfigFile cfg;
	public DataFile data;
	
    private static Economy econ = null;
	
	public Map<UUID, Boolean> pass = new HashMap<UUID, Boolean>();
	public Map<UUID, Boolean> passcancel = new HashMap<UUID, Boolean>();
	
	public Integer passnum = 1;


	@SuppressWarnings("static-access")
	public void onEnable() {
		this.getLogger().info("-->> Plugin enabled!  Author:" + " DarkPhantom1337");
		setupEconomy();
		loadFiles();
		passnum = data.getDataFile().getInt("NextPassNum");
		Bukkit.getPluginCommand("pass").setExecutor(new PassCommand(this));
		Bukkit.getPluginManager().registerEvents(new JoinEvent(this), this);
		Bukkit.getPluginManager().registerEvents(new Passport(this), this);
	}
	
	public void onDisable() {
		this.getLogger().info("-->> Plugin disabled! Author: DarkPhantom1337");
	}
	
	@SuppressWarnings("static-access")
	public void loadFiles() {
		cfg = new ConfigFile(this);
		data = new DataFile(this);
		cfg.setupConfigFile();
		data.setupDataFile();
		if (cfg.getConfigFile().isSet("OLDRPpass")) {
			cfg.saveConfigFile();
		} else {
			cfg.firstFill();
		}
		if (data.getDataFile().isSet("OLDRPpass")) {
			data.saveDataFile();
		} else {
			data.firstFill();
		}
	}
	
	private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }
	
	   public static Economy getEconomy() {
	        return econ;
	    }
	
}
