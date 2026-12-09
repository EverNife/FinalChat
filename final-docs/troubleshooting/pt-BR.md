---
title: FinalChat - Solução de problemas
nav: Solução de problemas
summary: Ache o que está acontecendo, e como resolver.
keywords: [erro, não funciona, chat não funciona, EZPlaceholderHook, NoClassDefFoundError, mensagem não sai, qualquer um muta, perguntas]
related: [installation, commands, config]
---
## Nenhuma mensagem sai, e o console mostra EZPlaceholderHook

Falta o PlaceholderAPI, ou ele é novo demais. Coloque a versão 2.10.3 ou mais velha em `plugins/` e reinicie.

## Qualquer jogador consegue mutar os outros

A permissão do `/mute` funciona ao contrário nesta versão. [Feche o comando](wiki:installation#feche-o-comando-de-mutar).

## O /mute não faz nada para a equipe

É a mesma causa. Quem tem `fancychat.command.mute`, e todo operador tem, fica sem resposta. Ponha em `false` para a equipe.

## "Jogador ... não encontrado."

Com o `/mute`, o jogador nunca entrou, ou está online pela primeira vez. Funciona depois que ele sai e entra de novo. Com o `/tell`, o jogador não está online.

## Uma mensagem com aspas não aparece

Nesta versão, uma mensagem com `"` não é entregue. Peça aos jogadores que usem `'`.

## "Não tem ninguem perto de você para receber essa mensagem..."

A mensagem foi para um canal com distância, e não havia ninguém perto. Use `/g` para falar com todos, ou aumente a `distance` do [canal](wiki:config#canais).

## "I was building the channels and fount out that there is no ... FancyTag."

O `tag-builder` de um canal tem um nome que não está em `TagFormats`. Confira como ele se escreve, e tire os espaços depois das vírgulas.

## Um jogador não lê o canal da equipe

A permissão foi dada com o jogador online. Ele tem de sair e entrar de novo.

## Clicar numa tag não faz nada

Esta versão mostra o texto no hover, mas não roda o `run-command` da tag.

## O tempo na mensagem de mute parece errado

Ela mostra há quanto tempo o mute começou, e não quanto falta. O mute acaba na hora certa.
