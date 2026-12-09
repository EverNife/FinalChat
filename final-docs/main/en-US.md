---
summary: "Chat with channels: global, local by distance and your own, with clickable tags, private messages and ignore lists."
---
FinalChat splits the chat of your server into channels. A player talks to everybody with `/g` and to who is near with `/l`, and you create as many channels as you want. For Bukkit, Spigot and Paper, and for Hytale.

## Channels with your rules

Each channel has a command, a distance and, if you want, a permission. A staff channel or a VIP one takes five lines in the file. See [Channels](wiki:config#channels).

## Every line as you want

The line is built from tags: the channel, the prefix, the name, the message. Each tag has its colour, a text that appears when the mouse is over it, and a command that runs on a click. With PlaceholderAPI, any placeholder goes in.

## Private messages and ignore lists

`/ftell` sends a private message, and `/reply` answers without the name. With `/chat ignore`, a player stops hearing someone in the chat and in private.

## Tools for the staff

`/chat spy` shows the private messages and the local chat of others. `/muteall` silences the whole chat at once.

## Before you install

FinalChat needs EverNifeCore 3. See [Installation](wiki:installation), and [Hytale](wiki:hytale) for what works there.

Every command, permission and setting is in the [documentation](wiki:home).
