---
title: FinalChat - Channels and tags
nav: Channels and tags
summary: Create channels, and choose the color, the prefix and the hover text of every line.
keywords: [config.yml, ChannelFormats, TagFormats, TellTag, channel, staff channel, local chat, distance, prefix, format, hover, placeholder, faction]
related: [commands, troubleshooting]
---
The file is `plugins/EverNifeFancyChat/config.yml`. After you change it, run `/chat reload`{copy}.

## Channels

Create a channel with a shortcut, a distance and a permission. This one is only for the staff, and the command is `/s`:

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
| `alias` | The command of the channel, in lower case | The first letter of the name |
| `distance` | How many blocks away a message is heard, in the same world. `-1` is the whole server | `-1` |
| `tag-builder` | The [tags](#tags) of the line, in order, with commas and **without spaces** | An empty line |
| `permission` | Who reads the channel. You choose the name | Everybody |

The file comes with `Global` (`g`, `-1`) and `Local` (`l`, `150`). Keep `Global`: everybody starts in it.

Who does not have the permission does not read the channel, but can still send to it with the shortcut. A player who gets the permission while online starts to read after joining again.

## Tags

Each piece of the line is a tag. `{msg}` is where the message goes: without a tag that has it, the line comes out empty.

```yaml
TagFormats:
  ch-staff:
    format: '&7[&cS&7]'
    hover-messages:
      - '&3Only the staff reads this'
  nickname:
    format: '%vault_prefix%{player}'
    hover-messages:
      - '&7Player: &f{player}'
```

| Setting | What it is |
|---|---|
| `format` | The text, with color codes and [placeholders](#placeholders) |
| `hover-messages` | The lines that appear when the mouse is over it |

The tags that come ready are `ch-global`, `ch-local`, `nickname`, `global-premes`, `local-premes` and `factions-prefix`. The `run-command` and `suggest-command` lines do nothing in this version: a click on a tag does not run a command.

## Private messages

Change how `/tell` looks to who sends and to who receives.

```yaml
TellTag:
  sender-format: ' {sender} &b-> &r{receiver}&r > &f'
  receiver-format: ' {sender} &c-> &r{receiver}&r > &f'
  hover-messages:
    - '&3This is a private message'
```

`{sender}` is who wrote, and `{receiver}` is who receives. The message goes after this text. The two formats above are the default.

## Placeholders

Use them in `format` and in `hover-messages`:

| Placeholder | What it shows |
|---|---|
| `{player}` | The name of who wrote. Also `{playername}` |
| `{msg}` | The message. Only in the `format` of a tag |
| `%vault_prefix%` | Any placeholder of PlaceholderAPI, with its expansion installed |
| `{faction-name}` | The name of the faction |
| `{faction-motd}`, `{faction-description}` | The message of the day and the description |
| `{faction-kills}`, `{faction-deaths}`, `{faction-kdr}` | Kills, deaths and the rate between them |
| `{faction-lifetime}` | The age of the faction, in days |

The ones of factions need the Factions that uses MassiveCore. To show the name, add `factions-prefix` to the `tag-builder` of the channel.
