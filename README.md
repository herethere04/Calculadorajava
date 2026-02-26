# Calculadora Modularizada em Java ☕

Projeto desenvolvido para consolidar conceitos de **Programação Orientada a Objetos (POO)** e **Modularização** na linguagem Java.

## 🚀 Tecnologias e Conceitos
- **Java JDK 17+**
- **Modularização**: Cada operação matemática reside em sua própria classe.
- **Estruturas de Controle**: Uso de `switch-case` para o menu principal e `while` para persistência.
- **Tratamento de Dados**: Formatação de casas decimais com `printf` e validação de divisão por zero.

## 📂 Estrutura do Projeto
O projeto utiliza a delegação de responsabilidades, onde o `Main.java` atua como o orquestrador e as classes especialistas realizam os cálculos.

| Classe | Responsabilidade |
| :--- | :--- |
| `Main.java` | Gerencia o Scanner, menu e fluxo do programa. |
| `Soma.java` | Realiza operações de adição. |
| `Divisao.java` | Realiza divisões com proteção contra denominador zero. |

## 🛠️ Como rodar
1. Clone o repositório: `git clone https://github.com/SEU_USUARIO/calculadora-java.git`
2. Compile os arquivos: `javac src/*.java`
3. Execute: `java src/Main`
