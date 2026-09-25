package br.com.finalcraft.finalchat.common.config.data;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IgnoreDataTest {

    private final UUID alice = UUID.randomUUID();
    private final UUID bob = UUID.randomUUID();

    private IgnoreData sectionOf(UUID owner) {
        return new IgnoreData() {{
            uuid = owner; //what the framework stamps when it attaches the section to its player
        }};
    }

    @Test
    void ignoreThenUnignoreTogglesTheEntry() {
        IgnoreData data = sectionOf(alice);

        assertTrue(data.ignore(bob));
        assertTrue(data.isIgnoring(bob));
        assertTrue(data.isDirty());

        assertFalse(data.ignore(bob), "a second ignore changes nothing");

        assertTrue(data.unignore(bob));
        assertFalse(data.isIgnoring(bob));
        assertFalse(data.unignore(bob), "removing an absent entry changes nothing");
    }

    @Test
    void ownerCannotIgnoreHimself() {
        IgnoreData data = sectionOf(alice);

        assertFalse(data.ignore(alice));
        assertFalse(data.isIgnoring(alice));
        assertFalse(data.isDirty());
    }

    @Test
    void listKeepsEveryIgnoredPlayer() {
        IgnoreData data = sectionOf(alice);
        UUID carol = UUID.randomUUID();

        data.ignore(bob);
        data.ignore(carol);

        assertEquals(2, data.getIgnored().size());
        assertTrue(data.getIgnored().contains(bob));
        assertTrue(data.getIgnored().contains(carol));
    }
}
