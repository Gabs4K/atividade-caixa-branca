
package javaapplication1;

import java.io.File;
import java.io.FileWriter;

public class TesteEstoqueArquivo {

    private static int total = 0;
    private static int passou = 0;
    private static int falhou = 0;

    public static void main(String[] args) throws Exception {

        System.out.println("TESTES DO CODIGO ORIGINAL");
        System.out.println("=========================");

        // CT01 - Arquivo vazio
        executar("CT01 - Arquivo vazio", () -> {
            criarEstoque("");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.consultarQuantidade("P01") == 0;
        });

        // CT02 - Produto existente
        executar("CT02 - Produto existente", () -> {
            criarEstoque("P01;10\nP02;25\nP03;8\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.consultarQuantidade("P01") == 10;
        });

        // CT03 - Produto existente na ultima linha
        executar("CT03 - Produto na ultima linha", () -> {
            criarEstoque("P01;10\nP02;25\nP03;8\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.consultarQuantidade("P03") == 8;
        });

        // CT04 - Produto inexistente
        executar("CT04 - Produto inexistente", () -> {
            criarEstoque("P01;10\nP02;25\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.consultarQuantidade("P99") == 0;
        });

        // CT05 - Saida menor que o estoque
        executar("CT05 - Saida valida", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();

            boolean resultado = e.registrarSaida("P01", 4);

            return resultado
                    && "P01".equals(e.getUltimaMovimentacao());
        });

        // CT06 - Saida igual ao estoque
        executar("CT06 - Saida igual ao estoque", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.registrarSaida("P01", 10);
        });

        // CT07 - Saida maior que o estoque
        executar("CT07 - Saida maior que o estoque", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return !e.registrarSaida("P01", 11);
        });

        // CT08 - Quantidade zero deve ser rejeitada
        executar("CT08 - Quantidade zero", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return !e.registrarSaida("P01", 0);
        });

        // CT09 - Quantidade negativa deve ser rejeitada
        executar("CT09 - Quantidade negativa", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return !e.registrarSaida("P01", -5);
        });

        // CT10 - Codigo vazio
        executar("CT10 - Codigo vazio", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.consultarQuantidade("") == 0;
        });

        // CT11 - Codigo nulo
        executar("CT11 - Codigo nulo", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();
            return e.consultarQuantidade(null) == 0;
        });

        // CT12 - Estoque nao deve ficar negativo nem ser ignorado
        executar("CT12 - Estoque deve refletir a saida", () -> {
            criarEstoque("P01;10\n");
            EstoqueArquivo e = new EstoqueArquivo();

            boolean registrada = e.registrarSaida("P01", 4);
            int restante = e.consultarQuantidade("P01");

            return registrada && restante == 6;
        });

        // CT13 - Arquivo de estoque ausente
        executar("CT13 - Arquivo ausente deve ser identificado", () -> {
            File arquivo = new File("estoque.csv");

            if (arquivo.exists() && !arquivo.delete()) {
                throw new Exception(
                        "Nao foi possivel remover estoque.csv");
            }

            EstoqueArquivo e = new EstoqueArquivo();

            // O original retorna 0 e nao informa a falha.
            // O teste reprova esse comportamento silencioso.
            return e.consultarQuantidade("P01") != 0;
        });

        // CT14 - Linha sem a quantidade
        executar("CT14 - Linha CSV malformada", () -> {
            criarEstoque("P01\n");
            EstoqueArquivo e = new EstoqueArquivo();

            // O teste espera que a entrada invalida
            // seja tratada sem uma excecao inesperada.
            e.consultarQuantidade("P01");
            return true;
        });

        // CT15 - Quantidade nao numerica
        executar("CT15 - Quantidade nao numerica", () -> {
            criarEstoque("P01;abc\n");
            EstoqueArquivo e = new EstoqueArquivo();

            e.consultarQuantidade("P01");
            return true;
        });

        System.out.println("\n========== RESUMO ==========");
        System.out.println("Total: " + total);
        System.out.println("Passaram: " + passou);
        System.out.println("Falharam: " + falhou);
        System.out.println("============================");

        // Restaurar um estoque de exemplo ao terminar.
        criarEstoque("P01;10\nP02;25\nP03;8\n");
    }

    private static void criarEstoque(String conteudo)
            throws Exception {

        try (FileWriter escritor =
                new FileWriter("estoque.csv")) {
            escritor.write(conteudo);
        }
    }

    private static void executar(
            String nome, CasoTeste teste) {

        total++;

        try {
            boolean resultado = teste.executar();

            if (resultado) {
                passou++;
                System.out.println("[PASSOU] " + nome);
            } else {
                falhou++;
                System.out.println("[FALHOU] " + nome);
            }

        } catch (Exception e) {
            falhou++;
            System.out.println("[FALHOU] " + nome);
            System.out.println("  Excecao: "
                    + e.getClass().getSimpleName()
                    + " - " + e.getMessage());
        }
    }

    private interface CasoTeste {
        boolean executar() throws Exception;
    }
}
