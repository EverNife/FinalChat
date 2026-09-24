package br.com.finalcraft.finalchat.minecraft.listener;

import br.com.finalcraft.finalchat.common.config.fancychat.FancyChannel;
import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.Set;

/**
 * A line typed through a channel command, fired as an ordinary {@link AsyncPlayerChatEvent} so every
 * chat listener on the server (anti-swear, bridges, loggers) sees it like typed chat. It declares no
 * handler list of its own, so it reaches exactly the listeners of {@link AsyncPlayerChatEvent}; the
 * channel travels on the event, so {@link FancyChatListener} never has to guess it.
 */
public class ChannelCommandChatEvent extends AsyncPlayerChatEvent {

    private final FancyChannel channel;

    public ChannelCommandChatEvent(Player player, String message, Set<Player> recipients, FancyChannel channel) {
        super(true, player, message, recipients);
        this.channel = channel;
    }

    public FancyChannel getChannel() {
        return channel;
    }
}
