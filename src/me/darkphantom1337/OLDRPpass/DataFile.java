package me.darkphantom1337.OLDRPpass;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class DataFile {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public DataFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;
	public static String no = "[Õ≈ ”—“¿ÕŒ¬À≈ÕŒ]";

	public void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getDataFile() {
		return filecfg;
	}

	public static void saveDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getDataFile().set("OLDRPpass", " File: data.yml || Author: DarkPhantom1337");
		getDataFile().set("NextPassNum", 1);
		saveDataFile();
	}

	public static void createNewPassport(Player p) {
		getDataFile().set("Passports." + p.getName(),
				"%RPName%;%name%;%gender%;%vkid%;%BirthDay%;%Work%;" + plugin.passnum);
		plugin.passnum += 1;
		getDataFile().set("NextPassNum", plugin.passnum);
		saveDataFile();
	}

	public static void setRpName(Player p, String rpname) {
		String[] data = getDataFile().getString("Passports." + p.getName()).split(";");
		String newdata = rpname + ";" + data[1] + ";" + data[2] + ";" + data[3] + ";" + data[4] + ";" + data[5] + ";"
				+ data[6];
		getDataFile().set("Passports." + p.getName(), newdata);
		saveDataFile();
	}

	public static void setName(Player p, String name) {
		String[] data = getDataFile().getString("Passports." + p.getName()).split(";");
		String newdata = data[0] + ";" + name + ";" + data[2] + ";" + data[3] + ";" + data[4] + ";" + data[5] + ";"
				+ data[6];
		getDataFile().set("Passports." + p.getName(), newdata);
		saveDataFile();

	}

	public static void setGender(Player p, String gender) {
		String[] data = getDataFile().getString("Passports." + p.getName()).split(";");
		String newdata = data[0] + ";" + data[1] + ";" + gender + ";" + data[3] + ";" + data[4] + ";" + data[5] + ";"
				+ data[6];
		getDataFile().set("Passports." + p.getName(), newdata);
		saveDataFile();
	}

	public static void setVkID(Player p, String vkid) {
		String[] data = getDataFile().getString("Passports." + p.getName()).split(";");
		String newdata = data[0] + ";" + data[1] + ";" + data[2] + ";" + vkid + ";" + data[4] + ";" + data[5] + ";"
				+ data[6];
		getDataFile().set("Passports." + p.getName(), newdata);
		saveDataFile();

	}

	public static void setBirthDay(Player p, String day) {
		String[] data = getDataFile().getString("Passports." + p.getName()).split(";");
		String newdata = data[0] + ";" + data[1] + ";" + data[2] + ";" + data[3] + ";" + day + ";" + data[5] + ";"
				+ data[6];
		getDataFile().set("Passports." + p.getName(), newdata);
		saveDataFile();

	}

	public static String getRpName(Player p) {
		return getDataFile().getString("Passports." + p.getName()).split(";")[0];
	}

	public static String getName(Player p) {
		return getDataFile().getString("Passports." + p.getName()).split(";")[1];
	}

	public static String getGender(Player p) {
		return getDataFile().getString("Passports." + p.getName()).split(";")[2];
	}

	public static String getVkID(Player p) {
		return getDataFile().getString("Passports." + p.getName()).split(";")[3];
	}

	public static String getDR(Player p) {
		return getDataFile().getString("Passports." + p.getName()).split(";")[4];
	}

	public static String getPassNum(Player p) {
		return getDataFile().getString("Passports." + p.getName()).split(";")[6];
	}

}
