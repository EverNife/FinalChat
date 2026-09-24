package br.com.finalcraft.finalchat.common.platform;

import br.com.finalcraft.evernifecore.api.common.player.FPlayer;
import br.com.finalcraft.evernifecore.scheduler.FCScheduler;
import br.com.finalcraft.finalchat.common.config.fancychat.FancyChannel;
import br.com.finalcraft.finalchat.common.util.messages.PublicMessage;

/**
 * What chat delivery needs that the agnostic API does not offer: whether one player may know another
 * is online, the sound that tells someone they were mentioned, what the console can print, and how a
 * line typed through a channel command enters the chat.
 *
 * <p>The base class answers each in the only way an agnostic module can, so a platform that has
 * none of these concepts still works; a platform that does have them installs a subclass at enable.</p>
 */
public class ChatPlatformBridge {

    private static volatile ChatPlatformBridge current = new ChatPlatformBridge();

    public static ChatPlatformBridge get() {
        return current;
    }

    /** Installs a platform's bridge, or restores the agnostic one when given {@code null}. */
    public static void use(ChatPlatformBridge bridge) {
        current = bridge != null ? bridge : new ChatPlatformBridge();
    }

    /**
     * Whether {@code viewer} may see {@code target} at all - the guard behind "player is not
     * online" for someone hidden or vanished. Without a platform notion of visibility, being
     * online is all there is to check.
     */
    public boolean canSee(FPlayer viewer, FPlayer target) {
        return target != null && target.isOnline();
    }

    /** Plays the mention cue for the player whose name appeared in a message. Silent by default. */
    public void playMentionSound(FPlayer player) {
    }

    /** The chat line as this platform's console can render it. */
    public String forConsoleLog(String line) {
        return line;
    }

    /**
     * Sends a line typed through a channel command ({@code /global <msg>}) to that channel. A
     * platform with a chat event routes it through that event, so other chat listeners see it too;
     * without one it is delivered straight away, off the calling thread.
     */
    public void sendChannelCommandMessage(FPlayer player, FancyChannel channel, String message) {
        FCScheduler.runAsync(() -> PublicMessage.sendPublicMessage(player, channel, message));
    }
}
