package br.com.finalcraft.finalchat.common.config;

import br.com.finalcraft.everyconfig.annotation.Comment;
import br.com.finalcraft.everyconfig.annotation.Key;
import br.com.finalcraft.everyconfig.annotation.PostLoad;
import br.com.finalcraft.everyconfig.config.Config;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The fixed blocks of {@code config.yml}: which channels are the global and the default one, and the
 * layout of a private message. The loaded object is its own singleton, reachable through {@link #get()}.
 *
 * <p>{@code TagFormats} and {@code ChannelFormats} are not part of the bean: their entries are named by
 * the owner and walked by name, so {@link ConfigManager} reads and seeds them key by key and the bind
 * leaves them alone.</p>
 */
@Getter
@Setter
public class FinalChatSettings {

    private static FinalChatSettings INSTANCE;

    public static FinalChatSettings get() {
        return INSTANCE;
    }

    @Key("Settings")
    private General general = new General();

    @Key("TellTag")
    @Comment({"Layout of a private message (/ftell, /reply). {sender} and {receiver} are the two names;",
            "suggest-command, when set, is offered on click (a leading '/' is added if missing)."})
    private TellTagFormat tellTag = new TellTagFormat();

    /**
     * Binds {@code config} onto a fresh defaults instance and publishes it as {@link #get()}. Seeding is
     * staged in memory - the caller persists it ({@code saveIfNewSeededDefaults()}).
     */
    public static void load(Config config) {
        INSTANCE = config.getOrMergeValue("", new FinalChatSettings());
    }

    @Data
    public static class General {

        @Comment("Channel every player talks in until he locks another one; must name a ChannelFormats entry.")
        private String globalChannelName = "Global";

        @Comment({"Channel published to other plugins as the default one (FinalChat itself starts players",
                "in globalChannelName); must name a ChannelFormats entry."})
        private String defaultChannelName = "Global";
    }

    @Data
    public static class TellTagFormat {

        @Key("sender-format")
        private String senderFormat = " {sender} &b-> &r{receiver}&r > &f";

        @Key("receiver-format")
        private String receiverFormat = " {sender} &c-> &r{receiver}&r > &f";

        @Key("hover-messages")
        private List<String> hoverMessages = new ArrayList<>(Arrays.asList("&3Isso é uma mensagem privada!", "This is a private message"));

        @Key("suggest-command")
        private String suggestCommand = "";

        //A key written as `~` binds null; read it as empty, as the key-by-key read before the bean did.
        @PostLoad
        private void blankOutNulls() {
            if (senderFormat == null) senderFormat = "";
            if (receiverFormat == null) receiverFormat = "";
            if (suggestCommand == null) suggestCommand = "";
            if (hoverMessages == null) hoverMessages = new ArrayList<>();
        }
    }
}
