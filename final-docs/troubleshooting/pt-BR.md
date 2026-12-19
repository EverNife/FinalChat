---
title: FinalChat - Solução de problemas
nav: Solução de problemas
summary: Ache o que está acontecendo, e como resolver.
keywords: [erro, não funciona, chat não funciona, FancyTag, globalChannelName, canal não encontrado, mutado, ignorar, essentials, config.yml.bak, perguntas]
related: [installation, commands, config]
icon: help
---
## O FinalChat não inicia

Falta o EverNifeCore, ou ele é a versão 2. Coloque o [EverNifeCore 3](wiki:installation#instalar) em `plugins/` e reinicie.

## "Channel [...] lists a FancyTag named [...] that does not exist."

O `tag-builder` de um canal tem um nome que não está em `TagFormats`. Confira a grafia, e tire os espaços depois das vírgulas. Depois rode `/chat reload`.

## "Settings.globalChannelName / Settings.defaultChannelName point to a channel that has no ChannelFormats block"

O nome em `Settings` não é o nome de um canal. Escreva o nome de um dos seus `ChannelFormats`, como `Global`, e rode `/chat reload`.

## "config.yml could not be read (broken YAML)"

O FinalChat iniciou com as configurações padrão. O console diz onde está a cópia do seu arquivo, em geral `config.yml.bak`. Corrija o YAML nela, copie por cima do `config.yml` e rode `/chat reload`.

## "Canal ... não encontrado!"

O nome está errado, ou o jogador não tem a permissão daquele canal.

## "Não tem ninguém perto de você para receber essa mensagem..."

A mensagem foi para um canal com distância, e não havia ninguém perto. Use `/g` para falar com todos, ou aumente a `distance` do [canal](wiki:config#canais).

## "Você está mutado!"

O `/muteall` está ligado. Rode `/muteall off`, ou dê `finalchat.chat.mute.bypass` a quem deve falar mesmo assim.

## Um jogador não lê o canal da equipe

A permissão foi dada com o jogador online. Ele precisa entrar de novo, ou você roda `/chat reload`.

## Um jogador que ignorei pelo Essentials voltou ao meu chat

O FinalChat lê só a lista dele. Rode `/chat ignore <jogador>`.

## Os jogadores não conseguem usar o /chat ignore

Ninguém tem a permissão até você dar. Veja [como dar](wiki:installation#deixe-os-jogadores-ignorarem-outros).

## Um canal ou tag que apaguei voltou

Os canais e tags prontos voltam quando faltam. [Esconda o canal com uma permissão](wiki:config#os-canais-prontos) no lugar.

## Clicar num nome roda /info

É o `run-command` da tag `nickname`. Mude, ou deixe `''`. Veja [Tags](wiki:config#tags).
