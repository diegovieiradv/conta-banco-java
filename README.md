# Conta Banco

Exercício de orientação a objetos em Java que representa uma conta corrente ou poupança em memória. Foi feito para praticar classes, atributos, métodos e alterações de estado, não para executar transações reais.

## O que executar

Com um JDK instalado, use o terminal na raiz do repositório:

```bash
javac -d out src/ContaBanco.java src/Main.java
java -cp out Main
```

O exemplo abre uma conta corrente e imprime seu estado. Nesta versão, a demonstração mostra saldo inicial de **0,0**, com a conta ativa e sem titular preenchido. Não há entrada interativa.

## Estrutura e limites

- [`ContaBanco.java`](src/ContaBanco.java) guarda tipo, titular, saldo e status. A classe tem métodos de abertura, fechamento, depósito, saque e mensalidade. O fechamento é recusado enquanto houver saldo ou débito.
- [`Main.java`](src/Main.java) demonstra apenas a abertura e a exibição do estado.
- As regras de saldo inicial, seleção de tipo e validação de valores não estão completas. O projeto não usa banco de dados, interface gráfica ou bibliotecas externas.

Um teste manual inicial é conferir tipo e status na saída do console.
