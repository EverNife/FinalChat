---
title: FinalChat - Commands and permissions
nav: Commands and permissions
summary: Every command, its permission and an example to copy.
keywords: [command list, permission node, fancychat.command, /g, /l, /ch, /tell, /msg, /r, /mute, /tempmute, /chat spy, reply, color]
related: [config, installation]
---
The answers of these commands are in Portuguese in every server.

| Command | What it does | Permission |
|---|---|---|
| [/g and /l](#g-and-l) | Talks in a channel | None |
| [/channellock](#channellock) | Keeps you in a channel | The one of the channel, if it has one |
| [/tell](#tell) | Sends a private message | None |
| [/mute](#mute) | Stops a player from talking | Backwards: see [the command](#mute) |
| [/chat](#chat) | Shows the help | None |
| [/chat spy](#chat) | Shows the messages of others | `fancychat.command.spy`{copy} |
| [/chat reload](#chat) | Reads the settings again | `fancychat.command.reload`{copy} |

## /g and /l

Talks in a channel without leaving yours. `/g` is the global one, and `/l` is the local one, up to 150 blocks away.

```
/l Is there anybody here?
```

**Usage:** `/g [message]`

Without a message, you stay in that channel. Each channel of your `config.yml` has its own command, the `alias` of the [channel](wiki:config#channels). The full name is `/inchannel`, but only the shortcuts work.

## /channellock

Chooses the channel where your normal messages go. Aliases: `/ch`, `/channel`, `/lock`.

```
/ch local
```

**Usage:** `/channellock <channel>`

Write the name of the channel or its shortcut. Everybody starts in `Global`.

## /tell

Sends a private message to an online player. Aliases: `/msg`, `/t`, `/w`, `/r`, `/private`.

```
/tell Steve Where are you?
```

**Usage:** `/tell [Player] <message>`

After the first message, the name is optional: `/r On my way` goes to the last person you talked to. If the first word is the name of an online player, the message goes to that player.

## /mute

Stops a player from talking in the channels and in private messages. Aliases: `/tempmute`, `/chatmute`, `/silence`.

```
/mute Steve 30m
```

**Usage:** `/mute <Player> <time>`

| Time | It means |
|---|---|
| `30s`, `5m`, `3h` | Seconds, minutes, hours |
| `1d`, `1w`, `1mo` | Days, weeks, months of 30 days |

Any other letter, as in `1x`, mutes forever. There is no command to remove it: use `/mute Steve 1s`.

> [!WARNING]
> Who has the permission `fancychat.command.mute` **cannot** use this command, and who does not have it can. [Set it like this](wiki:installation#close-the-mute-command). The console cannot use it.

## /chat

Shows the help and has the commands of the staff. Aliases: `/fancychat`, `/fchat`.

```
/chat spy
```

**Usage:** `/chat <help|spy|reload|ignore|ignorelist>`

| Sub-command | What it does |
|---|---|
| `help` | Lists the commands |
| `spy` | Turns on and off a copy of private messages, and of the channels with a distance |
| `reload` | Reads `config.yml` again |
| `ignore`, `ignorelist` | Not ready in this version: they only answer that |

After `reload`, everybody goes back to the `Global` channel.

## Permissions for the chat

Let a group write with color codes, such as `&a`:

| Permission | What it allows |
|---|---|
| `fancychat.chat.color`{copy} | Colors in the channels |
| `fancychat.color`{copy} | Colors in private messages |
| `fancychat.chat.spy`{copy} | Shows the `spy` line in the help. It does not allow the command |

`fancychat.chat.globalByppas` also exists, but has no use in this version.
