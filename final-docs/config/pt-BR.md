---
title: FinalChat - Canais e tags
nav: Canais e tags
summary: Crie canais, e escolha a cor, o prefixo, o texto no hover e o clique de cada linha.
keywords: [config.yml, ChannelFormats, TagFormats, TellTag, Settings, canal, canal da equipe, chat local, distância, prefixo, formato, hover, clique, placeholder, placeholderCondition, menção]
related: [commands, troubleshooting]
icon: gear
---
O arquivo é `plugins/FinalChat/config.yml`. Depois de mudar, rode `/chat reload`{copy}.

## Canais

Crie um canal com um comando, uma distância e uma permissão. Este é só da equipe, e o comando é `/s`:

```yaml
ChannelFormats:
  Staff:
    alias: s
    distance: -1
    tag-builder: ch-staff,nickname,global-premes
    permission: meuservidor.chat.equipe
```

| Configuração | O que é | Se faltar |
|---|---|---|
| `alias` | O comando curto do canal. O nome também é um comando | A primeira letra do nome |
| `distance` | A quantos blocos uma linha é ouvida, no mesmo mundo. `-1` é o servidor inteiro | `-1` |
| `tag-builder` | As [tags](#tags) da linha, em ordem, com vírgulas e **sem espaços** | Uma linha vazia |
| `permission` | Quem lê o canal e usa os comandos dele. Você escolhe o nome | Todos |

Um jogador que ganha a permissão estando online passa a ler depois de entrar de novo, ou depois do `/chat reload`.

## Os canais prontos

O arquivo vem com o `Global` (`/g`, o servidor inteiro) e o `Local` (`/l`, 150 blocos). Todos começam no canal escrito em `Settings.globalChannelName`, o `Global` por padrão.

Um canal ou uma tag pronta que você apaga volta na próxima inicialização ou no `/chat reload`. Para desligar o `Local`, dê a ele uma permissão que você não dá a ninguém:

```yaml
ChannelFormats:
  Local:
    permission: meuservidor.chat.local
```

## Tags

Cada pedaço da linha é uma tag. O `{msg}` é onde a mensagem entra: sem uma tag que o tenha, a linha sai sem a mensagem.

```yaml
TagFormats:
  ch-staff:
    format: '&7[&cS&7]'
    hover-messages:
      - '&3Só a equipe lê isto'
    run-command: /ch staff
```

| Configuração | O que é |
|---|---|
| `format` | O texto, com códigos de cor e [placeholders](#placeholders) |
| `hover-messages` | As linhas que aparecem com o mouse em cima |
| `run-command` | Um comando que o jogador roda com um clique |
| `suggest-command` | Um texto que o clique põe na caixa do chat |

### As tags prontas
As tags prontas são `ch-global`, `ch-local`, `nickname`, `global-premes` e `local-premes`. Um clique no `[G]` ou no `[L]` escolhe aquele canal. Um clique num nome roda `/info <nome>`: se o seu servidor não tem `/info`, mude o `run-command` do `nickname`, ou deixe `''`.

## Mostrar uma tag só para alguns

Uma tag pode aparecer só para quem tem uma permissão, ou só quando dois valores são iguais.

```yaml
TagFormats:
  vip:
    format: '&6[VIP] '
    permission: meuservidor.vip
  nether:
    format: '&c[Nether] '
    placeholderCondition: '%player_world%|world_nether'
```

| Configuração | A tag aparece quando |
|---|---|
| `permission` | Quem escreve tem essa permissão |
| `placeholderCondition` | Os dois lados do `\|` são iguais depois dos placeholders, sem ligar para maiúsculas |

Ponha a tag no `tag-builder` de um canal. O exemplo do `nether` precisa do PlaceholderAPI com a expansão `player`.

## Mensagem privada

Mude a aparência do `/ftell` e do `/reply` para quem manda e para quem recebe.

```yaml
TellTag:
  sender-format: ' {sender} &b-> &r{receiver}&r > &f'
  receiver-format: ' {sender} &c-> &r{receiver}&r > &f'
  hover-messages:
    - '&3Isto é uma mensagem privada'
  suggest-command: '/reply '
```

`{sender}` é quem escreveu, e `{receiver}` é quem recebe. A mensagem vem depois desse texto. Os dois formatos acima são o padrão. O `suggest-command` vem vazio: com o exemplo, um clique põe `/reply ` na caixa do chat. Uma `/` é posta se faltar.

## Placeholders

Use em `format`, em `hover-messages` e nos comandos do clique:

| Placeholder | O que mostra |
|---|---|
| `{player}` | O nome de quem escreveu. Também `{playername}` |
| `{msg}` | A mensagem. Só no `format` de uma tag |
| `{player-prefix}` | O prefixo do cargo, o mesmo que `%vault_prefix%` |
| `%vault_prefix%` | Qualquer placeholder do PlaceholderAPI, com a expansão dele instalada |
| `{sender}`, `{receiver}` | Quem escreveu e quem recebe. Só no `TellTag` |

Os códigos de cor são os com `&`, como `&a`.

## Menções

Quando uma linha tem o nome de quem a lê, esse jogador vê o nome como `@Nome`, em dourado. O mouse em cima mostra "O jogador ... marcou você!". No Bukkit, o jogador também ouve um som. Não há nada para configurar.
