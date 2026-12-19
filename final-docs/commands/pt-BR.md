---
title: FinalChat - Comandos e permissões
nav: Comandos e permissões
summary: Todos os comandos, a permissão de cada um e um exemplo para copiar.
keywords: [lista de comandos, permissão, finalchat.command, /g, /l, /ch, /ftell, /tell, /msg, /reply, /r, /chat ignore, /chat spy, /muteall, mutar, códigos de cor]
related: [config, installation]
icon: terminal
---
Os comandos de um canal, `/ftell`, `/reply`, `/channellock`, `/chat ignore` e `/chat spy` são só para jogadores.

| Comando | O que faz | Permissão |
|---|---|---|
| [/g e /l](#comandos-dos-canais) | Falam em um canal | A do canal, se ele tiver |
| [/channellock](#channellock) | Escolhe o seu canal | A do canal, se ele tiver |
| [/ftell](#ftell) | Manda uma mensagem privada | Nenhuma |
| [/reply](#reply) | Responde uma mensagem privada | Nenhuma |
| [/chat ignore](#chat-ignore) | Faz você deixar de ouvir um jogador | `finalchat.command.ignore`{copy} |
| [/chat spy](#chat-spy) | Mostra as conversas dos outros | `finalchat.command.spy`{copy} |
| [/chat reload](#chat-reload) | Lê o `config.yml` de novo | `finalchat.command.reload`{copy} |
| [/muteall](#muteall) | Silencia o chat inteiro | `finalchat.command.muteall`{copy} |

## Comandos dos canais

Falam em um canal sem sair do seu. Cada canal tem dois comandos, o nome e o `alias`: `/global` e `/g`, `/local` e `/l`.

```
/l Tem alguém aqui?
```

**Uso:** `/g [message]`

Sem mensagem, o canal passa a ser o seu, como no [/channellock](#channellock). Um canal com permissão só tem os comandos para quem a tem. O `alias` e a distância vêm do [canal](wiki:config#canais): o `/l` alcança 150 blocos.

## /channellock

Escolhe o canal para onde vão as suas linhas normais do chat. Atalhos: `/ch`, `/channel`, `/lock`.

```
/ch local
```

**Uso:** `/channellock <Channel>`

Escreva o nome do canal ou o `alias` dele. A resposta é "Canal [Local] definido como padrão!". Um canal cuja permissão você não tem responde "Canal ... não encontrado!".

Todos começam no `Global`. A escolha não é salva: depois de reiniciar, todos estão no `Global` de novo. O `/chat reload` a mantém, a não ser que o canal tenha saído do `config.yml`.

## /ftell

Manda uma mensagem privada para um jogador online. Atalhos: `/tell`, `/whisper`, `/msg`, `/m`, `/t`, `/w`, `/private`.

```
/ftell Steve Cadê você?
```

**Uso:** `/ftell <Player> <msg>`

Se o Steve ignora você, a resposta é "Steve está ignorando você." e a mensagem não vai. No Bukkit, um jogador que você não pode ver, como um em vanish, responde como offline.

Se o `/tell` ou o `/msg` responde no formato de outro plugin, aquele plugin pegou o nome. Use o `/ftell`.

## /reply

Responde ao último jogador que falou com você no privado, ou a quem você escreveu. Atalhos: `/r`, `/responder`.

```
/r Estou indo
```

**Uso:** `/reply <msg>`

Quando ninguém falou com você, ou esse jogador saiu, a resposta é "Você não tem ninguem para responder nesse momento!".

## /chat ignore

Faz você deixar de ouvir um jogador: as linhas dele no chat não chegam a você, e as mensagens privadas dele são recusadas. Rode de novo para voltar a ouvir.

```
/chat ignore Steve
```

**Uso:** `/chat ignore [player]`

Sem jogador, mostra quem você ignora. O jogador pode estar offline, se já entrou no servidor antes. A lista é salva, e fica depois de reiniciar.

Ninguém consegue usar até você [dar a permissão](wiki:installation#deixe-os-jogadores-ignorarem-outros). O FinalChat lê só a lista dele: quem foi ignorado com o `/ignore` do Essentials volta a ser ouvido.

## /chat spy

Mostra a você uma cópia das mensagens privadas, e das linhas em canais com distância, que não chegaram a você.

```
/chat spy on &c
```

**Uso:** `/chat spy [ON|OFF] [color]`

| Argumento | O que é | Padrão |
|---|---|---|
| `ON`, `OFF` | Liga e desliga. Sem ele, mostra se está ligado | - |
| `color` | A cor das cópias, como `&c` | `&7`, cinza |

O mouse em cima de uma cópia mostra quem a ouviu. Um canal sem distância, como o `Global`, não é copiado: você já o lê. O spy desliga quando você sai do servidor.

## /chat reload

Lê o `config.yml` de novo e refaz os comandos dos canais. O console também pode usar.

```
/chat reload
```

A resposta é "O plugin [FinalChat] foi recarregado com sucesso!". O `/chat` sozinho mostra a ajuda. O nome completo é `/finalchat`.

## /muteall

Silencia o chat inteiro: quem não tem `finalchat.chat.mute.bypass`{copy} não fala nos canais nem manda mensagem privada.

```
/muteall on
```

**Uso:** `/muteall <On|Off>`

Esses jogadores veem "Você está mutado!" quando tentam. Dê o bypass à equipe, para ela continuar falando. O `/muteall off` termina, e reiniciar também. O console pode usar.

Não há comando para mutar um jogador só.

## Códigos de cor

Todo jogador pode escrever códigos de cor, como `&a`, no chat e nas mensagens privadas. Nenhuma permissão desliga isso: a `finalchat.chat.color` não limita.
