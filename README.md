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

Para executar o projeto, é necessário ter o Java Development Kit (JDK) instalado e os arquivos Java organizados nas pastas correspondentes.

**Arquivos utilizados:**
- `EstoqueArquivo.java`: contém a classe original analisada.
- `EstoqueArquivoRevisado.java`: contém a versão revisada da classe.
- `TesteEstoqueArquivo.java`: executa os testes do código original.
- `TesteEstoqueArquivoRevisado.java`: executa os testes do código revisado.
- `estoque.csv`: armazena os códigos dos produtos e suas respectivas quantidades, separados por ponto e vírgula.
- `movimentacoes.txt`: recebe os registros das saídas realizadas.

**Formato esperado do arquivo `estoque.csv`:**

```text
P001;10
P002;20
P003;15
```

Cada linha contém o código de um produto e sua quantidade disponível.

A classe original `EstoqueArquivo` não possui um método `main()`, por isso seus métodos são executados por meio de uma classe de teste. A classe revisada também é verificada por sua respectiva classe de teste.

Os testes utilizam arquivos preparados para cada cenário, registrando os resultados observados e as respectivas evidências.

### 2.1. Execução dos testes no Eclipse

1. Abra o projeto Java no Eclipse.
2. Confira se as classes estão no pacote `javaapplication1` e se os arquivos estão organizados nas pastas correspondentes.
3. Para executar os testes do código original, abra `TesteEstoqueArquivo.java`, clique com o botão direito no arquivo e selecione **Run As → Java Application**.
4. Para executar os testes do código revisado, repita o procedimento com `TesteEstoqueArquivoRevisado.java`.
5. Confira no console os resultados de cada caso de teste e o resumo com a quantidade de testes aprovados e reprovados.

Os testes criam os arquivos necessários para simular os cenários. Execute cada classe de teste separadamente e verifique os resultados apresentados no console.

---
# 3. Análise estática, com referência à planilha
---

A análise estática foi realizada por meio da inspeção do código-fonte original da classe `EstoqueArquivo`, antes das correções e sem depender da execução do programa.

Os problemas identificados foram registrados na planilha `PLANO_DE_TESTE.xlsx`, na aba **CAIXA BRANCA (ESTÁTICO)**.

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
---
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
---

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
| CQ-C3 | N1 → N2 → N3 → N4 → N9 → N10 → N11 | Ocorre `IOException` durante a leitura; a exceção é capturada e o método retorna o valor de `quantidade` existente naquele momento, que normalmente permanece 0 se o produto ainda não foi encontrado. |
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

## 7.1. Matriz de casos de teste

Os casos de teste foram elaborados para verificar os métodos `consultarQuantidade()` e `registrarSaida()`, abrangendo cenários normais, limites, erros e entradas inválidas.

Os testes foram executados no código original no Eclipse. A evidência da execução está registrada em `evidencias/resultado_original.png`.

A tabela apresenta os identificadores dos testes, os métodos avaliados, os caminhos exercitados, as entradas, as pré-condições, os resultados esperados e observados e as respectivas evidências.

| ID | Método | Caminho(s) coberto(s) | Entrada | Pré-condição | Resultado esperado | Resultado observado | Evidência |
|---|---|---|---|---|---|---|---|
| CT01 | `consultarQuantidade()` | `CQ-C1` — Arquivo vazio | Arquivo sem registros | `estoque.csv` vazio | Retornar 0 | Passou | `resultado_original.png` |
| CT02 | `consultarQuantidade()` | `CQ-C5` — Produto encontrado | Código existente | Produto cadastrado no arquivo | Retornar a quantidade cadastrada | Passou | `resultado_original.png` |
| CT03 | `consultarQuantidade()` | `CQ-C5` — Busca até a última linha | Código do último produto | Produto na última linha do arquivo | Retornar a quantidade correta | Passou | `resultado_original.png` |
| CT04 | `consultarQuantidade()` | `CQ-C4` — Produto não encontrado | Código inexistente | Arquivo disponível | Retornar 0 | Passou | `resultado_original.png` |
| CT05 | `registrarSaida()` | `RS-C2` — Saída válida | Código existente e quantidade válida | Quantidade solicitada disponível | Registrar a saída e retornar `true` | Passou | `resultado_original.png` |
| CT06 | `registrarSaida()` | `RS-C2` — Saída igual ao estoque | Quantidade igual à disponível | Produto cadastrado | Aceitar a saída e retornar `true` | Passou | `resultado_original.png` |
| CT07 | `registrarSaida()` | `RS-C1` — Saída maior que o estoque | Quantidade superior à disponível | Produto cadastrado | Recusar a saída e retornar `false` | Passou | `resultado_original.png` |
| CT08 | `registrarSaida()` | `RS-C2` — Quantidade zero aceita pelo código original | Quantidade igual a zero | Produto cadastrado | Recusar a saída | Falhou; a quantidade zero foi aceita | `resultado_original.png` |
| CT09 | `registrarSaida()` | `RS-C2` — Quantidade negativa aceita pelo código original | Quantidade negativa | Produto cadastrado | Recusar a saída | Falhou; a quantidade negativa foi aceita | `resultado_original.png` |
| CT10 | `consultarQuantidade()` | `CQ-C4` — Código vazio | String vazia | Arquivo disponível | Retornar 0 | Passou; retornou 0, sem comprovar validação específica para código vazio | `resultado_original.png` |
| CT11 | `consultarQuantidade()` | `CQ-C4` — Código nulo | `null` | Arquivo disponível | Tratar a entrada sem interromper a execução | Passou | `resultado_original.png` |
| CT12 | `registrarSaida()` | `RS-C2` — Saída registrada sem atualização do estoque | Código existente e saída válida | Produto cadastrado e estoque inicial conhecido | Registrar a saída e atualizar a quantidade em `estoque.csv` | Falhou; a movimentação foi registrada, mas o estoque não foi atualizado | `resultado_original.png` |
| CT13 | `consultarQuantidade()` | Não executado — cenário inconclusivo | Arquivo removido ou inexistente | Preparação exige remover `estoque.csv` | Tratar a ausência do arquivo | Inconclusivo; não foi possível remover `estoque.csv`, então o método não foi efetivamente testado nesse cenário | `resultado_original.png` |
| CT14 | `consultarQuantidade()` | Teste adicional — linha CSV malformada | Linha sem a coluna de quantidade | Arquivo contém registro incompleto | Tratar o registro inválido sem interromper a execução | Falhou; ocorreu `ArrayIndexOutOfBoundsException` | `resultado_original.png` |
| CT15 | `consultarQuantidade()` | Teste adicional — quantidade não numérica | Quantidade `"abc"` | Arquivo contém valor não numérico | Tratar o valor inválido sem interromper a execução | Falhou; ocorreu `NumberFormatException` | `resultado_original.png` |

Os identificadores `CQ-C1`, `CQ-C4`, `CQ-C5`, `RS-C1` e `RS-C2` fazem referência aos caminhos básicos descritos na seção 6. CT14 e CT15 são testes adicionais de robustez, pois as exceções de dados inválidos não estão representadas nos caminhos básicos atuais.

## 7.2. Estratégias de simulação e limitações

Os testes foram executados no Eclipse utilizando arquivos para simular as situações de consulta e registro de saídas. O arquivo `estoque.csv` foi utilizado para representar os produtos e suas quantidades, enquanto `movimentacoes.txt` foi utilizado para registrar as saídas.

Foram simulados cenários como arquivo vazio, produto existente ou inexistente, quantidades válidas e inválidas, códigos vazios ou nulos e linhas CSV malformadas.

O teste CT13 não conseguiu concluir a preparação do cenário de arquivo ausente, pois ocorreu uma exceção ao tentar remover `estoque.csv`. Dessa forma, o comportamento do método quando o arquivo não existe não foi validado nesse teste.

Outra limitação é que a manipulação direta dos arquivos dificulta simular algumas falhas de entrada e saída de forma isolada. Uma futura melhoria seria separar as operações com arquivos das regras de negócio, facilitando a realização dos testes.

## 7.3. Análise dos resultados

Foram planejados 15 casos de teste. Conforme o resumo do console, 9 passaram e 6 foram marcados como falha. Entretanto, dessas 6 falhas, 5 representam problemas identificados no comportamento do código e 1 (CT13) corresponde a uma falha na preparação do cenário, sendo classificada como inconclusiva para a avaliação funcional do método.

Os resultados evidenciaram os seguintes problemas no código original:

- **CT08 e CT09:** o método aceitou quantidades zero e negativas.
- **CT12:** a saída foi registrada em `movimentacoes.txt`, mas a quantidade em `estoque.csv` não foi atualizada.
- **CT14:** uma linha CSV malformada provocou `ArrayIndexOutOfBoundsException`.
- **CT15:** uma quantidade não numérica provocou `NumberFormatException`.

O CT13 não foi considerado uma falha funcional do método, pois o programa de testes não conseguiu remover `estoque.csv` durante a preparação do cenário. Portanto, o comportamento do método diante de um arquivo ausente não foi efetivamente testado.

Os testes demonstram a necessidade de validar as quantidades informadas, tratar dados CSV inválidos, atualizar o estoque após uma saída e melhorar o tratamento de erros relacionados aos arquivos.

## 7.4. Registro das evidências

A execução dos testes do código original foi registrada por meio de uma captura de tela do console do Eclipse, contendo os resultados dos casos executados e o resumo final.

Arquivo de evidência: ![Resultado dos testes do código original](evidencias/resultado_original.png)

---
# 8. Correções implementadas e comparação antes/depois
---
## 8.1. Correções implementadas

Na versão revisada da classe `EstoqueArquivo`, foram realizadas alterações para melhorar a validação dos dados, o tratamento de exceções, a confiabilidade das operações e a legibilidade do código.

As principais correções foram:

- **Validação do código do produto:** códigos nulos ou vazios passaram a ser rejeitados por meio de uma validação específica.
- **Validação da quantidade de saída:** quantidades iguais ou menores que zero passaram a gerar `IllegalArgumentException`.
- **Validação dos registros CSV:** linhas com estrutura incorreta ou quantidade não numérica passaram a gerar `IOException`, evitando erros de execução não tratados adequadamente.
- **Tratamento de arquivos:** a leitura e a gravação passaram a utilizar recursos de `java.nio.file`, com tratamento explícito de falhas por exceções.
- **Atualização do estoque:** a quantidade disponível é atualizada após uma saída válida, impedindo que uma retirada superior ao saldo seja aceita.
- **Substituição do arquivo:** a atualização utiliza um arquivo temporário e tenta realizar a substituição atômica, com alternativa quando essa operação não é suportada pelo sistema de arquivos.
- **Documentação:** foram adicionados comentários JavaDoc para descrever a finalidade da classe, os construtores, os métodos, os parâmetros, os retornos e as exceções.

## 8.2. Comparação antes/depois

| Critério | Código original | Código revisado |
|---|---|---|
| Validação de entradas | Aceitava quantidades inválidas e códigos inadequados em determinados cenários. | Valida códigos nulos ou vazios e rejeita saídas com quantidade menor ou igual a zero. |
| Arquivo CSV inválido | Podia provocar exceções de execução, como `ArrayIndexOutOfBoundsException` e `NumberFormatException`. | Valida a estrutura e a quantidade dos registros, convertendo dados inválidos em `IOException`. |
| Atualização do estoque | A saída registrada não atualizava corretamente a quantidade disponível. | Atualiza o saldo do produto após uma saída válida. |
| Tratamento de erros | O tratamento de falhas era limitado. | Utiliza exceções explícitas para comunicar problemas de leitura e gravação. |
| Legibilidade | Possuía validações e operações de arquivo menos organizadas. | Separa validações em métodos auxiliares e utiliza nomes descritivos. |
| Documentação | Não possuía documentação JavaDoc suficiente. | Possui comentários JavaDoc e documentação HTML gerada. |
| Testes | A execução original identificou comportamentos inadequados em cenários específicos. | Os 15 casos de teste executados foram aprovados. |

## 8.3. Resultados dos testes após as correções

Após as alterações, foram executados 15 casos de teste na classe `TesteEstoqueArquivoRevisado`.

- Total de testes: 15
- Aprovados: 15
- Reprovados: 0

Os testes abrangeram arquivo vazio, produto existente e inexistente, saídas válidas, limites de estoque, quantidades inválidas, códigos nulos ou vazios, arquivo ausente e registros CSV malformados.

Os resultados indicam que o código revisado apresentou o comportamento esperado nos cenários testados. A evidência da execução está disponível na pasta `evidencias/`.

## 8.4. Considerações sobre a revisão

A revisão melhorou a validação das entradas, o tratamento de erros, a organização do código e a documentação. Entretanto, os testes realizados não garantem a ausência de todos os defeitos possíveis.

Também existe uma limitação na operação de saída: o arquivo de estoque é atualizado antes do registro da movimentação. Caso a gravação da movimentação falhe após a atualização do estoque, os arquivos podem ficar inconsistentes. Esse cenário deve ser considerado em futuras melhorias.

A complexidade ciclomática deve ser comparada com os valores calculados para os métodos original e revisado. A melhoria da qualidade não exige necessariamente a redução desse valor, pois validações e tratamentos adicionais podem introduzir novos caminhos de execução.

## 8.5. Evidência dos testes do código revisado

A imagem apresenta o resultado da execução dos testes após as correções implementadas. Os 15 casos de teste foram aprovados, sem reprovações.

![Resultado dos testes do código revisado](evidencias/resultado_revisado.png)

---
# 9. Limitações
---
### 9.1. Estratégias de simulação e test doubles

Alguns caminhos de execução dependem de condições externas difíceis de induzir, principalmente falhas relacionadas ao acesso aos arquivos.

- **Arquivo inexistente ou inacessível:** pode ser simulado removendo o arquivo antes do teste ou configurando um cenário controlado de acesso.
- **Falhas de leitura e escrita:** podem ser simuladas por meio de uma interface para operações de arquivo e um *mock* que provoque exceções controladas.
- **Linha CSV malformada:** pode ser reproduzida criando um arquivo de teste com campos ausentes ou incompletos.
- **Quantidade não numérica:** pode ser testada usando um valor como `"abc"` no campo de quantidade.
- **Falha na atualização do estoque:** pode ser investigada usando arquivos temporários e comparando o conteúdo antes e depois da operação.

No código original, as operações de arquivo estão diretamente ligadas às regras de negócio, o que dificulta isolar algumas condições. Uma melhoria futura seria separar o acesso aos arquivos da lógica de consulta e registro de saídas, permitindo substituir as operações reais por *fakes* ou *mocks*.

Essas estratégias tornam os testes mais controlados e ajudam a verificar como o programa reage a situações excepcionais.

Na execução dos testes do código original, houve um problema de preparação do cenário CT13, pois não foi possível remover `estoque.csv`. Por isso, aquele resultado não deve ser interpretado como uma falha funcional comprovada do método. Na execução revisada, o CT13 foi aprovado, confirmando o comportamento esperado para a ausência do arquivo no cenário testado.

Apesar das melhorias, permanece uma limitação: se a atualização do estoque for concluída e a gravação da movimentação falhar em seguida, os dois arquivos podem ficar inconsistentes. Esse cenário requer testes específicos e uma estratégia de recuperação ou consistência entre as operações.

---
# 10. Conclusão e referências
---

## 10.1. Conclusão

A realização deste trabalho permitiu analisar a qualidade do código legado da classe `EstoqueArquivo`, identificar problemas por meio da análise estática e modelar o fluxo de controle dos métodos `consultarQuantidade()` e `registrarSaida()`.

A análise do código original identificou problemas relacionados à validação de entradas, ao tratamento de exceções, à leitura de registros CSV e à atualização da quantidade disponível no estoque. Esses problemas foram avaliados e utilizados como base para as correções implementadas na versão revisada.

A modelagem dos fluxos permitiu calcular a complexidade ciclomática e definir caminhos básicos independentes para os dois métodos analisados. Os casos de teste foram utilizados para verificar comportamentos normais, condições de limite e situações de erro.

Na versão revisada, foram implementadas melhorias na validação dos dados, no tratamento de arquivos, na atualização do estoque e na documentação do código. Nos testes executados, os 15 casos da versão revisada foram aprovados.

Conclui-se que a revisão melhorou a confiabilidade e a legibilidade da implementação nos cenários avaliados. Entretanto, permanece a limitação relacionada à possibilidade de inconsistência entre o arquivo de estoque e o arquivo de movimentações caso ocorra uma falha durante o registro após a atualização do estoque. Portanto, essa situação deve ser considerada em futuras melhorias.

## 10.2. Referências

Não foram utilizadas referências bibliográficas externas. A análise foi baseada no código-fonte fornecido para a atividade, nos testes realizados e nas orientações do enunciado da disciplina.
