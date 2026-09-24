# FinalChat - contract changes, 1.0.8 -> 2.0.1

Status: pending review (the owner replaces it with "approved <date>"). Anything not listed is unchanged.

| Surface | Before | After | Why |
|---|---|---|---|
| Command | `/whispper` (alias of the private message) | `/whisper`; the other aliases (`/ftell`, `/tell`, `/t`, `/w`, `/m`, `/msg`, `/private`) are unchanged | typo in the alias |
| Placeholder | lang keys used `%channel_name%`, `%reason%`, `%channel%`, `%spy_status%` | `${channel_name}`, `${reason}`, `${channel}`, `${spy_status}`; a `lang_XX.yml` already on a server keeps the old text until edited | 3.x locale placeholder syntax |
| Placeholder | chat tokens `{faction-name}`, `{faction-owner}`, `{faction-kdr}`, `{faction-kills}`, `{faction-deaths}`, `{faction-lifetime}`, `{faction-motd}`, `{faction-description}` (MassiveCore Factions) | not resolved; the text stays literal | the Factions integration is gone; no server runs MassiveCore |
| Placeholder | `{player-prefix}`: the player's CustomTag when one was active, else `%vault_prefix%` | always `%vault_prefix%` (PlaceholderAPI) | the CustomTag subsystem never loaded; per-player tags live in the FinalTags plugin |
| Config | `ConfigVersion` gate: when it differed from 3, every default was written again on each boot | no version key; only missing keys are seeded, operator edits are kept | the gate never closed (production had `ConfigVersion: 1`) |
| Config | `TagFormats.factions-prefix` seeded by default | not seeded; an existing block is still read as an ordinary tag | Factions integration removed |
| Config | `CustomTags.yml` opened, `DataStore.yml` `CustomTag.*` read (code without a caller) | neither is read | CustomTag subsystem removed |
| Locale | spy on/off answers, the global-mute reason, "nobody close enough" and the channel-lock answer were Portuguese text in the code | lang keys `CHAT_SPY_ENABLED`, `CHAT_SPY_DISABLED`, `GLOBAL_MUTE_REASON`, `NOBODY_CLOSE_ENOUGH`, and `CHANNEL_DEFINED_AS_YOUR_DEFAULT` for the lock; same Portuguese text | operator-editable messages |
| Behaviour | `/chat reload` cleared every player's locked channel (all back to Global) | the locked channel survives the reload; only a channel removed from config.yml sends its players back to Global | kept as is: a reload re-reads config, it does not reset players |
| Behaviour | `/<channel> <msg>` stashed the channel on the player and fired an `AsyncPlayerChatEvent` | fires `ChannelCommandChatEvent extends AsyncPlayerChatEvent` (`minecraft`), which carries the channel; every `AsyncPlayerChatEvent` listener still sees it, and two quick lines can no longer swap channels | the stash was read back by another thread |
| Behaviour | `TagFormats.<tag>.placeholderCondition` never matched (the split on `"\|"` cut every character) | the condition is applied: a tag whose two placeholders differ is left out of the line | bug |
| Behaviour | a mention with the receiver's name three or more times cut the rest of the message | the whole message is kept | bug |
| Behaviour | with an Essentials lacking `ESAPIUtil`, FinalChat's own ignore list was never loaded | the own list is always loaded; Essentials answers only when `ESAPIUtil` exists | bug |
| Log | console progress lines in Portuguese, prefixed `[Info]` / `[Debug]` | English, through the plugin logger | house rule for logs |
| Main class | `br.com.finalcraft.finalchat.FinalChat` (`extends JavaPlugin`) | `br.com.finalcraft.finalchat.minecraft.FinalChatBukkitPlugin`; Hytale `br.com.finalcraft.finalchat.hytale.FinalChatHytalePlugin` | platform entry points; the shared bootstrap is `common.FinalChat` |
| Maven coordinate | `br.com.finalcraft:FinalChat:1.0.8` (the whole plugin, Bukkit listener and main class included) | `br.com.finalcraft:finalchat-common:2.0.1` (the `common` module only, with `-sources` and `-javadoc`) | siblings compile against the platform-neutral API |
| Event | `FinalChatSendChannelMessageEvent extends org.bukkit.event.Event implements Cancellable`, `super(true)`, always fired with `callEvent` | `extends ECEvent implements IECEvent, ECCancellable` (`common.api`), posted on the EverNifeCore event bus only when someone listens; async follows the posting thread | every event goes through the bus |
| Event | `FinalChatSendChannelMessageEvent(CommandSender, FancyChannel, String)`, `getSender()` -> `CommandSender`, `getHandlers()`, `getHandlerList()` -> `HandlerList` | `(FCommandSender, FancyChannel, String)`, `getSender()` -> `FCommandSender`; no `getHandlers()`; `getHandlerList()` -> `Object` | platform-neutral sender |
| Public API | packages `br.com.finalcraft.finalchat.*` | `br.com.finalcraft.finalchat.common.*` (everything below unless noted) and `.minecraft.*` | module split |
| Public API | `FinalChat.instance`, `FinalChat.info(String)`, `FinalChat.debug(String)`, `@ECPlugin.Reload onReload()` | `FinalChat.get()`, `FinalChat.get().getLog()`, `onECPluginReload()`; `FinalChat.chatLog(String)` stays | 3.x bootstrap |
| Public API | none (join and quit were `FancyChatListener` Bukkit handlers) | `FinalChat.subscribeToTheBus(ECPluginData)`, a default method of the bootstrap that seats players in channels on login and clears them (and their spy state) on quit | join and quit are platform-neutral |
| Public API | none (the Bukkit calls were made in place) | `common.platform.ChatPlatformBridge`, the platform seam for chat delivery: static `get()` and `use(ChatPlatformBridge)` (`null` restores the neutral one), and overridable `canSee(FPlayer, FPlayer)`, `playMentionSound(FPlayer)`, `forConsoleLog(String)`, `sendChannelCommandMessage(FPlayer, FancyChannel, String)`; the Bukkit plugin installs a subclass that raises `ChannelCommandChatEvent` | the `common` module cannot call Bukkit |
| Public API | `FinalChatApi.getPlayerChannel(Player)` (loaded the section) | `getPlayerChannel(FPlayer)`; `null` when the session is not loaded, never blocks | platform-neutral player, no blocking load |
| Public API | `FancyChannel.addMember(Player)`, `removeMember(Player)`, `getPlayersOnThisChannel()` -> `List<Player>`; public fields `playersOnThisChannel`, `tagsFromThisBuilder` | `addMember(FPlayer)`, `removeMember(FPlayer)`, `getPlayersOnThisChannel()` -> `List<FPlayer>`; both fields private, read through the getters | platform-neutral player; the member list is read from another thread |
| Public API | `ThirdPartTagsParser.parseThirdParts(String, Player, Player)`, abstract `parseTags(String, Player, Player)`; no way to unregister | `(String, FPlayer, FPlayer)` in both; `removeThirdPartTagsParser(ThirdPartTagsParser)` added; the registry is copy-on-write | platform-neutral player; a reload re-registered parsers twice |
| Public API | `DefaultParser.initialize()`, `parseTags(String, Player, Player)` | `parseTags(String, FPlayer, FPlayer)`; `shutdown()` added | as above |
| Public API | `FactionsParser` | removed | Factions integration removed |
| Public API | `CustomTag`, `CustomTagUtil`, `ConfigManager.customTags`, `ConfigManager.getCustomTags()` | removed | CustomTag subsystem removed (never initialized) |
| Public API | `IgnoreUtil.ignorePlayer(String, String)` (answered `true` on removal and threw on a new player) | removed; the ignore command and its write API are specified in `specs/ignore-command.md` | broken and without a caller; the feature is rebuilt on its own storage |
| Public API | `IgnoreUtil.isIgnoring(Player, Player)`, `hasChannelPermission(Player, FancyChannel)` | `(FPlayer, FPlayer)`, `(FPlayer, FancyChannel)`; `IgnoreSource`, `useSource(IgnoreSource)`, `clearSource()` added | platform-neutral player; Essentials plugs in from the Bukkit module |
| Public API | `ChannelManager.playerJoined(Player)`, `playerLeaved(Player)` | `(FPlayer)` | platform-neutral player |
| Public API | `MuteUtil.isMuted(Player)`, `getMuteMessage(Player)` | `(FPlayer)` | platform-neutral player |
| Public API | `PublicMessage.sendPublicMessage(Player, FancyChannel, String)`, `doTheDeploy(List<FancyText>, Player, Player, int)`, `calcDistance(Player, Player)` | same methods with `FPlayer` | platform-neutral player |
| Public API | `PrivateMessage.sendTell(Player, Player, String)` | `sendTell(FPlayer, FPlayer, String)` | platform-neutral player |
| Public API | `SpyMessage.changeSpyState(Player, String, boolean)`, `isSpying(Player)`, `spyOnThis(List<FancyText>, List<Player>)` | same methods with `FPlayer` | platform-neutral player |
| Public API | `FancyTextUtil.parsePlaceholdersAndClone(FancyText, Player)` | `(FancyText, FPlayer)` | platform-neutral player |
| Public API | `PlaceHolderIntegration.parsePlaceholder(String, Player)`, `hasPlaceholderApi`, `initialize()` | `parsePlaceholder(String, FPlayer)`; the flag and `initialize()` removed (PlaceholderAPI presence is checked by the core) | nothing read the flag |
| Public API | `ConfigManager.initialize(JavaPlugin)` | `initialize(ECPluginData)`; `reload()` added | 3.x plugin handle |
| Public API | `ConfigManager.mainConfig`, `dataStore`, `getMainConfig()`, `getDataStore()` typed `br.com.finalcraft.evernifecore.config.Config` | typed `br.com.finalcraft.everyconfig.config.Config` | 3.x config type, opened through `ConfigFactory` |
| Public API | `CommandRegisterer.registerCommands(JavaPlugin, boolean)` | `registerCommands(ECPluginData, boolean)` | 3.x plugin handle |
| Public API | `FancyPlayerData(PlayerData)`, `savePDSection()` | no-arg constructor; `savePDSection()` gone; registered as section `chatsession`, kept in memory for the whole session | 3.x player data |
| Public API | `ArgParserFancyChannel.parserArgument(CommandSender, Argumento)` | `parse(ParseCall)` -> `ParseResult<FancyChannel>`; still registered as a global parser | 3.x argument parser API |
| Public API | `ArgParserFancyChannel.CHANNEL_NOT_FOUND` `private static` | `public static` | same visibility as every other `@FCLocale` message in the plugin |
| Public API | command methods `CMDTell.tell/reply`, `CMDChannelLock.lockChannel`, `CMDInChannel.inChannel`, `CoreCommand.spy` take `Player`; `CMDMuteAll.mute`, `CoreCommand.reload` take `CommandSender` | `FPlayer` / `FCommandSender`; `CoreCommand.spy` no longer takes `MultiArgumentos` | 3.x command engine |
| Public API | `FancyChatListener` (`listener`), with `onJoin(ECFullyLoggedInEvent)` and `onQuit(PlayerQuitEvent)` | `minecraft.listener.FancyChatListener`, `onChat` only; join and quit are handled on the event bus by the shared bootstrap | join and quit are platform-neutral |

Unchanged: the permission nodes (`finalchat.command.reload`, `finalchat.command.muteall`,
`finalchat.command.spy`, `finalchat.chat.color`, `finalchat.chat.mute.bypass`) and the per-channel
`ChannelFormats.<name>.permission`; the commands `/finalchat` (`/chat`) with `spy [ON|OFF] [color]` and
`reload`, `/channellock` (`/ch`, `/channel`, `/lock`), `/muteall`, `/reply` (`/responder`, `/r`) and
the per-channel `/<name>` and `/<alias>`; `depend: [EverNifeCore]`; `softdepend: [PlaceholderAPI,
Factions, Essentials]`; the `config.yml` keys `Settings.*`, `TellTag.*`, `TagFormats.*`,
`ChannelFormats.*`; the `DataStore.yml` `IgnoreList.*` block (read, never written); the chat tokens
`{player}`, `{playername}`, `{msg}`, `{player-prefix}`, `{sender}`, `{receiver}`; the public API of
`FinalChatApi` (other than `getPlayerChannel`), `FancyChannelController`, `FancyTag`, `TellTag`,
`PermissionNodes`, `FChatMessages` (keys added, none removed) and `FancyPlayerData`'s getters and
setters; `FancyChannel` as a global argument type for any plugin's commands; a line typed before the
player's session loads is still delivered, to the global channel.
