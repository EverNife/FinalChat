---
title: FinalChat - Installation
nav: Installation
summary: Put two jars on the server, set one permission, and restart.
keywords: [install, download, requirements, placeholderapi, factions, evernifefancychat, mute permission, dependency, jar]
related: [commands, config, troubleshooting]
---
## Install

1. Put PlaceholderAPI in `plugins/`, version **2.10.3 or older**. Without it no message is sent, and the newer ones do not have what this version uses.
2. Put `EverNifeFancyChat-1.0.2.jar` in `plugins/`.
3. Restart the server.

This version is from 2019. Try it on a test server of your Minecraft version before you use it for real. It needs Java 8 or newer, and does not need EverNifeCore.

## Close the mute command

> [!WARNING]
> In this version the permission of `/mute` works backwards. Who **does not** have it can mute anyone.

Before you open the server, in your permission plugin:

1. Give `fancychat.command.mute`{copy} to the group of all players. It blocks the command for them.
2. Set the same permission to `false` in the group of the staff who should mute. An operator needs this too.

With LuckPerms, for groups called `default` and `staff`:

```
/lp group default permission set fancychat.command.mute true
/lp group staff permission set fancychat.command.mute false
```

The staff will see "Você não tem permissão..." and the mute works anyway.

## Optional plugin

With the Factions that uses MassiveCore, the name of the faction can go in the chat. See [Placeholders](wiki:config#placeholders).

## The files it creates

They are in `plugins/EverNifeFancyChat/`.

| File | What it is |
|---|---|
| `config.yml` | The [channels and tags](wiki:config) |
| `DataStore.yml` | Who is muted, and until when |
