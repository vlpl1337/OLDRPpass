package me.darkphantom1337.OLDRPpass;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Statistic;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import me.darkphantom1337.oldlvlschool.api.EducationAPI;
import me.darkphantom1337.oldlvlschool.api.LevelsAPI;

public class Passport implements Listener {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Passport(Main plugin) {
		this.plugin = plugin;
	}
	private static EducationAPI educ;
	private static LevelsAPI lvl;

	public static Inventory passmenu = Bukkit.createInventory(null, 9, "                §2Паспорт");

	@SuppressWarnings({ "static-access", "deprecation" })
	public static void openPassport(Player chey, Player komu) throws IllegalArgumentException, Exception {
		String nick = chey.getName();
		ItemStack skull = new ItemStack(Material.SKULL_ITEM, 1, (byte) 3);
		SkullMeta meta = (SkullMeta) skull.getItemMeta();
		meta.setOwner(chey.getName());
		meta.setDisplayName(ChatColor.GOLD + chey.getName());
		skull.setItemMeta(meta);
		passmenu.setItem(3, skull);
		ItemStack book = new ItemStack(Material.BOOK, 1);
		ItemMeta bmeta = book.getItemMeta();
		bmeta.setDisplayName(plugin.cfg.getConfigFile().getString("BookName"));
		String packeddata = plugin.data.getDataFile().getString("Passports." + chey.getName());
		String[] data = packeddata.split(";");
		DecimalFormat numberFormat = new DecimalFormat("0.00");
		List<String> booklore = new ArrayList<String>();
		for (String s : plugin.cfg.getConfigFile().getStringList("BookLore")) {
			if (s.contains("%country%")) {
				booklore.add(s.replace("%country%",
						getCountry(chey.getAddress())[1].replace("\"country\":", "").replace("\"", "")));
			} else {
				booklore.add(s.replace("%level%", ""+ lvl.getLevel(chey.getName()))
						.replace("%money%", "" + plugin.getEconomy().getBalance(chey.getName()))
						.replace("%rpname%", data[0]).replace("%work%", getPrefix(chey))
						.replace("%goblock%",
								"" + numberFormat.format((double) chey.getStatistic(Statistic.WALK_ONE_CM) / 100000))
						.replace("%flyed%",
								"" + numberFormat.format((double) chey.getStatistic(Statistic.FLY_ONE_CM) / 100000))
						.replace("%dived%",
								"" + numberFormat.format((double) chey.getStatistic(Statistic.DIVE_ONE_CM) / 100000))
						.replace("%nick%", nick).replace("%name%", data[1]).replace("%gender%", data[2])
						.replace("%birthday%", data[4]).replace("%vkid%", data[3])
						.replace("%ip%", chey.getAddress().getHostName()).replace("%lang%", getLang(chey))
						.replace("%passnum%", Integer.parseInt(data[6]) <= 99 ? "#0000" + data[6]
								: Integer.parseInt(data[6]) >= 100 ? "#000" + data[6] : "#000" + data[6])
						.replace("%educ%", educ.getEducation(chey))
						.replace("%lvl_parts%", ""+lvl.getParts(chey.getName())));

			}
		}
		bmeta.setLore(booklore);
		book.setItemMeta(bmeta);
		passmenu.setItem(4, book);

		ItemStack gps = new ItemStack(Material.COMPASS, 1);
		ItemMeta gpsmeta = gps.getItemMeta();
		gpsmeta.setDisplayName("§7GPS [В разработке]");
		gps.setItemMeta(gpsmeta);
		passmenu.setItem(5, gps);
		komu.openInventory(passmenu);
	}

	@EventHandler
	public void onMenuClick(InventoryClickEvent e) {
		if (e.getClickedInventory() != null) {
			if (e.getClickedInventory().getSize() == 9) {
				if (e.getClickedInventory().getTitle() == "                §2Паспорт") {
					e.setCancelled(true);
				}
			}
		}
	}

	public static String getGroup(Player player) {
		File playerFile = new File("plugins" + File.separator + "PowerRanks" + File.separator + "Ranks" + File.separator
				+ "Players" + ".yml");
		YamlConfiguration playerYaml = new YamlConfiguration();
		String group = null;

		try {
			playerYaml.load(playerFile);
			group = playerYaml.getString("players." + player.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return group;
	}

	public static String getPrefix(Player player) {
		String prefix = "NULL";

		File rankFile = new File("plugins" + File.separator + "PowerRanks" + File.separator + "Ranks" + File.separator
				+ "Ranks" + ".yml");
		File playerFile = new File("plugins" + File.separator + "PowerRanks" + File.separator + "Ranks" + File.separator
				+ "Players" + ".yml");
		YamlConfiguration rankYaml = new YamlConfiguration();
		YamlConfiguration playerYaml = new YamlConfiguration();

		try {
			rankYaml.load(rankFile);
			playerYaml.load(playerFile);

			String rank = playerYaml.getString("players." + player.getName());
			prefix = rankYaml.getString("Groups." + rank + ".prefix").replaceAll("&", "§");
		} catch (Exception e) {
			plugin.getLogger().severe(" Method: getPrefix(Player player) ERROR -- ERROR Please send ERROR DarkPhantom1337");
		}
		return prefix;
	}

	public static String[] getCountry(InetSocketAddress ip) throws Exception {
		try {
			URL url = new URL("http://ip-api.com/json/" + ip.getHostName());
			BufferedReader stream = new BufferedReader(new InputStreamReader(url.openStream()));
			StringBuilder entirePage = new StringBuilder();
			String inputLine;
			while ((inputLine = stream.readLine()) != null)
				entirePage.append(inputLine);
			stream.close();
			String[] str = entirePage.toString().split(",");
			if (str[0].contains("fail"))
				return new String[] { "Не определено", "Не определено", "Не определено" };
			else
				return str;
		} catch (Exception e) {
			return new String[] { "Не определено", "Не определено", "Не определено" };
		}
	}
	@SuppressWarnings("all")
	public static String getLang(Player p) {
		try {
			Object ep = getMethod("getHandle", p.getClass()).invoke(p, null);
			Field f = ep.getClass().getDeclaredField("locale");
			for (int i = 0; i < ep.getClass().getDeclaredFields().length;i++) {
			plugin.getLogger().info(ep.getClass().getDeclaredFields()[i].toString());
			}
			f.setAccessible(true);
			return (String) f.get(ep);
		} catch (Exception localException) {
		}
		return null;
	}

	private static Method getMethod(String name, Class<?> clazz) {
		Method[] arrayOfMethod;
		int j = (arrayOfMethod = clazz.getDeclaredMethods()).length;
		for (int i = 0; i < j; i++) {
			Method m = arrayOfMethod[i];
			if (m.getName().equals(name))
				return m;
		}
		return null;
	}

}
