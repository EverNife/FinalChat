---
title: FinalChat - Instalação
nav: Instalação
summary: Coloque dois jars no servidor e reinicie. Vindo da 1.0.2, traga também o seu config.yml.
keywords: [instalar, baixar, requisitos, evernifecore, placeholderapi, evernifefancychat, atualizar, 1.0.2, dependência, jar]
related: [commands, config, hytale, troubleshooting]
icon: download
---
## Instalar

1. Coloque o [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) em `plugins/`.
2. Coloque o `FinalChat-2.0.1-Minecraft.jar` em `plugins/`. Ele está na [página de releases](https://github.com/EverNife/FinalChat/releases).
3. Reinicie o servidor.

Ele roda no Bukkit, no Spigot e nos servidores feitos a partir deles, como o Paper, com Java 8 ou mais novo. Roda no Minecraft da 1.7.10 até a versão mais nova. Para o Hytale, veja [Hytale](wiki:hytale).

> [!WARNING]
> O FinalChat não inicia sem o EverNifeCore, e o EverNifeCore 2 não funciona com esta versão. Use uma que comece com 3.

## Deixe os jogadores ignorarem outros

O `/chat ignore` precisa de uma permissão que você dá. Dê ao grupo de todos os jogadores. Com o LuckPerms:

```
/lp group default permission set finalchat.command.ignore true
```

## PlaceholderAPI, se você quiser

Com o PlaceholderAPI, os placeholders dele funcionam nas [tags](wiki:config#placeholders), como o prefixo do cargo. Sem ele, o FinalChat funciona igual, e esses placeholders ficam como texto.

## Atualizar a partir da 1.0.2

A versão 1.0.2 se chamava EverNifeFancyChat. O nome do plugin mudou, e a pasta dele também.

1. Desligue o servidor.
2. Apague o `EverNifeFancyChat-1.0.2.jar` de `plugins/`.
3. Coloque o EverNifeCore 3 e o `FinalChat-2.0.1-Minecraft.jar` em `plugins/`.
4. Crie a pasta `plugins/FinalChat/` e copie para ela o `config.yml` de `plugins/EverNifeFancyChat/`.
5. Ligue o servidor.

Os seus canais, tags e o formato da mensagem privada são lidos como eram. Depois leia [o que muda](#o-que-muda-depois-da-atualizacao).

## O que muda depois da atualização

- O `DataStore.yml` não é lido. Os mutes dele se perdem, e o `/mute` não existe mais: o [/muteall](wiki:commands#muteall) silencia o chat inteiro.
- O `{faction-name}` e os outros `{faction-...}` ficam como texto. Tire o `factions-prefix` do `tag-builder` dos seus canais.
- As mensagens vêm no idioma do EverNifeCore, inglês se você não mudou. Para português, rode `/eclocale set FinalChat PT_BR`{copy}.
- Quando tudo funcionar, você pode apagar `plugins/EverNifeFancyChat/`. O FinalChat não lê essa pasta.

### As permissões
As permissões começam com `finalchat.`:

| 1.0.2 | 2.0.1 |
|---|---|
| `fancychat.command.reload` | `finalchat.command.reload` |
| `fancychat.command.spy` | `finalchat.command.spy` |
| `fancychat.chat.globalByppas` | `finalchat.chat.mute.bypass` |
| `fancychat.command.mute` | Nenhuma: o comando não existe mais |
| `fancychat.chat.color` | Nenhuma: veja os [códigos de cor](wiki:commands#codigos-de-cor) |

## Os arquivos que ele cria

Ficam em `plugins/FinalChat/`.

| Arquivo | O que é |
|---|---|
| `config.yml` | Os [canais e tags](wiki:config) |
| `localization/` | As mensagens, em inglês e em português do Brasil |

As listas de ignorados são salvas pelo EverNifeCore, junto com os dados de cada jogador. Para mudar o idioma, veja [Idiomas](wiki:evernifecore/language). O comando é `/eclocale`, e a permissão dele é `evernifecore.command.fclocale`.
