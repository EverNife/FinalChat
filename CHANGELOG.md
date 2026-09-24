# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project follows
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.0.1] - 2026-09-24

Rebuilt on EverNifeCore 3.x: channels, tags, the message pipeline, private messages and every command
live in a platform-neutral `common` module; the Bukkit plugin adds the public-chat listener and the
Essentials ignore hook, and a Hytale plugin runs private messages and channel commands. Contract
changes are listed in [CONTRACT-CHANGES.md](CONTRACT-CHANGES.md).

### Changed

- **The public API takes `FPlayer` and `FCommandSender`** instead of Bukkit's `Player` and
  `CommandSender`, under `br.com.finalcraft.finalchat.common.*`, published as
  `br.com.finalcraft:finalchat-common` with sources and javadoc - see CONTRACT-CHANGES.md.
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
- **Locale placeholders use `${name}`.** A `lang_XX.yml` already written on a server keeps the old
  `%name%` text until it is edited.
- **Messages that were Portuguese text in the code are lang keys**, with the same text.
- **Console log lines are in English.**
- **The MassiveCore Factions tokens (`{faction-*}`) are no longer resolved** and the
  `TagFormats.factions-prefix` tag is no longer seeded; no server runs MassiveCore. The `Factions`
  soft dependency stays in `plugin.yml`.
- **`IgnoreUtil.ignorePlayer` is gone until the ignore command lands.** It had no caller and broke on
  use; the command, its storage and its write API are specified in `specs/ignore-command.md`.

### Fixed

- **`TagFormats.<tag>.placeholderCondition` works.** It never matched before, so a tag with a
  condition may now be left out of lines where it used to show.
- **A mention repeating the receiver's name three or more times keeps the whole message.**
- **FinalChat's own ignore list is loaded on a server whose Essentials has no ignore API.**
- **`config.yml` defaults are seeded only where a key is missing.** The version gate re-wrote every
  default on each boot.
- **The private-message alias `/whisper` is spelled right** (it was `/whispper`).

### Removed

- **The CustomTag code (`CustomTag`, `CustomTagUtil`, `CustomTags.yml`).** Nothing ever initialized
  it; per-player tags are the FinalTags plugin's job.
