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
Os caminhos básicos independentes foram definidos com base nos grafos de fluxo de controle e na complexidade ciclomática de cada método. Foram considerados os fluxos normais, as decisões, as iterações e os desvios excepcionais previstos nos diagramas.

## 6.1. Método `consultarQuantidade(String codigo)`

O método apresenta complexidade ciclomática V(G) = 5. Foram definidos cinco caminhos básicos independentes:

| ID | Caminho | Descrição |
|---|---|---|
| CQ-C1 | N1 → N2 → N3 → N4 → N10 → N11 | Arquivo vazio: a leitura não encontra linhas e o método retorna 0. |
| CQ-C2 | N1 → N2 → N3 → N9 → N10 → N11 | Ocorre `IOException` durante a abertura do arquivo; a exceção é capturada e o método retorna 0. |
| CQ-C3 | N1 → N2 → N3 → N4 → N9 → N10 → N11 | Ocorre `IOException` durante a leitura; a exceção é capturada e o método retorna a quantidade acumulada até aquele momento. |
| CQ-C4 | N1 → N2 → N3 → N4 → N5 → N6 → N4 → N10 → N11 | O arquivo contém uma linha, mas o código procurado não é encontrado; a leitura termina e o método retorna 0. |
| CQ-C5 | N1 → N2 → N3 → N4 → N5 → N6 → N7 → N8 → N10 → N11 | O código é encontrado, a quantidade é convertida para inteiro e a repetição é interrompida por `break`. |

**Decisões e iterações:** o `while`, no nó N4, determina se existe uma linha para processar e permite a repetição da leitura. O `if`, no nó N6, verifica se o código do produto corresponde ao código informado.

**Exceções:** os caminhos CQ-C2 e CQ-C3 representam desvios para o `catch` devido a `IOException` na abertura ou na leitura do arquivo.

## 6.2. Método `registrarSaida(String codigo, int quantidade)`

O método apresenta complexidade ciclomática V(G) = 4. Foram definidos quatro caminhos básicos independentes:

| ID | Caminho | Descrição |
|---|---|---|
| RS-C1 | N1 → N2 → N3 → N9 → N10 | A quantidade solicitada é maior que a disponível; o método retorna `false`. |
| RS-C2 | N1 → N2 → N3 → N4 → N5 → N6 → N7 → N10 | A quantidade solicitada é menor ou igual à disponível, a movimentação é escrita e o método retorna `true`. |
| RS-C3 | N1 → N2 → N3 → N4 → N8 → N9 → N10 | Ocorre `IOException` durante a abertura do arquivo de movimentações; a exceção é capturada e o método retorna `false`. |
| RS-C4 | N1 → N2 → N3 → N4 → N5 → N8 → N9 → N10 | Ocorre `IOException` durante a escrita da movimentação; a exceção é capturada e o método retorna `false`. |

**Decisões:** o `if`, no nó N3, compara a quantidade solicitada com a quantidade disponível e direciona o fluxo para a gravação ou para o retorno `false`.

**Exceções:** os caminhos RS-C3 e RS-C4 representam desvios para o `catch` devido a falhas na abertura ou na escrita do arquivo.

## 6.3. Observações

Os caminhos apresentados descrevem o comportamento do código original, sem pressupor correções. Os caminhos excepcionais que dependem de falhas de entrada e saída podem exigir condições específicas ou mecanismos de simulação para serem reproduzidos.

Na seção 7, serão apresentados os casos de teste, os resultados esperados e observados, as evidências disponíveis e as estratégias de simulação adequadas para os caminhos que dependem de condições externas difíceis de induzir.
---

# 7. Matriz de casos de teste e resultados
---
# 7. Matriz de casos de teste e resultados

## 7.1. Matriz de casos de teste

Os casos de teste foram definidos com base nos métodos `consultarQuantidade()` e `registrarSaida()` da classe original `EstoqueArquivo`. A bateria foi executada no Eclipse, contemplando consultas, registro de movimentações, valores limites e entradas inválidas.



Os resultados observados foram registrados a partir da saída real do Console. Os testes que identificaram comportamentos inadequados são considerados falhas em relação aos critérios esperados. Quando a preparação do cenário impede a verificação do comportamento do método, essa limitação é identificada separadamente.

| ID   | Método                                       | Caminho(s) coberto(s)      | Entrada                                                      | Pré-condição                                      | Resultado esperado                                                    | Resultado observado (Original)                                                                                 | Situação      | Evidência   |
| ---- | -------------------------------------------- | -------------------------- | ------------------------------------------------------------ | ------------------------------------------------- | --------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- | ------------- | ----------- |
| CT01 | `consultarQuantidade()`                      | CQ-C1                      | `codigo = "P01"`                                             | Arquivo vazio.                                    | Retornar `0`.                                                         | Retornou `0`.                                                                                                  | Passou        | A registrar |
| CT02 | `consultarQuantidade()`                      | CQ-C5                      | `codigo = "P01"`                                             | Arquivo contém `P01;10` e `P02;25`.               | Retornar `10`.                                                        | Retornou `10`.                                                                                                 | Passou        | A registrar |
| CT03 | `consultarQuantidade()`                      | CQ-C5                      | `codigo = "P03"`                                             | Arquivo contém `P01;10`, `P02;25` e `P03;8`.      | Retornar `8`.                                                         | Retornou `8`.                                                                                                  | Passou        | A registrar |
| CT04 | `consultarQuantidade()`                      | CQ-C4                      | `codigo = "P99"`                                             | Arquivo contém `P01;10` e `P02;25`.               | Retornar `0`.                                                         | Retornou `0`.                                                                                                  | Passou        | A registrar |
| CT05 | `registrarSaida()`                           | RS-C2                      | `codigo = "P01"`, `quantidade = 4`                           | Estoque disponível igual a `10`.                  | Retornar `true` e atualizar `ultimaMovimentacao` para `"P01"`.        | Retornou `true` e atualizou a última movimentação.                                                             | Passou        | A registrar |
| CT06 | `registrarSaida()`                           | RS-C2                      | `codigo = "P01"`, `quantidade = 10`                          | Estoque disponível igual a `10`.                  | Retornar `true`.                                                      | Retornou `true`.                                                                                               | Passou        | A registrar |
| CT07 | `registrarSaida()`                           | RS-C1                      | `codigo = "P01"`, `quantidade = 11`                          | Estoque disponível igual a `10`.                  | Retornar `false`.                                                     | Retornou `false`.                                                                                              | Passou        | A registrar |
| CT08 | `registrarSaida()`                           | RS-C2                      | `codigo = "P01"`, `quantidade = 0`                           | Estoque disponível igual a `10`.                  | Rejeitar a quantidade zero.                                           | O método aceitou a saída.                                                                                      | Falhou        | A registrar |
| CT09 | `registrarSaida()`                           | RS-C2                      | `codigo = "P01"`, `quantidade = -5`                          | Estoque disponível igual a `10`.                  | Rejeitar a quantidade negativa.                                       | O método aceitou a saída.                                                                                      | Falhou        | A registrar |
| CT10 | `consultarQuantidade()`                      | CQ-C4                      | `codigo = ""`                                                | Arquivo contém `P01;10`.                          | Retornar `0`, pois não há correspondência.                            | Retornou `0`.                                                                                                  | Passou        | A registrar |
| CT11 | `consultarQuantidade()`                      | CQ-C4                      | `codigo = null`                                              | Arquivo contém `P01;10`.                          | Retornar `0`, pois não há correspondência.                            | Retornou `0`.                                                                                                  | Passou        | A registrar |
| CT12 | `registrarSaida()` e `consultarQuantidade()` | RS-C2, seguida de consulta | Registrar saída de `4` para `P01`, com estoque inicial `10`. | Arquivo contém `P01;10`.                          | Após a saída, consultar o estoque e obter `6`.                        | A saída foi registrada, mas a consulta continuou retornando `10`.                                              | Falhou        | A registrar |
| CT13 | `consultarQuantidade()`                      | CQ-C2, planejado           | `codigo = "P01"`                                             | O arquivo deveria ser removido antes da consulta. | Consultar sem o arquivo e verificar o tratamento da falha de leitura. | A preparação falhou porque não foi possível remover `estoque.csv`; o comportamento do método não foi validado. | Não concluído | A registrar |
| CT14 | `consultarQuantidade()`                      | Entrada malformada         | Arquivo contém `P01`, sem a coluna de quantidade.            | Arquivo acessível com linha malformada.           | Tratar a linha inválida sem lançar exceção inesperada.                | Lançou `ArrayIndexOutOfBoundsException`: índice `1` fora dos limites.                                          | Falhou        | A registrar |
| CT15 | `consultarQuantidade()`                      | Entrada inválida           | Arquivo contém `P01;abc`.                                    | Arquivo acessível com quantidade não numérica.    | Tratar a quantidade inválida sem lançar exceção inesperada.           | Lançou `NumberFormatException` para o valor `abc`.                                                             | Falhou        | A registrar |

### Observações sobre os resultados

1. A execução registrou 15 casos, com 9 aprovados e 6 contabilizados como falhas pelo mecanismo de teste. Os casos CT10 e CT11 foram aprovados porque o método retornou `0`, conforme esperado nos testes executados. Esse resultado não comprova a existência de validação explícita dos parâmetros.
2. O CT13 não concluiu a verificação pretendida. A falha ocorreu durante a preparação do cenário, antes de avaliar o comportamento do método diante de um arquivo ausente.
3. Os CT08 e CT09 demonstraram que o método aceita quantidades iguais a zero e negativas, contrariando os critérios definidos para os testes.
4. O CT12 demonstrou que o registro da saída não atualiza o arquivo `estoque.csv`; por isso, uma consulta posterior continua retornando a quantidade anterior.
5. Os CT14 e CT15 demonstraram que determinadas entradas inválidas podem provocar exceções não tratadas pelo código original.
6. Os resultados foram obtidos com a classe original. A versão revisada deverá ser testada separadamente para permitir a comparação.

As evidências deverão ser adicionadas ao repositório após a criação dos arquivos correspondentes. Os campos da coluna de evidência estão pendentes até que as capturas ou os registros sejam efetivamente salvos.

## 7.2. Caminhos difíceis de reproduzir e estratégias de simulação

Alguns caminhos dependem de falhas do sistema de arquivos e não foram reproduzidos pela bateria inicial. Esses cenários deverão ser executados separadamente e identificados como simulados quando houver substituição de dependências reais.

| ID planejado | Método                  | Cenário                                     | Estratégia                                                                                                                              | Situação |
| ------------ | ----------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- | -------- |
| CT16         | `consultarQuantidade()` | Falha ao abrir `estoque.csv` (CQ-C2).       | Executar em um diretório de teste sem o arquivo, garantindo que o caminho relativo utilizado pela aplicação aponte para esse diretório. | Pendente |
| CT17         | `consultarQuantidade()` | Falha durante `readLine()` (CQ-C3).         | Utilizar um leitor substituto que lance `IOException` durante a leitura.                                                                | Pendente |
| CT18         | `registrarSaida()`      | Falha ao abrir `movimentacoes.txt` (RS-C3). | Injetar um componente de escrita substituto ou preparar um ambiente controlado que provoque a falha de abertura.                        | Pendente |
| CT19         | `registrarSaida()`      | Falha durante a gravação (RS-C4).           | Utilizar um escritor substituto que lance `IOException` durante a operação de escrita.                                                  | Pendente |

Um *test double* é um componente substituto empregado para reproduzir comportamentos específicos de uma dependência. Para facilitar esses testes, a implementação pode ser refatorada para receber leitores e escritores por injeção de dependência.



Na versão original, os leitores e escritores são criados diretamente dentro dos métodos. Por isso, simular falhas específicas durante a leitura ou a gravação requer uma estratégia adicional, como a refatoração da versão revisada ou o uso de um ambiente de teste controlado.



A ausência do arquivo e as falhas simuladas devem ser documentadas separadamente dos testes executados com arquivos reais. Nenhum resultado deverá ser registrado como concluído sem execução e evidência correspondente.

## 7.3. Critérios de registro dos resultados

Cada caso será classificado conforme o resultado observado e o critério estabelecido:

- **Passou:** o comportamento observado corresponde ao resultado esperado.
- **Falhou:** o comportamento observado não atende ao resultado esperado ou ocorre uma exceção considerada inadequada pelo teste.
- **Não concluído:** o teste não chegou a avaliar o comportamento do método, por exemplo, devido a uma falha na preparação.
- **Pendente:** o caso ainda não foi executado ou não possui evidência suficiente.

Os arquivos de evidência deverão ser armazenados na pasta `evidencias/`, usando nomes que correspondam aos IDs dos testes, como `ct01.png`, `ct05.png` ou `ct14.png`. Os arquivos podem ser capturas do Console ou registros textuais que mostrem as entradas, os resultados observados e as exceções.



Após a implementação da versão revisada, os casos deverão ser repetidos com os mesmos critérios sempre que aplicável. A comparação deverá considerar os resultados, o tratamento de erros, a validação de entradas, a atualização do estoque e a confiabilidade do registro das movimentações.

---

# 8. Correções implementadas e comparação antes/depois

---


# 9. Limitações

---

# 10. Conclusão e referências
