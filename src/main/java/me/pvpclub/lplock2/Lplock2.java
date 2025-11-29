package me.pvpclub.lplock2;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.event.EventPriority;

public class Lplock2 extends Plugin implements Listener {

    @Override
    public void onEnable() {
        getProxy().getPluginManager().registerListener(this, this);
        getLogger().info("LuckPerms Console Lock enabled - All LP commands restricted to console only");
    }

    @Override
    public void onDisable() {
        getLogger().info("LuckPerms Console Lock disabled");
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onChat(ChatEvent event) {
        if (!event.isCommand()) {
            return;
        }

        String command = event.getMessage().toLowerCase();
        if (command.startsWith("/")) {
            command = command.substring(1);
        }

        CommandSender sender = (CommandSender) event.getSender();

        if (command.startsWith("lpb ") || command.equals("lpb") ||
                command.startsWith("lp ") || command.equals("lp") ||
                command.startsWith("luckperms ") || command.equals("luckperms") ||
                command.startsWith("luckpermsbungee ") || command.equals("luckpermsbungee")) {

            if (!(sender.equals(getProxy().getConsole()))) {
                event.setCancelled(true);
                sender.sendMessage(new TextComponent(
                        ChatColor.RED + "LuckPerms commands can only be executed from console!"
                ));
                getLogger().warning("Player/source attempted to execute LuckPerms command: " + event.getMessage());
            }
        }
    }
}