package me.darkphantom1337.OLDRPpass;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class PassCommand implements CommandExecutor {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public PassCommand(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 0 && sender instanceof Player) {
			Player p = (Player) sender;
			try {
				Passport.openPassport(p, p);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.openpass"));
			return true;
		}
		if (args.length == 1 && sender instanceof Player) {
			Player p = (Player) sender;
			if (args[0].equals("reload") && p.hasPermission("pass.reload")) {
				plugin.cfg.reloadConfigFile();
				plugin.data.reloadDataFile();
				p.sendMessage("§aПлагин успешно перезагружен. Изменения в конфиге применены!");
				return true;
			}
			if (args[0].equalsIgnoreCase("help")) {
				p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.help"));
			}
			if (args[0].equalsIgnoreCase("yes")) {
				if (plugin.pass.containsKey(p.getUniqueId())) {
					plugin.pass.put(p.getUniqueId(), true);
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.yes.+"));
					return true;
				} else {
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.yes.-"));
					return false;
				}
			}
			if (args[0].equalsIgnoreCase("no")) {
				if (plugin.pass.containsKey(p.getUniqueId())) {
					plugin.pass.put(p.getUniqueId(), false);
					plugin.pass.remove(p.getUniqueId());
					plugin.passcancel.put(p.getUniqueId(), true);
					p.sendMessage((plugin.cfg.getConfigFile().getString("Msg.Cmd.no.+")));
					return true;
				} else {
					p.sendMessage((plugin.cfg.getConfigFile().getString("Msg.Cmd.no.-")));
					return false;
				}
			}
		}
		if (args.length == 2 && sender instanceof Player) {
			Player p = (Player) sender;
			Player kto = null;
			if (args[0].equalsIgnoreCase("view")) {
				String nick = args[1];
				try {
					kto = Bukkit.getPlayer(nick);
				} catch (NullPointerException e) {
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.InvalidNick"));
					return false;
				}
				p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.PassView.+").replace("%name%", nick));
				kto.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.PassView.++").replace("%name%", nick));
				plugin.pass.put(kto.getUniqueId(), false);
				Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, new BukkitRunnable() {

					@Override
					public void run() {
						if (plugin.pass.containsKey(Bukkit.getPlayer(nick).getUniqueId())) {
							if (plugin.pass.get(Bukkit.getPlayer(nick).getUniqueId())) {
								plugin.pass.remove(Bukkit.getPlayer(nick).getUniqueId());
								try {
									Passport.openPassport(Bukkit.getPlayer(nick), p);
									p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.PassView.+++")
											.replace("%name%", nick));
									return;
								} catch (Exception e) {
								}
							}
						} else {
							if (plugin.passcancel.containsKey(Bukkit.getPlayer(nick).getUniqueId())) {
								p.sendMessage((plugin.cfg.getConfigFile().getString("Msg.Cmd.PassView.-")
										.replace("%name%", nick)));
								plugin.passcancel.remove(Bukkit.getPlayer(nick).getUniqueId());
							}
							return;
						}
					}
				}, 0, 30);
				return true;
			}
			if (args[0].equalsIgnoreCase("rpname")) {
				String rpname = args[1];
				DataFile.setRpName(p, rpname);
				p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.rpname").replace("%rpname%", rpname));
				return true;
			}
			if (args[0].equalsIgnoreCase("name")) {
				String name = args[1];
				DataFile.setName(p, name);
				p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.name").replace("%name%", name));
				return true;
			}
			if (args[0].equalsIgnoreCase("vkid")) {
				String id = args[1];
				DataFile.setVkID(p, id);
				p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.vkid").replace("%vkid%", id));
				return true;
			}
			if (args[0].equalsIgnoreCase("gender")) {
				String gender = args[1];
				if (gender.equals("Мужчина") || gender.equals("Женщина")) {
					DataFile.setGender(p, gender);
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.gender.+").replace("%gender%", gender));
					return true;
				} else {
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.gender.-").replace("%gender%", gender));
					return false;
				}
			}
		}
		if (args.length == 4 && sender instanceof Player) {
			Player p = (Player) sender;
			if (args[0].equalsIgnoreCase("birhtday")) {
				String year = args[1];
				String month = args[2];
				String day = args[3];
				if (Integer.parseInt(year) > 1970 && Integer.parseInt(year) < 2019) {
					DataFile.setBirthDay(p, year + "-" + month + "-" + day);
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.birthday.+").replace("%birthday%",
							year + "-" + month + "-" + day));
					return true;
				} else {
					p.sendMessage(plugin.cfg.getConfigFile().getString("Msg.Cmd.birthday.-"));
					return false;
				}
			}
		}
		return false;
	}

	public void sm(Player p, String s) {
		p.sendMessage(s);
	}

}
