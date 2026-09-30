# Ignore command and its own storage

Status: implemented in 2.0.1 (`IgnoreData`, `IgnoreUtil`, `CoreCommand.ignore`). Owner of the decision:
the plugin owner (2026-09-24).

## Why

FinalChat filters public chat through `IgnoreUtil.isIgnoring`, but it has no way for a player to
ignore anyone. Its own list is read from `DataStore.yml` (`IgnoreList.<name>: [names]`) and nothing
writes it; the only write path, the static `IgnoreUtil.ignorePlayer(String, String)`, was removed in
2.0.1 because it had no caller and was broken (it answered `true` on removal and mutated an immutable
empty list). On a server with an Essentials build that carries `ESAPIUtil`, the Essentials list is
used instead (`EssentialsIgnoreIntegration`).

This spec brings the feature back as a real one: a command, a persisted per-player list, and an API
other plugins can call.

## Behaviour

1. **`/chat ignore <player>`** toggles `<player>` in the sender's ignore list and answers with one of
   two locale messages: added, or removed. The argument is a `PlayerData` (online or offline, resolved
   by the core's player-data parser); ignoring yourself is refused with its own message.
2. **`/chat ignore`** with no argument lists the names the sender ignores (or a "nobody" message).
3. Permission: `finalchat.command.ignore` (`PermissionNodes.COMMAND_IGNORE`). Like every node it is
   born false, so the owner grants it to the default group for ordinary players to ignore.
4. **Storage**: a persisted `PDSection` of its own, `IgnoreData` under the section id `chatignores`
   (not `FancyPlayerData`, which is session-only and RESIDENT), holding the ignored players by
   **UUID**. Names are resolved for display only, so a rename does not drop an entry. The section is
   `LAZY`: the login subscriber loads a player's list asynchronously, without holding the login, the
   enable does the same for whoever is already online, and an offline player's list is loaded only
   when something asks for it.
5. **Filtering**: FinalChat registers `IgnoreUtil.CHAT_PROVIDER` as the EverNifeCore provider of
   `IgnoreKind.CHAT` (`ECIgnores`) on enable and removes it on shutdown; it answers from this section
   when no external source is installed. The synchronous answer (chat, private messages) reads
   memory only; the asynchronous one (`isIgnoringAsync`, for a caller that can wait) loads an offline
   ignorer's section from storage. `IgnoreKind.PRIVATE_MESSAGE` asks the `CHAT` provider too,
   so one provider covers both, and any other plugin asking the core gets the same answer.
   `IgnoreUtil.isIgnoring(FPlayer, FPlayer)` asks the core for `CHAT`. Public channel lines and private messages (`/ftell`, `/reply`) both respect it:
   an ignored sender's public line is not shown to the ignoring player, and a private message to a
   player who ignores the sender is refused with a message to the sender. The private-message half is
   new: until now `PrivateMessage` never consulted the ignore list.
6. **External source**: while an external source is installed (`IgnoreUtil.useSource`, today only
   Essentials with `ESAPIUtil`), the external answer keeps winning and `/chat ignore` changes nothing:
   it tells the player to use that plugin's ignore command. Two lists disagreeing is worse than
   either.
7. **API**: `IgnoreUtil` gains `ignore(FPlayer owner, UUID target)`, `unignore(FPlayer owner, UUID
   target)` and `getIgnored(FPlayer owner)`, backed by the same section (the owner must be loaded),
   so a sibling plugin can do what the removed `ignorePlayer` promised. The command works on the
   same section methods (`IgnoreData.ignore/unignore/getIgnored`).
8. **`DataStore.yml`**: no longer opened; its `IgnoreList` block is not read. FinalChat is
   not on the list of plugins that import 2.x data, so there is no import; production servers never
   created the file.
9. Works on every platform the `:common` module runs on: nothing in the command, the section or the
   filter names a Bukkit or Hytale type.

## Acceptance criteria

- [ ] `/chat ignore Bob` by Alice, then Bob speaks in the global channel: Alice does not receive the
      line; every other member does.
- [ ] `/chat ignore Bob` a second time: Alice receives Bob's lines again, and the answer is the
      "removed" message.
- [ ] Alice ignores Bob, the server restarts, Alice logs in: Bob is still ignored (the section is
      persisted).
- [ ] Bob sends `/ftell Alice hi` while Alice ignores him: Alice receives nothing, Bob receives the
      refusal message.
- [ ] `/chat ignore Alice` by Alice is refused with its own message and changes nothing.
- [ ] `/chat ignore` with no argument lists the ignored names, or the "nobody" message.
- [ ] With an Essentials that carries `ESAPIUtil` installed, `/chat ignore Bob` changes nothing and
      points to the Essentials command; filtering follows Essentials.
- [ ] A unit test covers the toggle (add, remove, self-refusal) and `isIgnoring` without an external
      source, over the section alone.
- [ ] `IgnoreUtil.ignore`/`unignore`/`getIgnored` are public and documented, over the section the
      command writes.
- [ ] A player without `finalchat.command.ignore` is refused by `/chat ignore`.
- [ ] A unit test proves `CHAT_PROVIDER.isIgnoringAsync` answers from storage for an ignorer who is
      not in memory, while the synchronous answer stays memory-only.
- [ ] Another plugin calling `EverNifeCore.getProviders().getIgnores().isIgnoring(alice, bob,
      IgnoreKind.PRIVATE_MESSAGE)` gets `true` while Alice ignores Bob; after FinalChat is disabled
      the core answers `false`.
