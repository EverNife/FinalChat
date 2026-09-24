package br.com.finalcraft.finalchat.minecraft.platform;

import br.com.finalcraft.evernifecore.api.common.player.FPlayer;
import br.com.finalcraft.evernifecore.minecraft.sound.FCSound;
import br.com.finalcraft.evernifecore.minecraft.version.MCVersion;
import br.com.finalcraft.evernifecore.scheduler.FCScheduler;
import br.com.finalcraft.evernifecore.util.FCColorUtil;
import br.com.finalcraft.finalchat.common.config.fancychat.FancyChannel;
import br.com.finalcraft.finalchat.common.platform.ChatPlatformBridge;
import br.com.finalcraft.finalchat.minecraft.listener.ChannelCommandChatEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashSet;

/** What chat delivery needs from Bukkit: vanish-aware visibility, the mention sound, a console that
 *  only prints colour codes from 1.8 onwards, and channel-command lines raised as chat events. */
public class BukkitChatPlatformBridge extends ChatPlatformBridge {

    @Override
    public boolean canSee(FPlayer viewer, FPlayer target) {
        if (target == null || !target.isOnline()) {
            return false;
        }
        Player bukkitViewer = viewer.adapter().getPlayer();
        Player bukkitTarget = target.adapter().getPlayer();
        return bukkitViewer == null || bukkitTarget == null || bukkitViewer.canSee(bukkitTarget);
    }

    @Override
    public void playMentionSound(FPlayer player) {
        Player bukkitPlayer = player.adapter().getPlayer();
        if (bukkitPlayer != null) {
            FCSound.EXPERIENCE_ORB.playSoundFor(bukkitPlayer);
        }
    }

    @Override
    public String forConsoleLog(String line) {
        return MCVersion.isLowerEquals(MCVersion.v1_7_10) ? FCColorUtil.stripColor(line) : line;
    }

    @Override
    public void sendChannelCommandMessage(FPlayer player, FancyChannel channel, String message) {
        Player bukkitPlayer = player.adapter().getPlayer();
        if (bukkitPlayer == null) {
            return;
        }
        ChannelCommandChatEvent event = new ChannelCommandChatEvent(bukkitPlayer, message, new HashSet<>(Bukkit.getOnlinePlayers()), channel);
        //Fired off the main thread: Bukkit refuses an asynchronous chat event called from it.
        FCScheduler.runAsync(() -> Bukkit.getPluginManager().callEvent(event));
    }
}
