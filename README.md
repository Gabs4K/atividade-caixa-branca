TESTE DE CAIXA BRANCA E REVISÃO DE CÓDIGO-FONTE
# 1. Introdução e identificação do cenário
---
Este trabalho apresenta uma revisão estática de código-fonte e a modelagem de testes de caixa branca da classe EstoqueArquivo, desenvolvida em Java.

O código analisado realiza operações de consulta de quantidade de produtos no arquivo estoque.csv e registro de saídas no arquivo movimentacoes.txt.

A análise tem como objetivo identificar problemas de qualidade, avaliar o fluxo de controle dos métodos consultarQuantidade() e registrarSaida(), calcular a complexidade ciclomática e planejar casos de teste que contemplem caminhos normais, condições alternativas e situações de erro.

A revisão considera o código original fornecido para a atividade, registrando os problemas identificados e as possíveis correções. Os resultados dos testes serão documentados conforme sua execução.

---
# 2. Instruções de execução
---
A classe `EstoqueArquivo` foi desenvolvida em Java e utiliza arquivos de texto para consultar quantidades de produtos e registrar movimentações de saída.

Para executar o código, é necessário ter o Java Development Kit (JDK) instalado e salvar o arquivo `EstoqueArquivo.java` no diretório do projeto.

**Arquivos utilizados:**
- `EstoqueArquivo.java`: contém a classe analisada.
- `estoque.csv`: armazena os códigos dos produtos e suas respectivas quantidades, separados por ponto e vírgula.
- `movimentacoes.txt`: recebe os registros das saídas realizadas.

**Formato esperado do arquivo `estoque.csv`:**

```text
P001;10
P002;20
P003;15
```

Cada linha contém o código de um produto e sua quantidade disponível.

Como a classe não possui um método `main()`, ela precisa ser executada por meio de outra classe ou de um programa de testes que instancie `EstoqueArquivo` e chame seus métodos.

Os testes devem utilizar arquivos preparados para cada cenário, registrando os resultados observados e as respectivas evidências.
---

# 3. análise estática, com referência à planilha
---
A análise estática foi realizada por meio da inspeção do código-fonte original da classe `EstoqueArquivo`, sem depender da execução do programa.

Os problemas identificados foram registrados na planilha de análise estática fornecida para a atividade, na aba correspondente à análise de caixa branca estática.

Durante a revisão, foram observados os seguintes pontos:

- **Documentação:** ausência de documentação individual dos métodos.
- **Tratamento de exceções:** os blocos `catch` ignoram as exceções capturadas, dificultando a identificação de falhas durante as operações com arquivos.
- **Manipulação de arquivos:** os objetos utilizados para leitura e escrita não são fechados explicitamente.
- **Validação dos dados:** o código não verifica se as linhas do arquivo possuem todas as colunas esperadas antes de acessá-las.
- **Conversão de valores:** a conversão da quantidade para inteiro pode gerar `NumberFormatException` quando o conteúdo não é numérico.
- **Validação da saída:** o método `registrarSaida()` não impede explicitamente o registro de quantidades iguais a zero ou negativas.
- **Organização do código:** as operações de acesso aos arquivos e as regras de negócio estão concentradas na mesma classe.

Esses problemas podem causar falhas durante a leitura de dados, dificultar a manutenção e comprometer a confiabilidade das movimentações registradas.

As ocorrências, suas classificações, os riscos e as recomendações de correção estão detalhados na planilha de análise estática. As correções e seus efeitos serão apresentados posteriormente neste README.

---

# 4. Dois grafos e suas convenções

Esta etapa apresenta os grafos de fluxo de controle dos métodos `consultarQuantidade()` e `registrarSaida()` da classe `EstoqueArquivo`.

Os diagramas representam a sequência de execução das instruções, incluindo decisões, repetições, retornos e caminhos relacionados ao tratamento de exceções.

## 4.1. Grafo do método consultarQuantidade()

O método `consultarQuantidade()` realiza a leitura do arquivo `estoque.csv`, percorre suas linhas e verifica se o código do produto corresponde ao código informado. Quando encontra o produto, converte sua quantidade para inteiro e encerra a repetição. Caso ocorra uma `IOException`, a exceção é capturada pelo bloco `catch`.

![Diagrama de fluxo de consultarQuantidade](diagramas/Diagrama_Fluxo_consultarQuantidade.drawio.png)

## 4.2. Grafo do método registrarSaida()

O método `registrarSaida()` consulta a quantidade disponível e verifica se a quantidade solicitada pode ser registrada. Quando a condição é verdadeira, tenta escrever a movimentação no arquivo `movimentacoes.txt`. Se a escrita for concluída, retorna `true`; caso a condição seja falsa ou ocorra uma `IOException`, retorna `false`.

![Diagrama de fluxo de registrarSaida](diagramas/Diagrama_Fluxo_registrarSaida.png)

## 4.3. Convenções utilizadas

- **Início e fim:** representam os pontos de entrada e saída do fluxo.
- **Processamento:** representa a execução de instruções, atribuições, leituras, escritas e retornos.
- **Decisão:** representa uma condição que direciona o fluxo para caminhos diferentes.
- **Setas:** indicam a sequência possível de execução das instruções.
- **SIM e NÃO:** identificam os resultados possíveis das condições.
- **Tratamento de exceções:** representa o desvio para o bloco `catch` quando ocorre uma `IOException` nas operações de arquivo consideradas nos diagramas.

Os nós e as arestas de cada grafo serão utilizados para calcular a complexidade ciclomática, identificar caminhos básicos independentes e planejar os casos de teste.

---

## 5. Complexidade ciclomática

A complexidade ciclomática foi calculada a partir da quantidade de nós (N) e arestas (E) dos diagramas de fluxo de controle, utilizando a fórmula:

**V(G) = E - N + 2P**

Neste trabalho, P = 1, pois cada diagrama representa um único componente conectado.

### 5.1. Método consultarQuantidade()

- Nós (N): 11
- Arestas (E): 14
- Componentes conectados (P): 1

**Cálculo:**

V(G) = 14 - 11 + 2(1)

**V(G) = 5**

O método apresenta complexidade ciclomática igual a 5, indicando cinco caminhos básicos independentes para análise. O fluxo considera a leitura do arquivo, a verificação de linhas, a busca pelo código do produto, a conversão da quantidade e o tratamento de exceções de entrada e saída.

### 5.2. Método registrarSaida()

- Nós (N): 10
- Arestas (E): 12
- Componentes conectados (P): 1

**Cálculo:**

V(G) = 12 - 10 + 2(1)

**V(G) = 4**

O método apresenta complexidade ciclomática igual a 4, indicando quatro caminhos básicos independentes para análise. O fluxo considera a comparação entre a quantidade solicitada e a disponível, a gravação da movimentação e o tratamento de exceções de entrada e saída.

### 5.3. Verificação alternativa

A complexidade ciclomática também pode ser verificada pela contagem das regiões dos grafos planares, incluindo as regiões internas e a região externa, e pela conferência da fórmula V(G) = E - N + 2P.

- **`consultarQuantidade()`:** 5 regiões (4 internas + 1 externa = 5). Pela fórmula: V(G) = 14 - 11 + 2(1) = **5**. O fluxo considera duas decisões explícitas (`while` e `if`) e dois desvios excepcionais previstos no diagrama, relacionados às operações de entrada e saída (`IOException`).

- **`registrarSaida()`:** 4 regiões (3 internas + 1 externa = 4). Pela fórmula: V(G) = 12 - 10 + 2(1) = **4**. O fluxo considera uma decisão explícita (`if`) e dois desvios excepcionais previstos no diagrama, relacionados à abertura e à escrita do arquivo (`IOException`).

**Convenções aplicadas:** Não há estruturas `switch` no código-base. Nos blocos `try/catch`, foram representados desvios para o bloco `catch` quando operações de entrada ou saída podem lançar `IOException`. As contagens devem corresponder aos nós e às arestas efetivamente representados nos diagramas.

---

# 6. Caminhos básicos

---

# 7. Matriz de casos de teste e resultados

---

# 8. Correções implementadas e comparação antes/depois

---


# 9. Limitações

---

# 10. Conclusão e referências
