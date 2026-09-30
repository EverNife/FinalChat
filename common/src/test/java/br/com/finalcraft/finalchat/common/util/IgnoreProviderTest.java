package br.com.finalcraft.finalchat.common.util;

import br.com.finalcraft.evernifecore.playerdata.PDSectionConfiguration;
import br.com.finalcraft.evernifecore.playerdata.PlayerController;
import br.com.finalcraft.evernifecore.playerdata.storage.SectionLifecycle;
import br.com.finalcraft.evernifecore.testing.PlayerDataWorld;
import br.com.finalcraft.evernifecore.testing.Storages;
import br.com.finalcraft.evernifecore.testing.junit.ECoreTest;
import br.com.finalcraft.finalchat.common.config.data.IgnoreData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ECoreTest
class IgnoreProviderTest {

    @TempDir
    Path tempDir;

    @Test
    void asyncAnswerLoadsAnOfflineIgnorerFromStorage() {
        UUID alice = UUID.randomUUID();
        UUID bob = UUID.randomUUID();
        UUID carol = UUID.randomUUID();

        //the lifecycle the plugin registers the section with
        PlayerController.registerPDSectionCfg(PDSectionConfiguration
                .builder(null, IgnoreData.class, "chatignores")
                .lifecycle(SectionLifecycle.LAZY)
                .build());

        try (PlayerDataWorld world = PlayerDataWorld.with(Storages.localFile()).boot(tempDir)) {
            PlayerController.handleLogin(alice, "Alice").join();
            PlayerController.getPDSection(alice, IgnoreData.class).join().ignore(bob);
            PlayerController.get().flushAll().join();

            world.reboot(); //Alice is offline now: nothing of hers is in memory

            assertNull(PlayerController.getLoadedSection(alice, IgnoreData.class));
            assertFalse(IgnoreUtil.CHAT_PROVIDER.isIgnoring(alice, bob), "the chat path never touches storage");

            assertTrue(IgnoreUtil.CHAT_PROVIDER.isIgnoringAsync(alice, bob).join());
            assertFalse(IgnoreUtil.CHAT_PROVIDER.isIgnoringAsync(alice, carol).join());
            assertFalse(IgnoreUtil.CHAT_PROVIDER.isIgnoringAsync(UUID.randomUUID(), bob).join(),
                    "a player the storage never saw ignores nobody");
        }
    }
}
