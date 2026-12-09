---
title: FinalChat - Troubleshooting
nav: Troubleshooting
summary: Find what you see happening, and how to fix it.
keywords: [error, not working, chat does not work, EZPlaceholderHook, NoClassDefFoundError, message not sent, anyone can mute, faq]
related: [installation, commands, config]
---
## No message is sent, and the console shows EZPlaceholderHook

PlaceholderAPI is missing, or it is too new. Put version 2.10.3 or older in `plugins/` and restart.

## Any player can mute the others

The permission of `/mute` works backwards in this version. [Close the command](wiki:installation#close-the-mute-command).

## /mute does nothing for the staff

It is the same cause. Who has `fancychat.command.mute`, and every operator has it, gets no answer. Set it to `false` for the staff.

## "Jogador ... não encontrado."

With `/mute`, the player never joined, or is online for the first time. It works after the player leaves and joins again. With `/tell`, the player is not online.

## A message with quotes does not appear

In this version, a message with `"` is not delivered. Ask the players to use `'`.

## "Não tem ninguem perto de você para receber essa mensagem..."

The message went to a channel with a distance, and nobody was near. Use `/g` to talk to everybody, or make the `distance` of the [channel](wiki:config#channels) bigger.

## "I was building the channels and fount out that there is no ... FancyTag."

The `tag-builder` of a channel has a name that is not in `TagFormats`. Check the spelling, and take out the spaces after the commas.

## A player does not read the staff channel

The permission was given while the player was online. The player has to leave and join again.

## Clicking a tag does nothing

This version shows the hover text, but does not run the `run-command` of the tag.

## The time in the mute message looks wrong

It shows how long ago the mute started, not how much is left. The mute ends at the right time.
