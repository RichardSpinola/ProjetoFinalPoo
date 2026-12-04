# Controle de Estoque – Trabalho Prático de POO

Sistema em Java que controla o estoque de uma loja de roupas e acessórios.
Trabalho da disciplina de Programação Orientada a Objetos (ADS – UCSAL), Prof.ª Christianne Orrico Dalforno.

## Como funciona

O sistema tem 5 produtos. A cada venda, o estoque é atualizado e, se ficar abaixo do mínimo, é reposto até o máximo.

| Classe | O que faz |
| --- | --- |
| `Peca` | Classe abstrata com descrição, quantidade, estoque mínimo e máximo, e a reposição de estoque |
| `Acessorio` | A venda pede a quantidade vendida |
| `RoupaTamanhoUnico` | Cada venda tira 1 unidade |
| `RoupaPMG` | A venda pede o tamanho (P, M ou G) e tira 1 unidade daquele tamanho |
| `App` | Menu de vendas, tratamento de entradas inválidas e estoque final ao sair |

## Como executar

Na pasta do projeto:

```bash
javac -d out src/*.java
java -cp out App
```

## Equipe

- Richard Spinola
- Arthur Bigdêdd
