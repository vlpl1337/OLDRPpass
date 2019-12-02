package me.darkphantom1337.OLDRPpass;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public ConfigFile(Main plugin) {
		this.plugin = plugin;
	}

	public FileConfiguration filecfg;
	public File file;
	public List<String> lore = Arrays.asList(new String[] { 
			"§f--------{§eИгровая информация§f}--------", 
			"§7Вы прожили в городе: §a%level% §7л.",
			"§7Образование: %educ%",
			"§7RP имя: §a%rpname%", 
			"§7Место работы: §a%work%",
			"§7Преодалено пешком: §a%goblock% §7км.",
			"§7Преодалено в полёте: §a%flyed% §7км.",
			"§7Преодалено вплавь: §a%dived% §7км.",
			"§f--------{§eРеальная информация§f}--------",
			"§7Ник: §a%nick%",
			"§7Уровень: §a%lvl_parts%§7/§a%level%",
			"§7Имя: §a%name%", 
			"§7Пол: §a%gender%",
			"§7Дата рождения: §a%birthday%",
			"§7VK ID: §a%vkid%",
			"§7IP: §a%ip%",
			"§7Страна входа: §a%country%",
			"§7Язык: §a%lang%",
			"§7Номер паспорта: §a%passnum%"});

	public void setupConfigFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getConfigFile() {
		return filecfg;
	}

	public void saveConfigFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadConfigFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getConfigFile().set("OLDRPpass", " File: config.yml || Author: DarkPhantom1337");
		getConfigFile().set("GUIName", "§6Паспорт");
		getConfigFile().set("HeadName", "§7Голова игрока: §6%nickname%");
		getConfigFile().set("BookName", "§aПаспорт");
		getConfigFile().set("BookLore", lore);
		getConfigFile().set("Msg.Cmd.help", "§a========================================================================================\n"
				+ "§7 --->> /pass - §f открывает ваш паспорт\n"
				+ "§7 --->> /pass view <NickName> - §f попросить игрока <NickName> открыть паспорт\n"
				+ "§7 --->> /pass rpname <RPName> - §f устанавливает ваше RP-имя\n"
				+ "§7 --->> /pass name <Name> - §f устанавливает ваше имя\n"
				+ "§7 --->> /pass gender <Мужчина/Женщина> - §f устанавливает ваш пол\n"
				+ "§7 --->> /pass vkid <vkid> - §f устанавливает VK ID\n"
				+ "§7 --->> /pass birhtday <год> <месяц> <день> - §f устанавливает дату рождения\n"
				+ "§7 --->> /pass yes - одобрить запрос на показ паспорта\n"
				+ "§7 --->> /pass no - отклонить запрос на показ паспорта\n"
				+ "§7 --->> /pass help - помощь\n"
				+ "§a========================================================================================");
		getConfigFile().set("Msg.Cmd.openpass", "§aВы открыли свой паспорт!");
		getConfigFile().set("Msg.Cmd.yes.+", "§aВы согласились показать паспорт!");
		getConfigFile().set("Msg.Cmd.yes.-", "§cВам не отправляли запрос на показ паспорта!");
		getConfigFile().set("Msg.Cmd.no.+", "§cВы отказались показать паспорт!");
		getConfigFile().set("Msg.Cmd.no.-", "§cВам не отправляли запрос на показ паспорта!");
		getConfigFile().set("Msg.Cmd.InvalidNick", "§cТакого ника не существует! Повторите попытку");
		getConfigFile().set("Msg.Cmd.PassView.+", "§eВы отправили запрос на показ паспорта игроку: %name%");
		getConfigFile().set("Msg.Cmd.PassView.++", "§e[PASS] Игрок %name% хочет посмотреть ваш паспорт \n" + 
				"§aВведите /pass yes чтобы показать \n" + 
				"§cВведите /pass no чтобы НЕ ПОКАЗЫВАТЬ");
		getConfigFile().set("Msg.Cmd.PassView.+++", "§aИгрок §e%name% §aпоказал вам свой паспорт!");
		getConfigFile().set("Msg.Cmd.PassView.-", "§cИгрок §e%name% §cотказался показывать вам паспорт!");
		getConfigFile().set("Msg.Cmd.rpname", "§aВы успешно установили rpname! Ваше игрокове имя: §e%rpname%");
		getConfigFile().set("Msg.Cmd.name", "§aВы успешно установили своё имя! Ваc зовут: §e%name%");
		getConfigFile().set("Msg.Cmd.vkid", "§aВы успешно установили VK ID! Ваш VK ID: §e%vkid%");
		getConfigFile().set("Msg.Cmd.gender.+", "§aВы успешно установил ваш пол! Вы: §e%gender%");
		getConfigFile().set("Msg.Cmd.gender.-", "§cТакого пола не существует! Доступно: Мужчина/Женщина");
		getConfigFile().set("Msg.Cmd.birthday.+", "§aВы успешно установили день рождение! Вы родились: §e%birthday%");
		getConfigFile().set("Msg.Cmd.birthday.-", "§cЭто невозможно! Доступные года: 1970 - 2019");
		saveConfigFile();
	}
}
