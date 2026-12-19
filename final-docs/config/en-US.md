---
title: FinalChat - Channels and tags
nav: Channels and tags
summary: Create channels, and choose the colour, the prefix, the hover text and the click of every line.
keywords: [config.yml, ChannelFormats, TagFormats, TellTag, Settings, channel, staff channel, local chat, distance, prefix, format, hover, click, placeholder, placeholderCondition, mention]
related: [commands, troubleshooting]
icon: gear
---
The file is `plugins/FinalChat/config.yml`. After you change it, run `/chat reload`{copy}.

## Channels

Create a channel with a command, a distance and a permission. This one is only for the staff, and the command is `/s`:

```yaml
ChannelFormats:
  Staff:
    alias: s
    distance: -1
    tag-builder: ch-staff,nickname,global-premes
    permission: myserver.chat.staff
```

| Setting | What it is | If it is missing |
|---|---|---|
| `alias` | The short command of the channel. The name is a command too | The first letter of the name |
| `distance` | How many blocks away a line is heard, in the same world. `-1` is the whole server | `-1` |
| `tag-builder` | The [tags](#tags) of the line, in order, with commas and **without spaces** | An empty line |
| `permission` | Who reads the channel and uses its commands. You choose the name | Everybody |

A player who gets the permission while online starts to read after joining again, or after `/chat reload`.

## The ready channels

The file comes with `Global` (`/g`, the whole server) and `Local` (`/l`, 150 blocks). Everybody starts in the channel named in `Settings.globalChannelName`, `Global` by default.

A ready channel or tag that you delete comes back at the next start or `/chat reload`. To turn `Local` off, give it a permission that you give to nobody:

```yaml
ChannelFormats:
  Local:
    permission: myserver.chat.local
```

## Tags

Each piece of the line is a tag. `{msg}` is where the message goes: without a tag that has it, the line comes without the message.

```yaml
TagFormats:
  ch-staff:
    format: '&7[&cS&7]'
    hover-messages:
      - '&3Only the staff reads this'
    run-command: /ch staff
```

| Setting | What it is |
|---|---|
| `format` | The text, with colour codes and [placeholders](#placeholders) |
| `hover-messages` | The lines that appear when the mouse is over it |
| `run-command` | A command that the player runs with a click |
| `suggest-command` | A text that a click puts in the chat box |

### The ready tags
The ready tags are `ch-global`, `ch-local`, `nickname`, `global-premes` and `local-premes`. A click on `[G]` or `[L]` chooses that channel. A click on a name runs `/info <name>`: if your server has no `/info`, change the `run-command` of `nickname`, or make it `''`.

## Show a tag only to some

A tag can appear only for who has a permission, or only when two values are equal.

```yaml
TagFormats:
  vip:
    format: '&6[VIP] '
    permission: myserver.vip
  nether:
    format: '&c[Nether] '
    placeholderCondition: '%player_world%|world_nether'
```

| Setting | The tag appears when |
|---|---|
| `permission` | Who writes has this permission |
| `placeholderCondition` | The two sides of the `\|` are equal after the placeholders, without caring for upper case |

Put the tag in the `tag-builder` of a channel. The example of `nether` needs PlaceholderAPI with its `player` expansion.

## Private messages

Change how `/ftell` and `/reply` look to who sends and to who receives.

```yaml
TellTag:
  sender-format: ' {sender} &b-> &r{receiver}&r > &f'
  receiver-format: ' {sender} &c-> &r{receiver}&r > &f'
  hover-messages:
    - '&3This is a private message'
  suggest-command: '/reply '
```

`{sender}` is who wrote, and `{receiver}` is who receives. The message goes after this text. The two formats above are the default. `suggest-command` is empty by default: with the example, a click puts `/reply ` in the chat box. A `/` is added if it is missing.

## Placeholders

Use them in `format`, in `hover-messages` and in the commands of a click:

| Placeholder | What it shows |
|---|---|
| `{player}` | The name of who wrote. Also `{playername}` |
| `{msg}` | The message. Only in the `format` of a tag |
| `{player-prefix}` | The prefix of the rank, the same as `%vault_prefix%` |
| `%vault_prefix%` | Any placeholder of PlaceholderAPI, with its expansion installed |
| `{sender}`, `{receiver}` | Who wrote and who receives. Only in `TellTag` |

The colour codes are the ones with `&`, such as `&a`.

## Mentions

When a line has the name of who reads it, that player sees the name as `@Name`, in gold. The mouse over it shows "O jogador ... marcou você!". On Bukkit, the player also hears a sound. There is nothing to set.
