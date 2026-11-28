import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;


public class SistemaEstoque {

    private static Scanner scLoja = new Scanner(System.in);

    //Arquivos
    private static final String ARQ_PRODUTOS = "produtos.txt";
    private static final String ARQ_MOVIMENTACOES = "movimentacoes.txt";
    private static final String ARQ_REPOSICAO = "reposicao.txt";

    //Cabeçalhos
    private static final String CABECALHO_MOVIMENTACOES = "NUMERO;CODIGO_PRODUTO;TIPO;QUANTIDADE;SALDO_APOS";
    private static final String CABECALHO_PRODUTOS = "CODIGO;DESCRICAO;CATEGORIA;QUANTIDADE;PRECO;ESTOQUE_MINIMO;ATIVO";

    //limite maximo do produto (e suas categorias)
    private static final int MAX_PRODUTOS = 100;
    private static final String[] NOMES_CATEGORIAS = {"Elétrica", "Hidráulica", "Ferramentas", "Iluminação", "Diversos"};

    //arrays produto
    private static int[] codigos = new int[MAX_PRODUTOS];
    private static String[] descricoes = new String[MAX_PRODUTOS];
    private static int[] categorias = new int[MAX_PRODUTOS];
    private static int[] quantidades = new int[MAX_PRODUTOS];
    private static double[] precos = new double[MAX_PRODUTOS];
    private static int[] estoquesMinimos = new int[MAX_PRODUTOS];
    private static boolean[] ativos = new boolean[MAX_PRODUTOS];
    private static int qtdProdutos = 0;

    //matriz de movimentação coluna 0 é entrada, coluna 1 é venda, coluna 2 é perda, linhas são os produtos
    private static int[][] totaisMovimentados = new int[MAX_PRODUTOS][3];

    //limites do historico e os tipos de movimentação
    private static final int MAX_MOVIMENTACOES = 500;
    private static final String[] NOMES_TIPOS = {"Entrada", "Venda", "Perda/Avaria"};

    //array do historico
    private static int[] movCodigoProduto = new int[MAX_MOVIMENTACOES];
    private static int[] movTipo = new int[MAX_MOVIMENTACOES]; // esses tipos são a entrada, venda e perda
    private static int[] movQuantidade = new int[MAX_MOVIMENTACOES];
    private static int[] movSaldoApos = new int[MAX_MOVIMENTACOES];
    private static int qtdMovimentacoes = 0;

    public static void main(String[] args) {
        carregarDados();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();

            if (opcao == 1) {
                limparTela();
                cadastrarProduto();
                pausar();

            } else if (opcao == 2) {
                limparTela();
                alterarProduto();
                pausar();

            } else if (opcao == 3) {
                limparTela();
                inativarProduto();
                pausar();

            } else if (opcao == 4) {
                limparTela();
                listarProdutos();
                pausar();

            } else if (opcao == 5) {
                limparTela();
                consultarProduto();
                pausar();

            } else if (opcao == 6) {
                limparTela();
                pesquisarPorCategoria();
                pausar();

            } else if (opcao == 7) {
                limparTela();
                registrarEntrada();
                pausar();

            } else if (opcao == 8) {
                limparTela();
                registrarSaida(2);      // 2 é venda
                pausar();

            } else if (opcao == 9) {
                limparTela();
                registrarSaida(3);      // 3 é perda/avaria, produto danificado basicamente
                pausar();

            } else if (opcao == 10) {
                limparTela();
                exibirHistorico();
                pausar();

            } else if (opcao == 11) {
                limparTela();
                relatorioEstoqueMinimo();
                pausar();

            } else if (opcao == 12) {
                limparTela();
                relatorioValorEstoque();
                pausar();

            } else if (opcao == 13) {
                limparTela();
                relatorioMovimentacoes();
                pausar();

            } else if (opcao == 14) {
                limparTela();
                exportarReposicao();
                pausar();

            } else if (opcao != 0) {
                limparTela();
                System.out.println("Opção inválida.");
                pausar();

            }

        } while (opcao != 0);

        System.out.println("Salvando dados...");
        salvarDados();
        fecharSistema();
    }

    // ---------- Menu ----------

    private static void exibirMenu() {
        System.out.println();
        System.out.println("=========== ELÉTRICA BOM PREÇO - CONTROLE DE ESTOQUE ===========");
        System.out.println(" CADASTRO              1 - Cadastrar produto");
        System.out.println("                       2 - Alterar produto");
        System.out.println("                       3 - Inativar produto");
        System.out.println(" CONSULTAS             4 - Listar produtos");
        System.out.println("                       5 - Consultar produto por código");
        System.out.println("                       6 - Pesquisar produtos por categoria");
        System.out.println(" MOVIMENTAÇÕES         7 - Registrar entrada de mercadoria");
        System.out.println("                       8 - Registrar saída por venda");
        System.out.println("                       9 - Registrar saída por perda/avaria");
        System.out.println("                      10 - Verificar Histórico de movimentações de um produto");
        System.out.println(" RELATÓRIOS           11 - Verificar Produtos abaixo do estoque mínimo");
        System.out.println("                      12 - Verificar Valor total em estoque");
        System.out.println("                      13 - Verificar Resumo de movimentações por produto");
        System.out.println(" ARQUIVOS             14 - Exportar lista de reposição (reposicao.txt)");
        System.out.println("                       0 - Sair");
        System.out.println("================================================================");
    }


    // ---------- Metodos ----------

    // ---------- Metodos que organizam dados ----------

    private static void carregarDados() {
        System.out.println("=== CARREGANDO DADOS ===");
        carregarProdutos();
        carregarMovimentacoes();
        verificarConsistencia();

    }

    private static void salvarDados() {
        salvarProdutos();

    }



    private static boolean salvarProdutos() {
        try (BufferedWriter bwSave = new BufferedWriter(new FileWriter(ARQ_PRODUTOS))) {

            bwSave.write(CABECALHO_PRODUTOS);
            bwSave.newLine();

            for (int i = 0; i < qtdProdutos; i++) {
                bwSave.write(codigos[i] + ";" + descricoes[i] + ";" + categorias[i] + ";" + quantidades[i] + ";" + precos[i] + ";" + estoquesMinimos[i] + ";" + ativos[i]);
                bwSave.newLine();
            }
            return true;

        } catch (IOException e) {
            System.out.println("ATENÇÃO: não foi possível gravar os dados no arquivo " + ARQ_PRODUTOS + " (" + e.getMessage() + "). Os dados permanecem apenas em memória.");
            return false;

        }
    }



    private static int carregarMovimentacoes() {
        int carregados = 0;
        int ignoradas = 0;
        int numeroLinha = 0;

        try (BufferedReader leitor = new BufferedReader(new FileReader(ARQ_MOVIMENTACOES))) {

            String linha;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;

                if (numeroLinha == 1) continue; //pula o cabeçalho

                if (linha.trim().isEmpty()) continue;

                if (qtdMovimentacoes >= MAX_MOVIMENTACOES) {
                    System.out.println("Capacidade máxima atingida. O restante do arquivo não foi carregado.");
                    break;

                }

                String[] informacoes = linha.split(";");

                if (informacoes.length != 5) {
                    System.out.println(ARQ_MOVIMENTACOES + ": linha " + numeroLinha + " ignorada - quantidade de campos incorreta");
                    ignoradas++;
                    continue;

                }

                try {
                    Integer.parseInt(informacoes[0].trim());   // o número só precisa ser um número
                    int codigo = Integer.parseInt(informacoes[1].trim());
                    int tipo = Integer.parseInt(informacoes[2].trim());
                    int quantidade = Integer.parseInt(informacoes[3].trim());
                    int saldo = Integer.parseInt(informacoes[4].trim());

                    int indice = buscarCodigoProduto(codigo);

                    if (indice == -1) {
                        System.out.println(ARQ_MOVIMENTACOES + ": linha " + numeroLinha + " ignorada - produto " + codigo + " não existe em " + ARQ_PRODUTOS);
                        ignoradas++;
                        continue;

                    }

                    if (tipo < 1 || tipo > 3) {
                        System.out.println(ARQ_MOVIMENTACOES + ": linha " + numeroLinha + " ignorada - tipo fora da faixa (1 a 3): " + tipo);
                        ignoradas++;
                        continue;

                    }

                    if (quantidade < 1 || quantidade > 9999) {
                        System.out.println(ARQ_MOVIMENTACOES + ": linha " + numeroLinha + " ignorada - quantidade fora da faixa (1 a 9999): " + quantidade);
                        ignoradas++;
                        continue;

                    }

                    int m = qtdMovimentacoes;
                    movCodigoProduto[m] = codigo;
                    movTipo[m] = tipo;
                    movQuantidade[m] = quantidade;
                    movSaldoApos[m] = saldo;
                    qtdMovimentacoes++;

                    totaisMovimentados[indice][tipo - 1] += quantidade;

                    carregados++;

                } catch (NumberFormatException e) {
                    System.out.println(ARQ_MOVIMENTACOES + ": linha " + numeroLinha + " ignorada - número inválido");
                    ignoradas++;

                }
            }

            System.out.println(ARQ_MOVIMENTACOES + ": " + carregados + " registro(s) carregado(s), " + ignoradas + " linha(s) ignorada(s)");

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo " + ARQ_MOVIMENTACOES + " não encontrado. Iniciando com histórico vazio.");

        } catch (IOException e) {
            System.out.println("ATENÇÃO: erro ao ler " + ARQ_MOVIMENTACOES + ": " + e.getMessage());

        }
        return carregados;

    }



    private static int carregarProdutos() {
        int carregados = 0;
        int ignoradas = 0;
        int numeroLinha = 0;

        try (BufferedReader leitor = new BufferedReader(new FileReader(ARQ_PRODUTOS))) {

            String linha;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;

                if (numeroLinha == 1) continue; //feito pra pular a primeira linha (cabeçalho)

                if (linha.trim().isEmpty()) continue; //feito pra pular linhas vazias

                if (qtdProdutos >= MAX_PRODUTOS) {
                    System.out.println("Capacidade máxima atingida. O restante do arquivo não foi carregado.");
                    break;

                }

                String[] informacoes = linha.split(";");

                if (informacoes.length != 7) {
                    System.out.println(ARQ_PRODUTOS + ": linha " + numeroLinha + " ignorada - quantidade de campos incorreta");
                    ignoradas++;
                    continue;

                }

                try {
                    int codigo = Integer.parseInt(informacoes[0].trim());
                    String descricao = informacoes[1].trim();
                    int categoria = Integer.parseInt(informacoes[2].trim());
                    int quantidade = Integer.parseInt(informacoes[3].trim());
                    double preco = Double.parseDouble(informacoes[4].trim());
                    int minimo = Integer.parseInt(informacoes[5].trim());
                    String ativoTexto = informacoes[6].trim();

                    String motivo = motivoProdutoInvalido(codigo, descricao, categoria, quantidade, preco, minimo, ativoTexto);

                    if (motivo != null) {
                        System.out.println(ARQ_PRODUTOS + ": linha " + numeroLinha + " ignorada - " + motivo);
                        ignoradas++;
                        continue;

                    }

                    codigos[qtdProdutos] = codigo;
                    descricoes[qtdProdutos] = descricao;
                    categorias[qtdProdutos] = categoria;
                    quantidades[qtdProdutos] = quantidade;
                    precos[qtdProdutos] = preco;
                    estoquesMinimos[qtdProdutos] = minimo;
                    ativos[qtdProdutos] = Boolean.parseBoolean(ativoTexto);

                    qtdProdutos++;
                    carregados++;

                } catch (NumberFormatException e) {
                    System.out.println(ARQ_PRODUTOS + ": linha " + numeroLinha + " ignorada - número inválido");
                    ignoradas++;
                }
            }

            System.out.println(ARQ_PRODUTOS + ": " + carregados + " registro(s) carregado(s), " + ignoradas + " linha(s) ignorada(s)");

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo " + ARQ_PRODUTOS + " não encontrado. Iniciando com cadastro vazio.");
        } catch (IOException e) {
            System.out.println("ATENÇÃO: erro ao ler " + ARQ_PRODUTOS + ": " + e.getMessage());
        }

        return carregados;
    }

    // ----------------------------------------------------------------------------------------------------

    // ---------- Metodos de funções do programa (que fazem algo no caso) ----------


    private static void cadastrarProduto() {
        System.out.println("--- CADASTRAR PRODUTO ---");

        if (qtdProdutos >= MAX_PRODUTOS) {
            System.out.println("Capacidade máxima de produtos atingida. Cadastro cancelado.");
            return;

        }

        int codigo = lerInt("Código (1000 a 9999): ", 1000, 9999);

        if (buscarCodigoProduto(codigo) != -1) {
            System.out.println("Já existe um produto com o código " + codigo + ". Cadastro cancelado.");
            return;
        }

        String descricao = lerTexto("Descrição: ");

        exibirListaCategorias();

        int categoria = lerInt("Categoria: ", 1, 5);

        double preco = lerDouble("Preço unitário (R$): ", 0.01, 99999.99);
        int minimo = lerInt("Estoque mínimo: ", 0, 9999);

        
        codigos[qtdProdutos] = codigo;
        descricoes[qtdProdutos] = descricao;
        categorias[qtdProdutos] = categoria;
        quantidades[qtdProdutos] = 0;
        precos[qtdProdutos] = preco;
        estoquesMinimos[qtdProdutos] = minimo;
        ativos[qtdProdutos] = true;
        qtdProdutos++;

        boolean salvo = salvarProdutos();

        if (salvo) {
            System.out.println("Produto cadastrado com sucesso! Quantidade inicial: 0.");

        } else {
            System.out.println("Produto salvo em memoria. (não gravado no arquivo)");

        }
        

    }

    private static void alterarProduto() {
        System.out.println("--- ALTERAR PRODUTO ---");

        int i = buscarProdutoAtivo();
        if (i == -1) {
            return;

        }

        System.out.println("Dados atuais:");
        System.out.println("  Descrição ....: " + descricoes[i]);
        System.out.println("  Categoria ....: " + categorias[i] + " - " + nomeCategoria(categorias[i]));
        System.out.printf("  Preço ........: R$ %.2f%n", precos[i]);
        System.out.println("  Est. mínimo ..: " + estoquesMinimos[i]);
        System.out.println("(código e quantidade não podem ser alterados por esta opção)");
        System.out.println();

        String descricao = lerTexto("Nova descrição: ");

        exibirListaCategorias();

        int categoria = lerInt("Nova categoria: ", 1, 5);

        double preco = lerDouble("Novo preço unitário (R$): ", 0.01, 99999.99);
        int minimo = lerInt("Novo estoque mínimo: ", 0, 9999);

        descricoes[i] = descricao;
        categorias[i] = categoria;
        precos[i] = preco;
        estoquesMinimos[i] = minimo;

        if (salvarProdutos()) {
            System.out.println("Produto alterado com sucesso!");

        } else {
            System.out.println("Produto alterado apenas em memória (não gravado no arquivo).");

        }
    }

    private static void inativarProduto() {
        System.out.println("--- INATIVAR PRODUTO ---");

        int i = buscarProdutoAtivo();
        if (i == -1) {
            return;

        }

        if (quantidades[i] != 0) {
            System.out.println("ERRO: o produto possui " + quantidades[i] + " unidade(s) em estoque.");
            System.out.println("Só é possível inativar produtos com quantidade zero.");
            return;

        }

        System.out.println("Produto: " + descricoes[i]);

        if (!confirmar("Deseja inativar este produto?")) {
            System.out.println("Operação cancelada.");
            return;

        }

        ativos[i] = false;

        if (salvarProdutos()) {
            System.out.println("Produto inativado.");

        } else {
            System.out.println("Produto inativado apenas em memória (não gravado no arquivo).");

        }
    }

    

    private static void listarProdutos() {
        System.out.println("--- LISTA DE PRODUTOS ATIVOS ---");

        int total = 0;
        for (int i = 0; i < qtdProdutos; i++) {
            if (ativos[i]) {
                if (total == 0) {
                    exibirCabecalhoProdutos(); // no 0 ele vai exibir o cabeçalho

                }
                exibirLinhaProduto(i);
                total++;

            }
        }

        if (total == 0) {
            System.out.println("Nenhum registro cadastrado.");

        } else {
            System.out.println("Total de produtos ativos listados: " + total);

        }
        

    }

    

    private static void consultarProduto() {
        System.out.println("--- CONSULTAR PRODUTO ---");

        int i = buscarProdutoExistente();
        if (i == -1) {
            return;

        }

        System.out.println("Código           : " + codigos[i]);

        System.out.println("Descrição        : " + descricoes[i]);

        System.out.println("Categoria        : " + nomeCategoria(categorias[i]));

        System.out.printf("Preço unitário   : R$ %.2f%n", precos[i]);

        System.out.println("Quantidade       : " + quantidades[i] + "     Estoque mínimo: " + estoquesMinimos[i]);

        if (ativos[i]) {
            System.out.println("Cadastro         : ATIVO");

        } else {
            System.out.println("Cadastro         : INATIVO");

        }

        System.out.println("Situação estoque : " + situacaoEstoque(i));
        System.out.printf("Valor em estoque : R$ %.2f%n", quantidades[i] * precos[i]);
        System.out.println("Movimentado      : Entradas " + totaisMovimentados[i][0] + " | Vendas " + totaisMovimentados[i][1] + " | Perdas " + totaisMovimentados[i][2]);

        

    }

    
    private static void pesquisarPorCategoria() {
        System.out.println("--- PESQUISAR PRODUTOS POR CATEGORIA ---");
        exibirListaCategorias();

        int categoria = lerInt("Categoria: ", 1, 5);

        int total = 0;
        for (int i = 0; i < qtdProdutos; i++) {
            if (ativos[i] && categorias[i] == categoria) {
                if (total == 0) {
                    exibirCabecalhoProdutos();

                }
                exibirLinhaProduto(i);
                total++;

            }
        }

        if (total == 0) {
            System.out.println("Nenhum produto ativo nesta categoria.");

        } else {
            System.out.println("Produtos encontrados: " + total);

        }
        

    }



    private static void registrarEntrada() {
        System.out.println("--- REGISTRAR ENTRADA DE MERCADORIA ---");

        if (historicoCheio()) {
            return;
        }

        int i = buscarProdutoAtivo();
        if (i == -1) {
            return;
        }

        System.out.println("Produto: " + descricoes[i] + " | Saldo atual: " + quantidades[i]);
        int quantidade = lerInt("Quantidade recebida: ", 1, 9999);

        int saldoAnterior = quantidades[i];

        if (registrarMovimentacao(i, 1, quantidade)) {
            System.out.println("Entrada registrada (movimentação nº " + qtdMovimentacoes + "). Saldo anterior: " + saldoAnterior + " | Novo saldo: " + quantidades[i]);
        
        }
        

    }

    private static void registrarSaida(int tipo) {
        if (tipo == 2) {
            System.out.println("--- REGISTRAR SAÍDA POR VENDA ---");

        } else {
            System.out.println("--- REGISTRAR SAÍDA POR PERDA/AVARIA ---");

        }

        if (historicoCheio()) {
            return;

        }

        int i = buscarProdutoAtivo();
        if (i == -1) {
            return;

        }

        System.out.println("Produto: " + descricoes[i] + " | Saldo atual: " + quantidades[i]);

        if (quantidades[i] == 0) {
            System.out.println("ERRO: o produto está sem estoque. Operação não registrada.");
            return;

        }

        int quantidade;
        if (tipo == 2) {
            quantidade = lerInt("Quantidade vendida: ", 1, 9999);

        } else {
            quantidade = lerInt("Quantidade perdida: ", 1, 9999);

        }

        if (quantidade > quantidades[i]) {
            System.out.println("ERRO: quantidade solicitada (" + quantidade + ") maior que a disponível (" + quantidades[i] + ").");
            System.out.println("Operação não registrada.");
            return;

        }

        int saldoAnterior = quantidades[i];

        if (registrarMovimentacao(i, tipo, quantidade)) {
            double valor = quantidade * precos[i];

            if (tipo == 2) {
                System.out.printf("Venda registrada (movimentação nº %d). Valor da venda: R$ %.2f%n", qtdMovimentacoes, valor);

            } else {
                System.out.printf("Perda registrada (movimentação nº %d). Prejuízo: R$ %.2f%n", qtdMovimentacoes, valor);

            }
            System.out.println("Saldo anterior: " + saldoAnterior + " | Novo saldo: " + quantidades[i]);

            if (situacaoEstoque(i).equals("ZERADO")) {
                System.out.println("*** ALERTA: produto ZERADO. Providenciar reposição. ***");

            } else if (situacaoEstoque(i).equals("ABAIXO DO MÍNIMO")) {
                System.out.println("*** ALERTA: produto ABAIXO DO MÍNIMO (mínimo " + estoquesMinimos[i] + "). Providenciar reposição. ***");

            }
        }
    }

    private static void exibirHistorico() {
        System.out.println("--- HISTÓRICO DE MOVIMENTAÇÕES ---");

        int i = buscarProdutoExistente();
        if (i == -1) {
            return;

        }

        if (ativos[i]) {
            System.out.println("Produto: " + codigos[i] + " - " + descricoes[i]);

        } else {
            System.out.println("Produto: " + codigos[i] + " - " + descricoes[i] + " (INATIVO)");

        }

        int total = 0;
        for (int m = 0; m < qtdMovimentacoes; m++) {
            if (movCodigoProduto[m] == codigos[i]) {
                if (total == 0) {
                    System.out.printf("%-6s %-14s %10s %12s%n", "Nº", "Tipo", "Quantidade", "Saldo após");

                }
                System.out.printf("%-6d %-14s %10d %12d%n", m + 1, NOMES_TIPOS[movTipo[m] - 1], movQuantidade[m], movSaldoApos[m]);
                total++;

            }
        }

        if (total == 0) {
            System.out.println("Nenhuma movimentação registrada para este produto.");

        } else {
            System.out.println("Total de movimentações: " + total);

        }
    }

    private static void relatorioEstoqueMinimo() {
        System.out.println("--- PRODUTOS ABAIXO DO ESTOQUE MÍNIMO ---");

        int total = 0;
        for (int i = 0; i < qtdProdutos; i++) {
            if (precisaReposicao(i)) {
                if (total == 0) {
                    System.out.printf("%-7s %-30s %5s %7s  %-17s %8s%n", "Código", "Descrição", "Qtd", "Mínimo", "Situação", "Sugestão");

                }
                System.out.printf("%-7d %-30s %5d %7d  %-17s %8d%n", codigos[i], descricoes[i], quantidades[i], estoquesMinimos[i], situacaoEstoque(i), sugestaoReposicao(i));
                total++;

            }
        }

        if (total == 0) {
            System.out.println("Todos os produtos estão com estoque adequado.");

        } else {
            System.out.println("Produtos que necessitam de reposição: " + total);

        }
    }

    private static void relatorioValorEstoque() {
        System.out.println("--- VALOR TOTAL EM ESTOQUE ---");

        double[] valorPorCategoria = new double[NOMES_CATEGORIAS.length];
        double valorTotal = 0;
        int total = 0;

        for (int i = 0; i < qtdProdutos; i++) {
            if (ativos[i]) {
                if (total == 0) {
                    System.out.printf("%-7s %-30s %5s %11s %12s%n", "Código", "Descrição", "Qtd", "Preço (R$)", "Valor (R$)");

                }

                double valor = quantidades[i] * precos[i];

                System.out.printf("%-7d %-30s %5d %11.2f %12.2f%n", codigos[i], descricoes[i], quantidades[i], precos[i], valor);

                valorPorCategoria[categorias[i] - 1] += valor;
                valorTotal += valor;
                total++;

            }
        }

        if (total == 0) {
            System.out.println("Nenhum registro cadastrado.");
            return;

        }

        System.out.println();
        System.out.println("Totais por categoria:");

        for (int c = 0; c < NOMES_CATEGORIAS.length; c++) {
            System.out.printf("  %-13s R$ %10.2f%n", NOMES_CATEGORIAS[c], valorPorCategoria[c]);

        }

        System.out.printf("%nVALOR TOTAL DO ESTOQUE: R$ %.2f%n", valorTotal);
    }

    private static void relatorioMovimentacoes() {
        System.out.println("--- RESUMO DE MOVIMENTAÇÕES POR PRODUTO ---");

        int somaEntradas = 0;
        int somaVendas = 0;
        int somaPerdas = 0;
        int somaQuantidades = 0;
        int indiceMaisVendido = -1;
        int indiceMaiorPerda = -1;
        int total = 0;

        for (int i = 0; i < qtdProdutos; i++) {
            if (ativos[i]) {
                if (total == 0) {
                    System.out.printf("%-7s %-30s %9s %8s %8s %10s%n", "Código", "Descrição", "Entradas", "Vendidos", "Perdidos", "Qtd atual");

                }

                System.out.printf("%-7d %-30s %9d %8d %8d %10d%n", codigos[i], descricoes[i], totaisMovimentados[i][0], totaisMovimentados[i][1], totaisMovimentados[i][2], quantidades[i]);

                somaEntradas += totaisMovimentados[i][0];
                somaVendas += totaisMovimentados[i][1];
                somaPerdas += totaisMovimentados[i][2];
                somaQuantidades += quantidades[i];

                if (totaisMovimentados[i][1] > 0) {
                    if (indiceMaisVendido == -1 || totaisMovimentados[i][1] > totaisMovimentados[indiceMaisVendido][1]) {
                        indiceMaisVendido = i;

                    }
                }

                if (totaisMovimentados[i][2] > 0) {
                    if (indiceMaiorPerda == -1 || totaisMovimentados[i][2] > totaisMovimentados[indiceMaiorPerda][2]) {
                        indiceMaiorPerda = i;

                    }
                }

                total++;

            }
        }

        if (total == 0) {
            System.out.println("Nenhum registro cadastrado.");
            return;

        }

        System.out.printf("%-7s %-30s %9d %8d %8d %10d%n", "", "TOTAIS", somaEntradas, somaVendas, somaPerdas, somaQuantidades);
        System.out.println();

        if (indiceMaisVendido == -1) {
            System.out.println("Produto mais vendido: não houve vendas registradas.");

        } else {
            System.out.println("Produto mais vendido: " + codigos[indiceMaisVendido] + " - " + descricoes[indiceMaisVendido] + " (" + totaisMovimentados[indiceMaisVendido][1] + " unidades)");

        }

        if (indiceMaiorPerda == -1) {
            System.out.println("Produto com maior perda: não houve perdas registradas.");

        } else {
            System.out.println("Produto com maior perda: " + codigos[indiceMaiorPerda] + " - " + descricoes[indiceMaiorPerda] + " (" + totaisMovimentados[indiceMaiorPerda][2] + " unidades)");

        }
    }

    private static void exportarReposicao() {
        System.out.println("--- EXPORTAR LISTA DE REPOSIÇÃO ---");

        // Verifica se tem produtos pra repor
        int total = 0;
        for (int i = 0; i < qtdProdutos; i++) {
            if (precisaReposicao(i)) {
                total++;

            }
        }

        // se n tiver ele n gera o arquivo
        if (total == 0) {
            System.out.println("Todos os produtos estão com estoque adequado. Arquivo não gerado.");
            return;

        }

        // caso contrario aqui ele escreve o arquivo
        try (BufferedWriter bwRepo = new BufferedWriter(new FileWriter(ARQ_REPOSICAO))) {

            int unidadesSugeridas = 0;

            bwRepo.write("LISTA DE REPOSIÇÃO - ELÉTRICA BOM PREÇO");
            bwRepo.newLine();
            bwRepo.write(String.format("%-7s %-30s %-12s %5s %7s %9s", "Código", "Descrição", "Categoria", "Qtd", "Mínimo", "Sugestão"));
            bwRepo.newLine();

            for (int i = 0; i < qtdProdutos; i++) {
                if (precisaReposicao(i)) {
                    bwRepo.write(String.format("%-7d %-30s %-12s %5d %7d %9d", codigos[i], descricoes[i], nomeCategoria(categorias[i]), quantidades[i], estoquesMinimos[i], sugestaoReposicao(i)));
                    bwRepo.newLine();

                    unidadesSugeridas += sugestaoReposicao(i);

                }
            }

            bwRepo.write("Total de unidades sugeridas: " + unidadesSugeridas);
            bwRepo.newLine();

            System.out.println("Lista de reposição exportada para " + ARQ_REPOSICAO + " (" + total + " produtos).");

        } catch (IOException e) {
            System.out.println("ATENÇÃO: não foi possível gravar o arquivo " + ARQ_REPOSICAO + " (" + e.getMessage() + ").");

        }
    }



    // ---------- Metodos utilitarios (maioria de verificação pra n repetir toda hora) ----------

    private static boolean confirmar(String mensagem) {
        while (true) {
            System.out.print(mensagem + " Confirma (S/N)? ");
            String resposta = scLoja.nextLine().trim();

            if (resposta.equalsIgnoreCase("S")) {
                return true;

            } else if (resposta.equalsIgnoreCase("N")) {
                return false;

            } else {
                System.out.println("Responda S ou N.");

            }
        }
    }

    // lê a opções, se o texto digitado for por exemplo ABC ele vai falar q a opção é invalida
    private static int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        String texto = scLoja.nextLine().trim();
        try {
            return Integer.parseInt(texto);

        } catch (NumberFormatException e) {
            return -1;

        }
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scLoja.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Esse trecho não pode ser vazio!");

            } else if (texto.contains(";")) {
                System.out.println("Não use ';' no texto!");

            } else {
                return texto;

            }
        }
    }

    private static int lerInt(String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scLoja.nextLine().trim());

                if (valor >= min && valor <= max) {
                    return valor;

                } else {
                    System.out.println("Valor invalido, digite entre " + min + " e " + max);

                }

            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro!");

            }
        }
    }

    private static double lerDouble(String mensagem, double min, double max) {
        while (true) {
            System.out.print(mensagem);
            try {
                double valor = Double.parseDouble(scLoja.nextLine().trim().replace(",", "."));

                if (valor >= min && valor <= max) {
                    return valor;

                } else {
                    System.out.println("Valor inválido, digite entre " + min + " e " + max);

                }
                

            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido (ex: 5,99)!");
                
            }
        }
    }


    
    private static int buscarProdutoExistente() {
        int codigo = lerInt("Código do produto (1000 a 9999): ", 1000, 9999);
        int indice = buscarCodigoProduto(codigo);

        if (indice == -1) {
            System.out.println("Produto não encontrado.");
        }
        return indice;

    }

    private static int buscarProdutoAtivo() {
        int indice = buscarProdutoExistente();
        if (indice == -1) {
            
            return -1;

        }
        if (!ativos[indice]) {
            System.out.println("Atenção: o produto " + codigos[indice] + " não esta mais ativo no sistema");
            
            return -1;

        } else {
            return indice;

        }
    }

    private static int buscarCodigoProduto(int codigo) {
        for (int i = 0; i < qtdProdutos; i++) {
            if (codigos[i] == codigo) {
                return i;

            }
        }
        return -1;

    }

    private static void exibirListaCategorias() {
        System.out.println("Categorias:");

        for (int c = 0; c < NOMES_CATEGORIAS.length; c++) {
            System.out.println((c + 1) + " - " + NOMES_CATEGORIAS[c]);

        }
    }

    private static void exibirCabecalhoProdutos() {
        System.out.printf("%-7s %-30s %-12s %5s %11s %7s  %s%n", "Código", "Descrição", "Categoria", "Qtd", "Preço (R$)", "Mínimo", "Situação");

    }



    private static void exibirLinhaProduto(int i) {
        System.out.printf("%-7d %-30s %-12s %5d %11.2f %7d  %s%n", codigos[i], descricoes[i], nomeCategoria(categorias[i]), quantidades[i], precos[i], estoquesMinimos[i], situacaoEstoque(i));

    }

    

    private static String situacaoEstoque(int indice) {
        if (quantidades[indice] == 0) {
            return "ZERADO";

        } else if (quantidades[indice] < estoquesMinimos[indice]) {
            return "ABAIXO DO MÍNIMO";

        } else {
            return "NORMAL";

        }
    }

    private static boolean historicoCheio() {
        if (qtdMovimentacoes >= MAX_MOVIMENTACOES) {
            System.out.println("ERRO: o histórico de movimentações está cheio (" + MAX_MOVIMENTACOES + "). Movimentação não realizada.");
            
            return true;
        }
        return false;
    }

    
    private static boolean registrarMovimentacao(int indice, int tipo, int quantidade) {
        if (historicoCheio()) {
            return false;
        }

        if (tipo == 1) {
            quantidades[indice] += quantidade;    // entrada soma
        } else {
            quantidades[indice] -= quantidade;    // venda e perda subtraem
        }

        int m = qtdMovimentacoes;                 // próxima posição livre do histórico
        movCodigoProduto[m] = codigos[indice];
        movTipo[m] = tipo;
        movQuantidade[m] = quantidade;
        movSaldoApos[m] = quantidades[indice];
        qtdMovimentacoes++;

        totaisMovimentados[indice][tipo - 1] += quantidade;   // matriz

        anexarMovimentacao(m);
        salvarProdutos();
        return true;
    }


    
    private static boolean anexarMovimentacao(int m) {
        boolean arquivoExiste = new File(ARQ_MOVIMENTACOES).exists();

        try (BufferedWriter bwHist = new BufferedWriter(new FileWriter(ARQ_MOVIMENTACOES, true))) {

            if (!arquivoExiste) {
                bwHist.write(CABECALHO_MOVIMENTACOES);
                bwHist.newLine();

            }

            bwHist.write((m + 1) + ";" + movCodigoProduto[m] + ";" + movTipo[m] + ";" + movQuantidade[m] + ";" + movSaldoApos[m]);
            bwHist.newLine();
            return true;

        } catch (IOException e) {
            System.out.println("ATENÇÃO: não foi possível gravar os dados no arquivo " + ARQ_MOVIMENTACOES + " (" + e.getMessage() + "). Os dados permanecem apenas em memória.");
            return false;

        }
    }


    
    private static int sugestaoReposicao(int indice) {
        int sugestao = 2 * estoquesMinimos[indice] - quantidades[indice];

        if (sugestao <= 0) {
            return 0;

        }
        return sugestao;

    }

    // Pega produto ativo que esta abaixo do normal
    private static boolean precisaReposicao(int indice) {
        return ativos[indice] && !situacaoEstoque(indice).equals("NORMAL");

    }

    
    private static String motivoProdutoInvalido(int codigo, String descricao, int categoria, int quantidade, double preco, int minimo, String ativoTexto) {
        if (codigo < 1000 || codigo > 9999) {
            return "código fora da faixa (1000 a 9999): " + codigo;

        }

        if (buscarCodigoProduto(codigo) != -1) {
            return "código duplicado: " + codigo;

        }

        if (descricao.isEmpty()) {
            return "descrição vazia";

        }

        if (categoria < 1 || categoria > 5) {
            return "categoria fora da faixa (1 a 5): " + categoria;

        }

        if (quantidade < 0) {
            return "quantidade negativa: " + quantidade;

        }

        if (!(preco >= 0.01 && preco <= 99999.99)) {
            return "preço fora da faixa (0,01 a 99999,99): " + preco;

        }

        if (minimo < 0 || minimo > 9999) {
            return "estoque mínimo fora da faixa (0 a 9999): " + minimo;

        }

        if (!ativoTexto.equalsIgnoreCase("true") && !ativoTexto.equalsIgnoreCase("false")) {
            return "situação inválida (use true ou false): " + ativoTexto;

        }

        return null;

    }

    private static void verificarConsistencia() {
        int inconsistencias = 0;

        for (int i = 0; i < qtdProdutos; i++) {
            int calculada = totaisMovimentados[i][0] - totaisMovimentados[i][1] - totaisMovimentados[i][2];

            if (calculada != quantidades[i]) {
                System.out.println("Inconsistência (RN15): produto " + codigos[i] + " - quantidade no arquivo: " + quantidades[i] + "; pelo histórico: " + calculada + " (entradas " + totaisMovimentados[i][0] + " - vendas " + totaisMovimentados[i][1] + " - perdas " + totaisMovimentados[i][2] + "). Prevalece a quantidade do arquivo.");
                inconsistencias++;

            }
        }

        if (inconsistencias == 0) {
            System.out.println("Verificação de consistência (RN15): nenhuma inconsistência encontrada.");

        } else {
            System.out.println("Verificação de consistência (RN15): " + inconsistencias + " inconsistência(s) encontrada(s).");

        }
    }

    private static String nomeCategoria(int categoria) {
        return NOMES_CATEGORIAS[categoria - 1];
    
    }

    //Controle da tela

    private static void fecharSistema() {
        System.out.println("Sistema fechado.");
        pausar();

    }

    private static void limparTela() {
        System.out.println("\n".repeat(150));

    }

    private static void pausar() {
        System.out.println("\nPressione ENTER para continuar");
        scLoja.nextLine();
        limparTela();

    }
}