---
title: FinalChat - Canais e tags
nav: Canais e tags
summary: Crie canais, e escolha a cor, o prefixo e o texto no hover de cada linha.
keywords: [config.yml, ChannelFormats, TagFormats, TellTag, canal, canal da equipe, chat local, distância, prefixo, formato, hover, placeholder, facção]
related: [commands, troubleshooting]
---
O arquivo é `plugins/EverNifeFancyChat/config.yml`. Depois de mudar, rode `/chat reload`{copy}.

## Canais

Crie um canal com um atalho, uma distância e uma permissão. Este é só para a equipe, e o comando é `/s`:

```yaml
ChannelFormats:
  Staff:
    alias: s
    distance: -1
    tag-builder: ch-staff,nickname,global-premes
    permission: myserver.chat.staff
```

| Opção | O que é | Se faltar |
|---|---|---|
| `alias` | O comando do canal, em minúsculas | A primeira letra do nome |
| `distance` | A quantos blocos a mensagem é ouvida, no mesmo mundo. `-1` é o servidor inteiro | `-1` |
| `tag-builder` | As [tags](#tags) da linha, em ordem, com vírgulas e **sem espaços** | Uma linha vazia |
| `permission` | Quem lê o canal. Você escolhe o nome | Todos |

O arquivo vem com `Global` (`g`, `-1`) e `Local` (`l`, `150`). Mantenha o `Global`: todo mundo começa nele.

Quem não tem a permissão não lê o canal, mas ainda pode enviar para ele com o atalho. O jogador que ganha a permissão online só começa a ler depois de entrar de novo.

## Tags

Cada pedaço da linha é uma tag. `{msg}` é onde a mensagem entra: sem uma tag que a tenha, a linha sai vazia.

```yaml
TagFormats:
  ch-staff:
    format: '&7[&cS&7]'
    hover-messages:
      - '&3Só a equipe lê isto'
  nickname:
    format: '%vault_prefix%{player}'
    hover-messages:
      - '&7Jogador: &f{player}'
```

| Opção | O que é |
|---|---|
| `format` | O texto, com códigos de cor e [placeholders](#placeholders) |
| `hover-messages` | As linhas que aparecem quando o mouse está em cima |

As tags que já vêm são `ch-global`, `ch-local`, `nickname`, `global-premes`, `local-premes` e `factions-prefix`. As linhas `run-command` e `suggest-command` não fazem nada nesta versão: um clique na tag não roda comando.

## Mensagens privadas

Mude como o `/tell` aparece para quem envia e para quem recebe.

```yaml
TellTag:
  sender-format: ' {sender} &b-> &r{receiver}&r > &f'
  receiver-format: ' {sender} &c-> &r{receiver}&r > &f'
  hover-messages:
    - '&3Isto é uma mensagem privada'
```

`{sender}` é quem escreveu, e `{receiver}` é quem recebe. A mensagem vem depois desse texto. Os dois formatos acima são o padrão.

## Placeholders

Use em `format` e em `hover-messages`:

| Placeholder | O que mostra |
|---|---|
| `{player}` | O nome de quem escreveu. Também `{playername}` |
| `{msg}` | A mensagem. Só no `format` de uma tag |
| `%vault_prefix%` | Qualquer placeholder do PlaceholderAPI, com a expansão dele instalada |
| `{faction-name}` | O nome da facção |
| `{faction-motd}`, `{faction-description}` | A mensagem do dia e a descrição |
| `{faction-kills}`, `{faction-deaths}`, `{faction-kdr}` | Kills, mortes e a razão entre elas |
| `{faction-lifetime}` | A idade da facção, em dias |

Os de facção precisam do Factions que usa o MassiveCore. Para mostrar o nome, acrescente `factions-prefix` ao `tag-builder` do canal.
