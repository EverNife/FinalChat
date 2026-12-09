---
title: FinalChat - Instalação
nav: Instalação
summary: Coloque dois jars no servidor, acerte uma permissão e reinicie.
keywords: [instalar, baixar, requisitos, placeholderapi, factions, evernifefancychat, permissão de mute, dependência, jar]
related: [commands, config, troubleshooting]
---
## Instalar

1. Coloque o PlaceholderAPI em `plugins/`, na versão **2.10.3 ou mais velha**. Sem ele nenhuma mensagem é enviada, e os mais novos não têm o que esta versão usa.
2. Coloque o `EverNifeFancyChat-1.0.2.jar` em `plugins/`.
3. Reinicie o servidor.

Esta versão é de 2019. Teste num servidor de teste da sua versão do Minecraft antes de usar para valer. Precisa de Java 8 ou mais novo, e não precisa do EverNifeCore.

## Feche o comando de mutar

> [!WARNING]
> Nesta versão a permissão do `/mute` funciona ao contrário. Quem **não** a tem pode mutar qualquer um.

Antes de abrir o servidor, no seu plugin de permissões:

1. Dê `fancychat.command.mute`{copy} ao grupo de todos os jogadores. Isso bloqueia o comando para eles.
2. Ponha a mesma permissão em `false` no grupo da equipe que deve mutar. Um operador também precisa disso.

Com o LuckPerms, para grupos chamados `default` e `staff`:

```
/lp group default permission set fancychat.command.mute true
/lp group staff permission set fancychat.command.mute false
```

A equipe vai ver "Você não tem permissão..." e o mute funciona mesmo assim.

## Plugin opcional

Com o Factions que usa o MassiveCore, o nome da facção pode ir no chat. Veja [Placeholders](wiki:config#placeholders).

## Os arquivos que ele cria

Eles ficam em `plugins/EverNifeFancyChat/`.

| Arquivo | O que é |
|---|---|
| `config.yml` | Os [canais e as tags](wiki:config) |
| `DataStore.yml` | Quem está mutado, e até quando |
