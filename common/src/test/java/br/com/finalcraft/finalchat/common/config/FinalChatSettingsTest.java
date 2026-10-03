package br.com.finalcraft.finalchat.common.config;

import br.com.finalcraft.evernifecore.config.ConfigFactory;
import br.com.finalcraft.evernifecore.testing.junit.ECoreTest;
import br.com.finalcraft.everyconfig.config.Config;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Binds a config.yml written by the key-by-key reader that came before the bean, and checks every value
 * read. A key that stops binding silently hands back the field initializer instead of what the owner
 * wrote, which the compiler cannot catch.
 */
@ECoreTest
class FinalChatSettingsTest {

    private static final List<String> INSTALLED_FILE = Arrays.asList(
            "ConfigVersion: 1",
            "Settings:",
            "  globalChannelName: Mundo",
            "  defaultChannelName: Local",
            "TellTag:",
            "  sender-format: '&a{sender} to {receiver}'",
            "  receiver-format: '&c{sender} to {receiver}'",
            "  hover-messages:",
            "  - first line",
            "  - second line",
            "  suggest-command: msg {sender}",
            "TagFormats:",
            "  nickname:",
            "    format: '{player}'",
            "  custom-tag:",
            "    format: '&5[VIP]'",
            "    permission: chat.vip",
            "ChannelFormats:",
            "  Mundo:",
            "    alias: m",
            "    distance: -1",
            "    tag-builder: nickname",
            "    permission: ''"
    );

    private Config openInstalledConfig(Path folder) throws IOException {
        Path file = folder.resolve("config.yml");
        Files.write(file, String.join("\n", INSTALLED_FILE).getBytes(StandardCharsets.UTF_8));
        return ConfigFactory.open(file);
    }

    @Test
    void bindsEveryKeyOfTheInstalledFile(@TempDir Path folder) throws IOException {
        FinalChatSettings.load(openInstalledConfig(folder));

        FinalChatSettings.General general = FinalChatSettings.get().getGeneral();
        assertEquals("Mundo", general.getGlobalChannelName());
        assertEquals("Local", general.getDefaultChannelName());

        FinalChatSettings.TellTagFormat tellTag = FinalChatSettings.get().getTellTag();
        assertEquals("&a{sender} to {receiver}", tellTag.getSenderFormat());
        assertEquals("&c{sender} to {receiver}", tellTag.getReceiverFormat());
        assertEquals(Arrays.asList("first line", "second line"), tellTag.getHoverMessages());
        assertEquals("msg {sender}", tellTag.getSuggestCommand());
    }

    @Test
    void savingKeepsTheOwnerNamedBlocksAndTheOldKeys(@TempDir Path folder) throws IOException {
        Config config = openInstalledConfig(folder);
        FinalChatSettings.load(config);
        config.saveIfNewSeededDefaults();

        Config reopened = ConfigFactory.open(folder.resolve("config.yml"));
        assertEquals("Mundo", reopened.getString("Settings.globalChannelName"));
        assertEquals("&a{sender} to {receiver}", reopened.getString("TellTag.sender-format"));
        assertEquals("msg {sender}", reopened.getString("TellTag.suggest-command"));
        assertEquals("&5[VIP]", reopened.getString("TagFormats.custom-tag.format"));
        assertEquals("chat.vip", reopened.getString("TagFormats.custom-tag.permission"));
        assertEquals("m", reopened.getString("ChannelFormats.Mundo.alias"));
        assertEquals(1, reopened.getInt("ConfigVersion"));
        assertFalse(reopened.contains("TellTag.senderFormat"), "the bean must write the dashed key, not the field name");
        assertFalse(reopened.contains("general"), "the block must keep its Settings key");
    }

    @Test
    void anEmptyFileIsSeededUnderTheSameKeys(@TempDir Path folder) {
        Config config = ConfigFactory.open(folder.resolve("config.yml"));
        FinalChatSettings.load(config);
        config.saveIfNewSeededDefaults();

        Config reopened = ConfigFactory.open(folder.resolve("config.yml"));
        assertEquals("Global", reopened.getString("Settings.globalChannelName"));
        assertEquals("Global", reopened.getString("Settings.defaultChannelName"));
        assertEquals(" {sender} &b-> &r{receiver}&r > &f", reopened.getString("TellTag.sender-format"));
        assertEquals(" {sender} &c-> &r{receiver}&r > &f", reopened.getString("TellTag.receiver-format"));
        assertEquals(Arrays.asList("&3Isso é uma mensagem privada!", "This is a private message"),
                reopened.getStringList("TellTag.hover-messages"));
        assertTrue(reopened.contains("TellTag.suggest-command"));
    }

    @Test
    void aNullKeyReadsAsEmpty(@TempDir Path folder) throws IOException {
        Path file = folder.resolve("config.yml");
        Files.write(file, String.join("\n", "TellTag:", "  sender-format: ~", "  hover-messages: ~")
                .getBytes(StandardCharsets.UTF_8));
        FinalChatSettings.load(ConfigFactory.open(file));

        assertEquals("", FinalChatSettings.get().getTellTag().getSenderFormat());
        assertTrue(FinalChatSettings.get().getTellTag().getHoverMessages().isEmpty());
    }
}
