# Validador de CPF

Este projeto valida números de CPF conforme as regras oficiais brasileiras, incluindo verificação dos dígitos e rejeição de formatos inválidos.

## Como executar

1. Compile o arquivo principal:
   ```
   javac src/Validador.java
   ```
2. Execute o programa:
   ```
   java -cp src Validador
   ```
   O programa solicitará que você digite um CPF e informará se é válido ou não.

## Como testar

1. Certifique-se de ter o JUnit 5 disponível na pasta `lib` ou instalado em sua IDE.
2. Compile o arquivo de teste:
   ```
   javac -cp "lib/junit-jupiter-api-5.8.1.jar;src" tests/TestValidador.java
   ```
3. Execute os testes com JUnit (pela IDE ou linha de comando).

## Estrutura

- `src/Validador.java` — Código principal do validador.
- `tests/TestValidador.java` — Testes automatizados para o método de validação.

## Autor

Jehad
