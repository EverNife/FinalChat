---
title: FinalChat - Commands and permissions
nav: Commands and permissions
summary: Every command, its permission and an example to copy.
keywords: [command list, permission, finalchat.command, /g, /l, /ch, /ftell, /tell, /msg, /reply, /r, /chat ignore, /chat spy, /muteall, mute, colour codes]
related: [config, installation]
icon: terminal
---
The commands of a channel, `/ftell`, `/reply`, `/channellock`, `/chat ignore` and `/chat spy` are for players only.

| Command | What it does | Permission |
|---|---|---|
| [/g and /l](#channel-commands) | Talk in a channel | The one of the channel, if it has one |
| [/channellock](#channellock) | Chooses your channel | The one of the channel, if it has one |
| [/ftell](#ftell) | Sends a private message | None |
| [/reply](#reply) | Answers a private message | None |
| [/chat ignore](#chat-ignore) | Stops you from hearing a player | `finalchat.command.ignore`{copy} |
| [/chat spy](#chat-spy) | Shows the conversations of others | `finalchat.command.spy`{copy} |
| [/chat reload](#chat-reload) | Reads `config.yml` again | `finalchat.command.reload`{copy} |
| [/muteall](#muteall) | Silences the whole chat | `finalchat.command.muteall`{copy} |

## Channel commands

Talks in a channel without leaving yours. Each channel has two commands, its name and its `alias`: `/global` and `/g`, `/local` and `/l`.

```
/l Is anybody here?
```

**Usage:** `/g [message]`

Without a message, the channel becomes yours, as with [/channellock](#channellock). A channel with a permission has its commands only for who has it. The `alias` and the distance come from the [channel](wiki:config#channels): `/l` reaches 150 blocks.

## /channellock

Chooses the channel where your normal chat lines go. Aliases: `/ch`, `/channel`, `/lock`.

```
/ch local
```

**Usage:** `/channellock <Channel>`

Write the name of the channel or its `alias`. The answer is "Channel [Local] defined as your default.". A channel whose permission you do not have answers "Channel ... not found!".

Everybody starts in `Global`. The choice is not saved: after a restart, everybody is in `Global` again. `/chat reload` keeps it, unless the channel left `config.yml`.

## /ftell

Sends a private message to an online player. Aliases: `/tell`, `/whisper`, `/msg`, `/m`, `/t`, `/w`, `/private`.

```
/ftell Steve Where are you?
```

**Usage:** `/ftell <Player> <msg>`

If Steve ignores you, the answer is "Steve is ignoring you." and the message does not go. On Bukkit, a player you cannot see, such as one in vanish, answers as offline.

If `/tell` or `/msg` answers in the format of another plugin, that plugin took the name. Use `/ftell`.

## /reply

Answers the last player who talked to you in private, or whom you wrote to. Aliases: `/r`, `/responder`.

```
/r On my way
```

**Usage:** `/reply <msg>`

When nobody talked to you, or that player left, the answer is "You do not have anyone to answer right now!".

## /chat ignore

Stops you from hearing a player: their lines in the chat do not reach you, and their private messages are refused. Run it again to hear them again.

```
/chat ignore Steve
```

**Usage:** `/chat ignore [player]`

Without a player, it lists who you ignore. The player can be offline, if they joined the server before. The list is saved, and stays after a restart.

Nobody can use it until you [give the permission](wiki:installation#let-the-players-ignore-others). FinalChat reads only its own list: who was ignored with the `/ignore` of Essentials is heard again.

## /chat spy

Shows you a copy of the private messages, and of the lines in channels with a distance, that did not reach you.

```
/chat spy on &c
```

**Usage:** `/chat spy [ON|OFF] [color]`

| Argument | What it is | Default |
|---|---|---|
| `ON`, `OFF` | Turns it on and off. Without it, shows if it is on | - |
| `color` | The colour of the copies, as `&c` | `&7`, gray |

The mouse over a copy shows who heard it. A channel with no distance, such as `Global`, is not copied: you already read it. The spy turns off when you leave the server.

## /chat reload

Reads `config.yml` again and makes the commands of the channels again. The console can use it too.

```
/chat reload
```

The answer is "The plugin [FinalChat] has been reloaded!". `/chat` alone shows the help. The full name is `/finalchat`.

## /muteall

Silences the whole chat: who does not have `finalchat.chat.mute.bypass`{copy} cannot talk in the channels or send private messages.

```
/muteall on
```

**Usage:** `/muteall <On|Off>`

Those players see "You are muted!" when they try. Give the bypass to the staff, so they can still talk. `/muteall off` ends it, and so does a restart. The console can use it.

There is no command to mute only one player.

## Colour codes

Every player can write colour codes, such as `&a`, in the chat and in private messages. No permission turns this off: `finalchat.chat.color` does not limit it.
