# Batalha Naval

**Integrantes:** Cristyan; Gabriel; Maria Luiza

Atividade prática com o intuito de aprender os conceitos básicos de Java e, além disso, mostrar de forma clara
o básico da interface gráfica (Java Swing) funcionando no código.

O objetivo da dinâmica é criar um jogo funcional de Batalha Naval. O tabuleiro é uma tabela 10x10 em que as
embarcações são distribuídas de forma aleatória pelo mapa. O objetivo do jogador é tentar adivinhar em quais
posições estão as embarcações inimigas e, ao mesmo tempo, o computador joga contra ele, também de forma
aleatória, tentando acertar as posições das embarcações do jogador.

## Como executar

Execute a classe `Main`. Para definir o número máximo de jogadas, passe o valor como argumento
(exemplo: `15`). Sem argumento, o padrão é 10 jogadas por jogador.

## Como jogar

Clique em uma posição do tabuleiro do computador. As posições começam escondidas: acerto aparece em vermelho
com a letra do navio e erro aparece como `~`. Ao fim das jogadas, vence quem acertou mais compartimentos.
