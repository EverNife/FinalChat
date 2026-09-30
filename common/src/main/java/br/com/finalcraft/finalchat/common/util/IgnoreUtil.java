package br.com.finalcraft.finalchat.common.util;

import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.api.common.player.FPlayer;
import br.com.finalcraft.evernifecore.ignore.IIgnoreProvider;
import br.com.finalcraft.evernifecore.ignore.IgnoreKind;
import br.com.finalcraft.evernifecore.playerdata.PlayerController;
import br.com.finalcraft.finalchat.common.FinalChat;
import br.com.finalcraft.finalchat.common.config.data.IgnoreData;
import br.com.finalcraft.finalchat.common.config.fancychat.FancyChannel;

import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Who does not want to hear whom. FinalChat answers the core's {@link IgnoreKind#CHAT} question
 * (which also covers private messages) through {@link #CHAT_PROVIDER}, from each player's
 * {@link IgnoreData}: the synchronous answer reads memory only, the asynchronous one loads an
 * offline ignorer's list from storage. A server running a plugin that already owns ignores hands it
 * in through {@link #useSource} and that answer wins - two ignore lists disagreeing is worse than either.
 */
public class IgnoreUtil {

    /** Where the real answer comes from on a server whose ignore list belongs to another plugin. */
    public interface IgnoreSource {
        boolean isIgnoring(FPlayer player, FPlayer otherPlayer);
    }

    /** Registered by the plugin for {@link IgnoreKind#CHAT} on enable and removed on shutdown. */
    public static final IIgnoreProvider CHAT_PROVIDER = new IIgnoreProvider() {
        @Override
        public boolean isIgnoring(UUID ignorer, UUID ignored) {
            return answer(ignorer, ignored);
        }

        @Override
        public CompletableFuture<Boolean> isIgnoringAsync(UUID ignorer, UUID ignored) {
            if (source != null) { //the installed source only knows online players, and answers at once
                return CompletableFuture.completedFuture(answer(ignorer, ignored));
            }
            return PlayerController.getPDSection(ignorer, IgnoreData.class)
                    .thenApply(data -> data != null && data.isIgnoring(ignored));
        }
    };

    private static volatile IgnoreSource source;

    public static void useSource(IgnoreSource ignoreSource) {
        source = ignoreSource;
    }

    public static void clearSource() {
        source = null;
    }

    /** Whether another plugin's ignore list is answering instead of FinalChat's own. */
    public static boolean hasSource() {
        return source != null;
    }

    /** Whether {@code player} hides {@code otherPlayer}'s chat lines, whichever plugin answers for the core. */
    public static boolean isIgnoring(FPlayer player, FPlayer otherPlayer) {
        return EverNifeCore.getProviders().getIgnores()
                .isIgnoring(player.getUniqueId(), otherPlayer.getUniqueId(), IgnoreKind.CHAT);
    }

    /** Whether {@code player} refuses {@code otherPlayer}'s private messages. */
    public static boolean isIgnoringPrivateMessages(FPlayer player, FPlayer otherPlayer) {
        return EverNifeCore.getProviders().getIgnores()
                .isIgnoring(player.getUniqueId(), otherPlayer.getUniqueId(), IgnoreKind.PRIVATE_MESSAGE);
    }

    /**
     * Adds {@code target} to {@code owner}'s own list. False when nothing changed: already ignored,
     * {@code owner} himself, or {@code owner} not loaded (offline).
     */
    public static boolean ignore(FPlayer owner, UUID target) {
        IgnoreData data = loaded(owner.getUniqueId());
        return data != null && data.ignore(target);
    }

    /** Removes {@code target} from {@code owner}'s own list. False when it was not there or {@code owner} is not loaded. */
    public static boolean unignore(FPlayer owner, UUID target) {
        IgnoreData data = loaded(owner.getUniqueId());
        return data != null && data.unignore(target);
    }

    /** The players {@code owner} ignores in FinalChat's own list; empty when {@code owner} is not loaded. */
    public static Set<UUID> getIgnored(FPlayer owner) {
        IgnoreData data = loaded(owner.getUniqueId());
        return data == null ? Collections.emptySet() : data.getIgnored();
    }

    public static boolean hasChannelPermission(FPlayer player, FancyChannel fancyChannel) {
        if (fancyChannel.getPermission().isEmpty()) {
            return true;
        }
        return player.hasPermission(fancyChannel.getPermission());
    }

    private static boolean answer(UUID ignorer, UUID ignored) {
        IgnoreSource ignoreSource = source;
        if (ignoreSource != null) {
            FPlayer player = EverNifeCore.getPlatform().getPlayer(ignorer);
            FPlayer otherPlayer = EverNifeCore.getPlatform().getPlayer(ignored);
            if (player == null || otherPlayer == null) {
                return false;
            }
            try {
                return ignoreSource.isIgnoring(player, otherPlayer);
            } catch (Throwable t) { // a broken bridge must not swallow the whole chat line
                clearSource();
                FinalChat.get().getLog().warning("The installed ignore source failed and was dropped; "
                        + "falling back to FinalChat's own list until the next reload. {}", t);
            }
        }
        //Memory only: a line reaches an online ignorer, whose section the login pulled in.
        IgnoreData data = loaded(ignorer);
        return data != null && data.isIgnoring(ignored);
    }

    private static IgnoreData loaded(UUID player) {
        return PlayerController.getLoadedSection(player, IgnoreData.class);
    }
}
