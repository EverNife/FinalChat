---
title: FinalChat - Hytale
nav: Hytale
summary: No Hytale, o FinalChat cuida das mensagens privadas e dos comandos dos canais, e deixa o chat normal como está.
keywords: [hytale, mods, instalar no hytale, FinalChat-Hytale, mensagem privada, comando de canal, diferença]
related: [installation, commands, config]
icon: cube
---
## Instalar no Hytale

1. Coloque o jar de Hytale do [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) em `mods/`.
2. Coloque o `FinalChat-2.0.1-Hytale.jar` em `mods/`. Ele está na [página de releases](https://github.com/EverNife/FinalChat/releases).
3. Reinicie o servidor.

Os arquivos ficam em `mods/EverNife_FinalChat/`, o mesmo `config.yml` e a mesma `localization/` do Bukkit.

## O que funciona

- Os [comandos dos canais](wiki:commands#comandos-dos-canais), com a mensagem: `/g Olá`{copy} monta a linha com as tags do canal.
- O [/ftell](wiki:commands#ftell) e o [/reply](wiki:commands#reply), com o formato do `TellTag`.
- O [/chat ignore](wiki:commands#chat-ignore), o [/chat spy](wiki:commands#chat-spy), o [/chat reload](wiki:commands#chat-reload) e o [/muteall](wiki:commands#muteall).

Com o PlaceholderAPI para Hytale, os placeholders dele também funcionam nas tags.

## O que é diferente

O FinalChat não mexe no chat normal do Hytale. Uma linha escrita sem comando fica no formato do jogo e vai para todos. Por isso:

- O `/channellock`, ou um comando de canal sem mensagem, escolhe um canal, mas o chat normal não o usa.
- O `/muteall` e o `/chat ignore` valem para os comandos dos canais e as mensagens privadas, não para o chat normal.
- A menção não tem som, e não há conferência de jogadores em vanish.
