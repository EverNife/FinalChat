---
title: FinalChat - Hytale
nav: Hytale
summary: On Hytale, FinalChat runs the private messages and the commands of the channels, and leaves the normal chat as it is.
keywords: [hytale, mods, install hytale, FinalChat-Hytale, private message, channel command, difference]
related: [installation, commands, config]
icon: cube
---
## Install on Hytale

1. Put the Hytale jar of [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) in `mods/`.
2. Put `FinalChat-2.0.1-Hytale.jar` in `mods/`. It is on the [releases page](https://github.com/EverNife/FinalChat/releases).
3. Restart the server.

The files are in `mods/EverNife_FinalChat/`, the same `config.yml` and `localization/` of Bukkit.

## What works

- The [commands of the channels](wiki:commands#channel-commands), with the message: `/g Hello`{copy} builds the line with the tags of the channel.
- [/ftell](wiki:commands#ftell) and [/reply](wiki:commands#reply), with the format of `TellTag`.
- [/chat ignore](wiki:commands#chat-ignore), [/chat spy](wiki:commands#chat-spy), [/chat reload](wiki:commands#chat-reload) and [/muteall](wiki:commands#muteall).

With PlaceholderAPI for Hytale, its placeholders work in the tags too.

## What is different

FinalChat does not touch the normal chat of Hytale. A line written without a command keeps the format of the game and goes to everybody. So:

- `/channellock`, or a channel command without a message, chooses a channel, but the normal chat does not use it.
- `/muteall` and `/chat ignore` work on the channel commands and the private messages, not on the normal chat.
- A mention has no sound, and there is no check for players in vanish.
