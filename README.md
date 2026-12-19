**Status:** ✅ v1.0 Terminal version complete · 🚧 v2.0 Online version (Spring Boot + WebSocket) in progress

# Multiplayer Hangman 

A multiplayer hangman game for **2 to 6 players**, written in **Java 25**. Players take turns guessing letters, score points, and compete across several rounds, with a final ranking at the end.

> 🇧🇷 [Versão em português abaixo](#-versão-em-português)

## Features

- 2 to 6 players with automatic turn rotation
- One round per player: each player picks a secret word once, while the others try to guess it
- Guess a single letter or the whole word
- Scoring system and live ranking after every round
- Input validation, so the game never crashes on invalid input
- Duplicate names are handled automatically ("Levi", "Levi 2", ...)

## Rules and scoring

| Action | Points |
|---|---|
| Correct letter | +10 to the guesser |
| Completing the word with a letter | +30 bonus to the guesser (on top of the +10) |
| Guessing the whole word correctly | +20 to the guesser |
| The hangman is completed (6 mistakes) | +50 to the word chooser |

- A correct guess lets the same player keep playing; a wrong one passes the turn.
- Letters that were already tried are rejected.
- A wrong whole-word guess counts as a mistake.

## How to run

Requirements: **JDK 25**.

```bash
# Windows
mvnw.cmd compile
java -cp target\classes com.levi.forca.PartidaTerminal

# Linux / macOS
./mvnw compile
java -cp target/classes com.levi.forca.PartidaTerminal
```

## Project structure

| Class | Responsibility |
|---|---|
| `JogoForca` | A single word: letters, mistakes, win/lose |
| `Sala` | The room: players, owner, turns, rounds and scoring |
| `Jogador` | A player: id, name and points |
| `FaseSala` | The room phases (waiting, choosing word, playing, end of round, finished) |
| `PartidaTerminal` | The terminal interface |

The game logic (`Sala`, `JogoForca`, `Jogador`) has no dependency on the interface, so the same engine is reused by the online version.

## Roadmap

- [x] Game engine in pure Java
- [x] Complete terminal version
- [ ] **Online version** (Spring Boot + WebSocket/STOMP), in development on the [`online`](../../tree/online) branch
  - [x] REST API to create and look up rooms
  - [x] Join rooms in real time via WebSocket
  - [ ] Play the full game online
  - [ ] React interface

---

## 🇧🇷 Versão em português

Jogo da forca multiplayer para **2 a 6 jogadores**, feito em **Java 25**. Os jogadores se revezam chutando letras, ganham pontos e competem ao longo de várias rodadas, com ranking no final.

**Regras:** cada jogador escolhe a palavra secreta uma vez. Quem acerta uma letra continua jogando; quem erra passa a vez. Letra certa vale +10, completar a palavra com uma letra vale +30, chutar a palavra inteira certa vale +20, e se o boneco for enforcado (6 erros) quem escolheu a palavra ganha +50.

**Como rodar:** precisa do JDK 25. Use os comandos da seção "How to run" acima.

**Versão online:** em desenvolvimento na branch [`online`](../../tree/online), com Spring Boot e WebSocket.
