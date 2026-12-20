---
title: FinalChat - Installation
nav: Installation
summary: Put two jars on the server and restart. Coming from 1.0.2, also bring your config.yml.
keywords: [install, download, requirements, evernifecore, placeholderapi, evernifefancychat, update, 1.0.2, dependency, jar]
related: [commands, config, hytale, troubleshooting]
icon: download
---
## Install

1. Put [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) in `plugins/`.
2. Put `FinalChat-2.0.1-Minecraft.jar` in `plugins/`. It is on the [releases page](https://github.com/EverNife/FinalChat/releases).
3. Restart the server.

It runs on Bukkit, Spigot and the servers made from them, such as Paper, with Java 8 or newer. It runs on Minecraft 1.7.10 up to the latest version. For Hytale, see [Hytale](wiki:hytale).

> [!WARNING]
> FinalChat does not start without EverNifeCore, and EverNifeCore 2 does not work with this version. Use one that starts with 3.

## Let the players ignore others

`/chat ignore` needs a permission that you give. Give it to the group of all players. With LuckPerms:

```
/lp group default permission set finalchat.command.ignore true
```

## PlaceholderAPI, if you want

With PlaceholderAPI, its placeholders work in the [tags](wiki:config#placeholders), such as the prefix of the rank. Without it, FinalChat works the same, and those placeholders stay as text.

## Update from 1.0.2

Version 1.0.2 was called EverNifeFancyChat. The name of the plugin changed, and so did its folder.

1. Stop the server.
2. Delete `EverNifeFancyChat-1.0.2.jar` from `plugins/`.
3. Put EverNifeCore 3 and `FinalChat-2.0.1-Minecraft.jar` in `plugins/`.
4. Create the folder `plugins/FinalChat/` and copy into it the `config.yml` of `plugins/EverNifeFancyChat/`.
5. Start the server.

Your channels, tags and private message format are read as they were. Then read [what changes](#what-changes-after-the-update).

## What changes after the update

- `DataStore.yml` is not read. The mutes in it are gone, and `/mute` no longer exists: [/muteall](wiki:commands#muteall) silences the whole chat.
- The tokens `{faction-name}` and the other `{faction-...}` stay as text. Take `factions-prefix` out of the `tag-builder` of your channels.
- The messages come in the language of EverNifeCore, English if you did not change it. For Portuguese, run `/eclocale set FinalChat PT_BR`{copy}.
- When everything works, you can delete `plugins/EverNifeFancyChat/`. FinalChat does not read it.

### The permissions
The permissions start with `finalchat.`:

| 1.0.2 | 2.0.1 |
|---|---|
| `fancychat.command.reload` | `finalchat.command.reload` |
| `fancychat.command.spy` | `finalchat.command.spy` |
| `fancychat.chat.globalByppas` | `finalchat.chat.mute.bypass` |
| `fancychat.command.mute` | None: the command no longer exists |
| `fancychat.chat.color` | None: see [colour codes](wiki:commands#colour-codes) |

## The files it creates

They are in `plugins/FinalChat/`.

| File | What it is |
|---|---|
| `config.yml` | The [channels and tags](wiki:config) |
| `localization/` | The messages, in English and Brazilian Portuguese |

The ignore lists are saved by EverNifeCore, with the data of each player. To change the language, see [Languages](wiki:evernifecore/language). The command is `/eclocale`, and its permission is `evernifecore.command.fclocale`.
