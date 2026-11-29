
package javaapplication1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.List;

/**
 * Gerencia consultas e saídas de produtos armazenados em um arquivo CSV.
 *
 * A classe consulta o estoque, valida os dados e registra as movimentações.
 */
public class EstoqueArquivoRevisado {

    private final Path arquivoEstoque;
    private final Path arquivoMovimentacoes;
    private String ultimaMovimentacao = "";

    /**
     * Cria o gerenciador utilizando os arquivos padrão.
     */
    public EstoqueArquivoRevisado() {
        this(Paths.get("estoque.csv"), Paths.get("movimentacoes.txt"));
    }

    /**
     * Cria o gerenciador com caminhos de arquivos personalizados.
     *
     * @param arquivoEstoque caminho do arquivo de estoque
     * @param arquivoMovimentacoes caminho do arquivo de movimentações
     */
    public EstoqueArquivoRevisado(Path arquivoEstoque, Path arquivoMovimentacoes) {
        if (arquivoEstoque == null || arquivoMovimentacoes == null) {
            throw new IllegalArgumentException(
                "Os caminhos dos arquivos não podem ser nulos."
            );
        }

        this.arquivoEstoque = arquivoEstoque;
        this.arquivoMovimentacoes = arquivoMovimentacoes;
    }

    /**
     * Consulta a quantidade disponível de um produto.
     *
     * @param codigo código do produto que será consultado
     * @return quantidade disponível ou zero se o produto não existir
     * @throws IllegalArgumentException se o código for nulo ou vazio
     * @throws IOException se houver falha na leitura ou dados inválidos
     */
    public int consultarQuantidade(String codigo) throws IOException {
        validarCodigo(codigo);

        List<String> linhas = Files.readAllLines(
            arquivoEstoque, StandardCharsets.UTF_8
        );

        for (String linha : linhas) {
            String[] colunas = validarLinha(linha);

            if (colunas[0].equals(codigo)) {
                return Integer.parseInt(colunas[1]);
            }
        }

        return 0;
    }

    /**
     * Registra a saída de um produto e atualiza o estoque.
     *
     * @param codigo código do produto
     * @param quantidade quantidade que será retirada
     * @return true se a saída for registrada ou false se não houver
     *         produto ou estoque suficiente
     * @throws IllegalArgumentException se o código for inválido ou
     *         a quantidade for menor ou igual a zero
     * @throws IOException se ocorrer falha na leitura ou gravação dos arquivos
     */
    public boolean registrarSaida(String codigo, int quantidade)
            throws IOException {

        validarCodigo(codigo);

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                "A quantidade da saída deve ser maior que zero."
            );
        }

        List<String> linhas = Files.readAllLines(
            arquivoEstoque, StandardCharsets.UTF_8
        );

        int indiceProduto = -1;
        int disponivel = 0;

        // Localiza o produto e valida os registros do arquivo.
        for (int i = 0; i < linhas.size(); i++) {
            String[] colunas = validarLinha(linhas.get(i));

            if (colunas[0].equals(codigo)) {
                indiceProduto = i;
                disponivel = Integer.parseInt(colunas[1]);
                break;
            }
        }

        // Recusa a saída se o produto não existir ou não houver saldo.
        if (indiceProduto == -1 || quantidade > disponivel) {
            return false;
        }

        int novoEstoque = disponivel - quantidade;

        // Atualiza a quantidade do produto no arquivo.
        linhas.set(indiceProduto, codigo + ";" + novoEstoque);

        Path diretorio = arquivoEstoque.toAbsolutePath().getParent();

        Path arquivoTemporario = Files.createTempFile(
            diretorio, "estoque", ".tmp"
        );

        try {
            Files.write(
                arquivoTemporario,
                linhas,
                StandardCharsets.UTF_8
            );

            try {
                Files.move(
                    arquivoTemporario,
                    arquivoEstoque,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
                );
            } catch (java.nio.file.AtomicMoveNotSupportedException e) {
                // Utiliza substituição normal quando a operação atômica
                // não é suportada pelo sistema de arquivos.
                Files.move(
                    arquivoTemporario,
                    arquivoEstoque,
                    StandardCopyOption.REPLACE_EXISTING
                );
            }
        } finally {
            Files.deleteIfExists(arquivoTemporario);
        }

        // Registra a movimentação após atualizar o estoque.
        String registro = codigo + ";" + quantidade
            + System.lineSeparator();

        Files.write(
            arquivoMovimentacoes,
            registro.getBytes(StandardCharsets.UTF_8),
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );

        ultimaMovimentacao = codigo;

        return true;
    }

    /**
     * Valida o código informado pelo usuário.
     *
     * @param codigo código que será validado
     * @throws IllegalArgumentException se o código for nulo ou vazio
     */
    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "O código do produto não pode ser nulo ou vazio."
            );
        }
    }

    /**
     * Valida a estrutura e a quantidade de uma linha do arquivo CSV.
     *
     * @param linha registro que será analisado
     * @return colunas do registro validado
     * @throws IOException se a linha estiver incompleta ou possuir
     *         quantidade inválida
     */
    private String[] validarLinha(String linha) throws IOException {
        String[] colunas = linha.split(";", -1);

        if (colunas.length != 2 || colunas[0].trim().isEmpty()) {
            throw new IOException(
                "Registro inválido no arquivo de estoque: " + linha
            );
        }

        try {
            int quantidade = Integer.parseInt(colunas[1]);

            if (quantidade < 0) {
                throw new IOException(
                    "Quantidade negativa encontrada no estoque."
                );
            }
        } catch (NumberFormatException e) {
            throw new IOException(
                "Quantidade inválida no arquivo de estoque: " + linha,
                e
            );
        }

        return colunas;
    }

    /**
     * Retorna o código do produto da última saída registrada com sucesso.
     *
     * @return código da última movimentação ou string vazia
     */
    public String getUltimaMovimentacao() {
        return ultimaMovimentacao;
    }
}
