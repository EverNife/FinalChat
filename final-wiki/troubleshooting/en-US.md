---
title: FinalChat - Troubleshooting
nav: Troubleshooting
summary: Find what you see happening, and how to fix it.
keywords: [error, not working, chat does not work, FancyTag, globalChannelName, channel not found, muted, ignore, essentials, config.yml.bak, faq]
related: [installation, commands, config]
icon: help
---
## FinalChat does not start

EverNifeCore is missing, or it is version 2. Put [EverNifeCore 3](wiki:installation#install) in `plugins/` and restart.

## "Channel [...] lists a FancyTag named [...] that does not exist."

The `tag-builder` of a channel has a name that is not in `TagFormats`. Check the spelling, and take out the spaces after the commas. Then run `/chat reload`.

## "Settings.globalChannelName / Settings.defaultChannelName point to a channel that has no ChannelFormats block"

The name in `Settings` is not the name of a channel. Write the name of one of your `ChannelFormats`, such as `Global`, and run `/chat reload`.

## "config.yml could not be read (broken YAML)"

FinalChat started with the default settings. The console says where the copy of your file is, usually `config.yml.bak`. Fix the YAML there, copy it over `config.yml` and run `/chat reload`.

## "Channel ... not found!"

The name is wrong, or the player does not have the permission of that channel.

## "Não tem ninguém perto de você para receber essa mensagem..."

The message went to a channel with a distance, and nobody was near. Use `/g` to talk to everybody, or make the `distance` of the [channel](wiki:config#channels) bigger.

## "You are muted!"

`/muteall` is on. Run `/muteall off`, or give `finalchat.chat.mute.bypass` to who should talk anyway.

## A player does not read the staff channel

The permission was given while the player was online. The player has to join again, or you run `/chat reload`.

## A player I ignored with Essentials is in my chat again

FinalChat reads only its own list. Run `/chat ignore <player>`.

## Players cannot use /chat ignore

Nobody has the permission until you give it. See [how to give it](wiki:installation#let-the-players-ignore-others).

## A channel or tag that I deleted came back

The ready channels and tags come back when they are missing. [Hide the channel with a permission](wiki:config#the-ready-channels) instead.

## Clicking a name runs /info

It is the `run-command` of the tag `nickname`. Change it, or make it `''`. See [Tags](wiki:config#tags).
