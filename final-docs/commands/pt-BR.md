---
title: FinalChat - Comandos e permissões
nav: Comandos e permissões
summary: Todos os comandos, a permissão de cada um e um exemplo para copiar.
keywords: [lista de comandos, nó de permissão, fancychat.command, /g, /l, /ch, /tell, /msg, /r, /mute, /tempmute, /chat spy, responder, mutar, cor]
related: [config, installation]
---
As respostas destes comandos são em português em todo servidor.

| Comando | O que faz | Permissão |
|---|---|---|
| [/g e /l](#g-e-l) | Fala num canal | Nenhuma |
| [/channellock](#channellock) | Mantém você num canal | A do canal, se ele tiver uma |
| [/tell](#tell) | Envia uma mensagem privada | Nenhuma |
| [/mute](#mute) | Impede um jogador de falar | Ao contrário: veja [o comando](#mute) |
| [/chat](#chat) | Mostra a ajuda | Nenhuma |
| [/chat spy](#chat) | Mostra as mensagens dos outros | `fancychat.command.spy`{copy} |
| [/chat reload](#chat) | Lê as opções de novo | `fancychat.command.reload`{copy} |

## /g e /l

Fala num canal sem sair do seu. `/g` é o global, e `/l` é o local, até 150 blocos de distância.

```
/l Tem alguém aqui?
```

**Uso:** `/g [message]`

Sem mensagem, você fica naquele canal. Cada canal do seu `config.yml` tem o próprio comando, o `alias` do [canal](wiki:config#canais). O nome inteiro é `/inchannel`, mas só os atalhos funcionam.

## /channellock

Escolhe o canal para onde vão as suas mensagens normais. Atalhos: `/ch`, `/channel`, `/lock`.

```
/ch local
```

**Uso:** `/channellock <channel>`

Escreva o nome do canal ou o atalho dele. Todo mundo começa no `Global`.

## /tell

Envia uma mensagem privada a um jogador online. Atalhos: `/msg`, `/t`, `/w`, `/r`, `/private`.

```
/tell Steve Cadê você?
```

**Uso:** `/tell [Player] <message>`

Depois da primeira mensagem, o nome é opcional: `/r Estou indo` vai para a última pessoa com quem você falou. Se a primeira palavra é o nome de um jogador online, a mensagem vai para ele.

## /mute

Impede um jogador de falar nos canais e nas mensagens privadas. Atalhos: `/tempmute`, `/chatmute`, `/silence`.

```
/mute Steve 30m
```

**Uso:** `/mute <Player> <time>`

| Tempo | Quer dizer |
|---|---|
| `30s`, `5m`, `3h` | Segundos, minutos, horas |
| `1d`, `1w`, `1mo` | Dias, semanas, meses de 30 dias |

Qualquer outra letra, como em `1x`, muta para sempre. Não há comando para tirar: use `/mute Steve 1s`.

> [!WARNING]
> Quem tem a permissão `fancychat.command.mute` **não** pode usar este comando, e quem não tem pode. [Acerte assim](wiki:installation#feche-o-comando-de-mutar). O console não pode usá-lo.

## /chat

Mostra a ajuda e tem os comandos da equipe. Atalhos: `/fancychat`, `/fchat`.

```
/chat spy
```

**Uso:** `/chat <help|spy|reload|ignore|ignorelist>`

| Subcomando | O que faz |
|---|---|
| `help` | Lista os comandos |
| `spy` | Liga e desliga uma cópia das mensagens privadas, e dos canais com distância |
| `reload` | Lê o `config.yml` de novo |
| `ignore`, `ignorelist` | Não estão prontos nesta versão: só respondem isso |

Depois do `reload`, todo mundo volta para o canal `Global`.

## Permissões do chat

Deixe um grupo escrever com códigos de cor, como `&a`:

| Permissão | O que libera |
|---|---|
| `fancychat.chat.color`{copy} | Cores nos canais |
| `fancychat.color`{copy} | Cores nas mensagens privadas |
| `fancychat.chat.spy`{copy} | Mostra a linha do `spy` na ajuda. Não libera o comando |

`fancychat.chat.globalByppas` também existe, mas não tem uso nesta versão.
