# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project follows
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Changed

- Nothing for server owners; compiles against the current EverNifeCore.

## [2.0.1] - 2026-09-24

Rebuilt on EverNifeCore 3.x: channels, tags, the message pipeline, private messages and every command
live in a platform-neutral `common` module; the Bukkit plugin adds the public-chat listener and the
Essentials ignore hook, and a Hytale plugin runs private messages and channel commands.

### Added

- **`/chat ignore [player]`** toggles a player in your ignore list (online or offline) and, without a
  player, lists who you ignore. It needs `finalchat.command.ignore`, which no one but an op holds
  until you grant it - give it to the default group so ordinary players can use it. The list is kept
  per player, by uuid, in the `chatignores` player-data section, loaded when the player logs in or
  when FinalChat enables while he is online. While Essentials' ignore list is in use the command
  changes nothing and points to `/ignore`.
- **Private messages respect ignores:** `/ftell` and `/reply` to a player who ignores you are refused
  with a message.
- **FinalChat answers the EverNifeCore ignore registry** for chat (and, through it, private
  messages), so other plugins that ask the core honour the same list - for an offline player too,
  when they ask asynchronously. `IgnoreUtil.ignore`,
  `unignore` and `getIgnored` let a plugin edit and read it.

### Changed

- **The public API takes `FPlayer` and `FCommandSender`** instead of Bukkit's `Player` and
  `CommandSender`, under `br.com.finalcraft.finalchat.common.*`, published as
  `br.com.finalcraft:finalchat-common` with sources and javadoc to the local Maven repository only
  (1.0.8 was also uploaded to `maven.petrus.dev/public`).
- **`FinalChatSendChannelMessageEvent` is posted on the EverNifeCore event bus** and keeps its own
  Bukkit handler list, so a Bukkit `@EventHandler` on it still receives it.
- **`/<channel> <msg>` is raised as `ChannelCommandChatEvent`, a subclass of `AsyncPlayerChatEvent`**
  that carries the channel: other chat listeners keep seeing channel-command lines, and two quick
  lines can no longer land in each other's channel. The Bukkit plugin raises it through its
  `ChatPlatformBridge`, the new `common` seam a platform subclasses for visibility, the mention sound,
  the console line and channel-command delivery.
- **`FancyChannel` stays a global argument type**, so any plugin's command can declare it.
- **A locked channel survives `/chat reload`**; only a channel removed from `config.yml` sends its
  players back to Global.
- **Locale placeholders use `${name}` and a lang key was renamed (below).** Delete FinalChat's
  `localization/lang_XX.yml` files so new ones are generated with the current keys and placeholders;
  if you customized a text, apply it again in the new file.
- **Messages that were Portuguese text in the code are lang keys**, with the same text.
- **Console log lines are in English.**
- **The MassiveCore Factions tokens (`{faction-*}`) are no longer resolved** and the
  `TagFormats.factions-prefix` tag is no longer seeded; no server runs MassiveCore. The `Factions`
  soft dependency stays in `plugin.yml`.
- **Ignore lists moved out of `DataStore.yml`.** The file is no longer created or read; its
  `IgnoreList` block, which nothing ever wrote, is not imported. `IgnoreUtil.ignorePlayer` gave way to
  `ignore`/`unignore`/`getIgnored`.
- **Misspelled public names are fixed:** `ThirdPartTagsParser` is `ThirdPartyTagsParser` (with
  `parseThirdPartyTags`, `addThirdPartyTagsParser`, `removeThirdPartyTagsParser`),
  `ChannelManager.playerLeaved` is `playerLeft`, and the `/reply` message key
  `YOU_DO_NOT_HAVE_ANYONE_TO_ASNWER` is `YOU_DO_NOT_HAVE_ANYONE_TO_ANSWER` - delete the
  `lang_XX.yml` files so they are generated again with the new key.
- **A failing Essentials ignore call drops Essentials' list until the next reload** with one warning,
  and FinalChat's own list answers, instead of a stack trace on every chat line.
- **`/chat reload` answers the console too, and plays no sound.**
- **A command that throws answers the sender with a message** and logs the cause, instead of the
  server's generic error.
- **A player-only command run from the console answers** "Only a player can use this - it needs
  somebody standing in the world." instead of "Only players can use this command!.".
- **The console prints `FinalChat successfully enabled!`** after each enable, and warns when a
  command cannot be registered or a player's ignore list cannot be loaded. The listener line names
  the new class, `br.com.finalcraft.finalchat.minecraft.listener.FancyChatListener`.
- **`/chat <unknown>` lists the subcommands you may use** instead of the parameter error; a dashed
  word there (`/chat --abc`) is such an unknown subcommand. After a subcommand, words starting with
  `-` stay text in every command, as before.
- **`config.yml` is written again on every enable and `/chat reload`.** Values and extra keys are
  kept; the `Settings` and `TellTag` blocks carry the plugin's comments, replacing any comment written
  there by hand, and a missing `TellTag.suggest-command` is added as `''`. Those two blocks are read
  through the new `FinalChatSettings` bean (`FinalChatSettings.get()`).
- **An unreadable `config.yml` is copied to `config.yml.bak`** and FinalChat starts on the defaults,
  without the old `Failed to load YML file` warning; it was copied to `config.yml.corrupted` before.
- **`config.yml` gains a `DebugMode.enabled: false` block**, seeded by EverNifeCore on every enable.
- **Disabling FinalChat unregisters its commands, listeners and parsers**, a server stop included,
  with one console warning per command label and alias and one line per player-data section.
- **Colour codes in chat:** EverNifeCore 3.x reads every `&` in a chat line as a colour code, so
  `finalchat.chat.color` no longer keeps players from colouring their chat and private messages.
- **`/ftell` tab completion suggests every online player**, vanished ones included.

### Fixed

- **`TagFormats.<tag>.placeholderCondition` works.** A tag with a condition was never shown and
  every chat line logged a parse error; the tag now shows when its two placeholders match.
- **A mention repeating the receiver's name three or more times keeps the whole message.**
- **FinalChat's own ignore list is loaded on a server whose Essentials has no ignore API.**
- **`config.yml` defaults are seeded only where a key is missing.** The version gate re-wrote every
  default on each boot.
- **The private-message alias `/whisper` is spelled right** (it was `/whispper`).

### Removed

- **The CustomTag code (`CustomTag`, `CustomTagUtil`, `CustomTags.yml`).** Nothing ever initialized
  it; per-player tags are the FinalTags plugin's job.
