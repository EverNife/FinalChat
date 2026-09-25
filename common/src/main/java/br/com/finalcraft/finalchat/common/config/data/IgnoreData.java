package br.com.finalcraft.finalchat.common.config.data;

import br.com.finalcraft.evernifecore.playerdata.PDSection;

import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * The players this player ignores, by uuid, so a rename never drops an entry. Persisted, and read
 * off the main thread on every chat line through {@code IgnoreUtil.CHAT_PROVIDER}.
 */
public class IgnoreData extends PDSection {

    //Concrete type on purpose: Jackson rebuilds the field as this class, and chat threads read it
    //while a command writes it.
    private CopyOnWriteArraySet<UUID> ignored = new CopyOnWriteArraySet<>();

    public IgnoreData() {
        //Required no-arg constructor (Jackson)
    }

    public boolean isIgnoring(UUID player) {
        return ignored.contains(player);
    }

    /** Adds {@code player}; false when it was already there or is this section's own player. */
    public boolean ignore(UUID player) {
        if (player.equals(getUniqueId()) || !ignored.add(player)) {
            return false;
        }
        markDirty();
        return true;
    }

    /** Removes {@code player}; false when it was not there. */
    public boolean unignore(UUID player) {
        if (!ignored.remove(player)) {
            return false;
        }
        markDirty();
        return true;
    }

    public Set<UUID> getIgnored() {
        return Collections.unmodifiableSet(ignored);
    }
}
