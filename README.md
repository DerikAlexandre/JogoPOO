# Dungeon Pac

> Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)**

Dungeon Pac é um jogo inspirado no clássico **Pac-Man**, mas com uma **pegada RPG**: múltiplas classes jogáveis, inimigos com comportamentos diferentes, fases progressivas e coleta de tesouros. Tudo isso desenvolvido em **Java**.

---

## Destaques do Projeto

* 🧠 **Programação Orientada a Objetos aplicada** (herança, polimorfismo, encapsulamento)
* 🧙 **4 personagens jogáveis**, cada um com atributos únicos
* 👾 **Vários tipos de inimigos**, cada um com IA própria
* 🗺️ **3 fases diferentes**, com mapas e temas exclusivos
* 💎 **Sistema de tesouros e pontuação**
* 🎨 **Interface gráfica feita com Java Swing**
* ⌨️ **Controles simples e intuitivos pelo teclado**

---

## Personagens Jogáveis

Cada personagem herda da classe base `Personagem`, mas possui características próprias:

### Soldado

* Velocidade: Normal
* Vida: 100
* Vidas: 2
* Estilo equilibrado, ideal para iniciantes

### Guerreiro

* Velocidade: Lenta
* Vida: 150
* Vidas: 3
* Alta resistência, ideal para enfrentar mapas mais difíceis

### Ninja

* Velocidade: Rápida
* Vida: 70
* Vidas: 1
* Gameplay ágil e desafiador

### Elfa

* Velocidade: Rápida
* Vida: 80
* Vidas: 1
* Possui habilidade especial de **Dash (SPACE)**

---

## Inimigos

O jogo conta com vários tipos de monstros, cada um com comportamento próprio:

* 🔵 **Monstro Azul** — Movimento padrão
* 🟣 **Monstro Roxo** — Persegue o jogador
* 🤖 **Monstro Robô** — Movimento previsível
* 🟢 **Monstro Verde** — Movimentação agressiva
* 👻 **Espectro** — Movimento especial
* 🛡️ **Sentinela** — Detecta o jogador
* 🌪️ **Furacão** — Movimento caótico
* 🌀 **Teleporte** — Se move de forma inesperada

---

## Fases do Jogo

### Fase 1 — Mapa Clássico

* Estilo Pac-Man tradicional
* Tesouros: Ouro, Diamante, Dinheiro, Troféu, Baú, Colar

### Fase 2 — Masmorra

* Tema mais escuro
* Tesouros mágicos: Poção, Pergaminho, Cristal, Chave, Grimório, Espada

### Fase 3 — Desafio Final

* Combinação de todos os inimigos
* Maior dificuldade

Para avançar de fase, o jogador deve **coletar todos os 6 tesouros** do mapa.

---

## Controles

* ⬆️⬇️⬅️➡️ — Movimentar personagem
* 🔢 **1 / 2 / 3 / 4** — Selecionar personagem no menu
* ␣ **SPACE** — Dash (apenas Elfa)

---

## Estrutura do Projeto

```
📁 src
 ┣ 📜 PacMan.java        # Loop principal do jogo
 ┣ 📜 Personagem.java   # Classe base dos personagens
 ┣ 📜 Soldado.java
 ┣ 📜 Guerreiro.java
 ┣ 📜 Ninja.java
 ┣ 📜 Elfa.java
 ┣ 📜 Inimigo.java      # Classe base dos monstros
 ┣ 📜 Monstro*.java     # Tipos de inimigos
 ┣ 📜 Block.java        # Paredes e tesouros
 ┗ 📁 Imagens           # Sprites do jogo
```

---

## Tecnologias Utilizadas

* **Java**
* **Java Swing (Graphics2D, JPanel, Timer)**
* **POO (Herança, Polimorfismo, Interfaces)**

---

## Objetivo Educacional

Este projeto foi criado com o objetivo de **aplicar conceitos de Programação Orientada a Objetos de forma prática**, transformando teoria em um jogo funcional, organizado e extensível.

---

## Como Executar

1. Clone o repositório
2. Abra o projeto em uma IDE Java (IntelliJ, Eclipse, NetBeans)
3. Certifique-se de que a pasta `Imagens` está corretamente configurada
4. Execute a classe `APP`

---

## Considerações Finais

💡 *Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos (POO)* 🎮


## 👨‍💻 Desenvolvedores

| Nome |
|------|
| **ALINE SÉRIO** |
| **DERIK ALEXANDRE** |
| **MARIA EUGÊNIA** |
| **EDUARDO MEDEIROS** | 
| **VINICUIS SOUZA** |
---

