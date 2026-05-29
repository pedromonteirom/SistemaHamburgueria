package main;

import factory.BebidaFactory;
import factory.HamburguerFactory;
import factory.ProdutoFactory;
import factory.SobremesaFactory;
import iterator.IngredienteEmAlertaIterator;
import iterator.IngredienteIterator;
import model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/**
 * Ponto de entrada do sistema Hamburgueria Diamantina.
 *
 * Responsabilidades do Main:
 *   - Exibir menus e capturar entrada via Scanner
 *   - Gerenciar login/cadastro antes de abrir o sistema
 *   - Delegar ações às listas e objetos do domínio
 *
 * Toda lógica de negócio está nas classes de model e factory.
 */
public class Main {

    // ── Listas em memória ─────────────────────────────────────────
    private static ArrayList<Usuario>     usuarios    = new ArrayList<>();
    private static ArrayList<Cliente>     clientes    = new ArrayList<>();
    private static ArrayList<Produto>     produtos    = new ArrayList<>();
    private static ArrayList<Pedido>      pedidos     = new ArrayList<>();
    private static ArrayList<Ingrediente> estoque     = new ArrayList<>();

    // ── Factories (Factory Method) ────────────────────────────────
    private static ProdutoFactory hamburguerFactory = new HamburguerFactory();
    private static ProdutoFactory bebidaFactory     = new BebidaFactory();
    private static ProdutoFactory sobremesaFactory  = new SobremesaFactory();

    // ── Controle de sessão ────────────────────────────────────────
    private static Usuario usuarioLogado = null;

    // ── Scanner único ──────────────────────────────────────────────
    private static Scanner scanner = new Scanner(System.in);

    // ── Contadores de ID ──────────────────────────────────────────
    private static int proximoIdProduto = 1;
    private static int proximoIdPedido  = 1;

    // ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        popularEstoque();    // carrega ingredientes de exemplo
        popularCatalogo();   // carrega produtos de exemplo via factories

        exibirBanner();
        menuAcesso();        // login/cadastro antes de tudo

        scanner.close();
    }

    // ══════════════════════════════════════════════════════════════
    //  TELA INICIAL — login e cadastro
    // ══════════════════════════════════════════════════════════════

    private static void menuAcesso() {
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n================================================");
            System.out.println("         BEM-VINDO — ACESSO AO SISTEMA");
            System.out.println("================================================");
            System.out.println("  1 - Cadastrar usuario");
            System.out.println("  2 - Fazer login");
            System.out.println("  0 - Sair");
            System.out.println("================================================");

            int opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1: cadastrarUsuario(); break;
                case 2:
                    if (fazerLogin()) {
                        menuPrincipal(); // abre o menu só após login
                    }
                    break;
                case 0:
                    rodando = false;
                    System.out.println("\nAte logo!");
                    break;
                default:
                    System.out.println("  Opcao invalida.");
            }
        }
    }

    private static void cadastrarUsuario() {
        System.out.println("\n--- CADASTRAR USUARIO ---");
        String nome  = lerTexto("Nome completo: ");
        String login = lerTexto("Login: ");
        String senha = lerTexto("Senha: ");

        // Verifica se o login já existe
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(login)) {
                System.out.println("  [ERRO] Login '" + login + "' ja esta em uso.");
                return;
            }
        }

        Usuario novo = new Usuario(nome, login, senha);
        usuarios.add(novo);
        System.out.println("  [OK] Usuario '" + login + "' cadastrado com sucesso!");
    }

    private static boolean fazerLogin() {
        System.out.println("\n--- LOGIN ---");
        String login = lerTexto("Login: ");
        String senha = lerTexto("Senha: ");

        for (Usuario u : usuarios) {
            if (u.autenticar(login, senha)) {
                usuarioLogado = u;
                System.out.println("  [OK] Bem-vindo, " + u.getNome() + "!");
                return true;
            }
        }

        System.out.println("  [ERRO] Login ou senha incorretos.");
        return false;
    }

    // ══════════════════════════════════════════════════════════════
    //  MENU PRINCIPAL — só acessível após login
    // ══════════════════════════════════════════════════════════════

    private static void menuPrincipal() {
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n================================================");
            System.out.println("  HAMBURGUERIA DIAMANTINA  |  " + usuarioLogado.getNome());
            System.out.println("================================================");
            System.out.println("  1 - Cadastrar hamburguer");
            System.out.println("  2 - Cadastrar bebida");
            System.out.println("  3 - Cadastrar sobremesa");
            System.out.println("  4 - Listar produtos do cardapio");
            System.out.println("  5 - Criar pedido");
            System.out.println("  6 - Exibir pedidos");
            System.out.println("  7 - Ver ingredientes (Iterator)");
            System.out.println("  8 - Cadastrar cliente");
            System.out.println("  9 - Listar clientes");
            System.out.println("  0 - Sair / Logout");
            System.out.println("================================================");

            int opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1: cadastrarHamburguer(); break;
                case 2: cadastrarBebida();     break;
                case 3: cadastrarSobremesa();  break;
                case 4: listarProdutos();      break;
                case 5: criarPedido();         break;
                case 6: exibirPedidos();       break;
                case 7: menuIterator();        break;
                case 8: cadastrarCliente();    break;
                case 9: listarClientes();      break;
                case 0:
                    rodando = false;
                    usuarioLogado = null;
                    System.out.println("  Logout realizado.");
                    break;
                default:
                    System.out.println("  Opcao invalida.");
            }
        }
    }

    // ══════════════════════════════════════════════════════════════
    //  PRODUTOS — Factory Method em ação
    // ══════════════════════════════════════════════════════════════

    private static void cadastrarHamburguer() {
        System.out.println("\n--- CADASTRAR HAMBURGUER ---");
        System.out.println("  [Factory Method: HamburguerFactory]");

        String nome      = lerTexto("Nome do hamburguer: ");
        String descricao = lerTexto("Descricao: ");
        double preco     = lerDouble("Preco (R$): ");
        String tipoPao   = lerTexto("Tipo do pao (ex: Brioche, Australiano): ");
        String tipoCarne = lerTexto("Tipo da carne (ex: Blend, Angus): ");

        // Factory Method: HamburguerFactory cria o Hamburguer com suas regras
        Produto p = hamburguerFactory.criarProduto(
                proximoIdProduto++, nome, descricao, preco, tipoPao, tipoCarne);
        produtos.add(p);

        System.out.println("  [OK] " + p);
    }

    private static void cadastrarBebida() {
        System.out.println("\n--- CADASTRAR BEBIDA ---");
        System.out.println("  [Factory Method: BebidaFactory]");

        String nome      = lerTexto("Nome da bebida: ");
        String descricao = lerTexto("Descricao: ");
        double preco     = lerDouble("Preco (R$): ");
        String tipo      = lerTexto("Tipo (ex: Refrigerante, Suco, Agua): ");
        String volume    = lerTexto("Volume em ml (ex: 350): ");

        Produto p = bebidaFactory.criarProduto(
                proximoIdProduto++, nome, descricao, preco, tipo, volume);
        produtos.add(p);

        System.out.println("  [OK] " + p);
    }

    private static void cadastrarSobremesa() {
        System.out.println("\n--- CADASTRAR SOBREMESA ---");
        System.out.println("  [Factory Method: SobremesaFactory]");

        String nome      = lerTexto("Nome da sobremesa: ");
        String descricao = lerTexto("Descricao: ");
        double preco     = lerDouble("Preco (R$): ");
        String tipo      = lerTexto("Tipo (ex: Milk-shake, Sorvete, Torta): ");
        String sabor     = lerTexto("Sabor (ex: Chocolate, Baunilha): ");

        Produto p = sobremesaFactory.criarProduto(
                proximoIdProduto++, nome, descricao, preco, tipo, sabor);
        produtos.add(p);

        System.out.println("  [OK] " + p);
    }

    private static void listarProdutos() {
        System.out.println("\n--- CARDAPIO ---");
        if (produtos.isEmpty()) {
            System.out.println("  Nenhum produto cadastrado.");
            return;
        }
        System.out.printf("  %-6s %-12s %-28s %s%n", "ID", "CATEGORIA", "NOME", "PRECO");
        System.out.println("  " + "-".repeat(60));
        for (Produto p : produtos) {
            System.out.printf("  %-6d %-12s %-28s R$ %.2f%n",
                    p.getId(), p.getCategoria(), p.getNome(), p.getPreco());
        }
        System.out.println("\n  Total de produtos: " + produtos.size()
                + "  (contador A=" + Produto.getTotalProdutosA()
                + ", B=" + Produto.getTotalProdutosB() + ")");
    }

    // ══════════════════════════════════════════════════════════════
    //  PEDIDOS
    // ══════════════════════════════════════════════════════════════

    private static void criarPedido() {
        System.out.println("\n--- CRIAR PEDIDO ---");

        if (clientes.isEmpty()) {
            System.out.println("  Nenhum cliente cadastrado. Cadastre um cliente primeiro (opcao 8).");
            return;
        }
        if (produtos.isEmpty()) {
            System.out.println("  Nenhum produto no cardapio.");
            return;
        }

        // Escolhe o cliente
        listarClientes();
        int idCliente = lerInt("ID do cliente: ");
        Cliente clienteSelecionado = null;
        for (Cliente c : clientes) {
            if (c.getId() == idCliente) { clienteSelecionado = c; break; }
        }
        if (clienteSelecionado == null) {
            System.out.println("  [ERRO] Cliente nao encontrado.");
            return;
        }

        // Forma de pagamento
        System.out.println("\nFormas de pagamento:");
        System.out.println("  1 - Dinheiro");
        System.out.println("  2 - Cartao de credito");
        System.out.println("  3 - Cartao de debito");
        System.out.println("  4 - Pix");
        int pgto = lerInt("Escolha (1-4): ");
        String[] formas = {"Dinheiro", "Cartao de Credito", "Cartao de Debito", "Pix"};
        String formaPagamento = (pgto >= 1 && pgto <= 4) ? formas[pgto - 1] : "Dinheiro";

        // Data e hora atuais
        String data    = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String horario = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));

        Pedido pedido = new Pedido(proximoIdPedido++, clienteSelecionado, formaPagamento, data, horario);

        // Adiciona itens ao pedido
        boolean adicionando = true;
        while (adicionando) {
            listarProdutos();
            System.out.println("  [0] Finalizar pedido");
            int idProd = lerInt("ID do produto (0 para finalizar): ");

            if (idProd == 0) {
                adicionando = false;
            } else {
                Produto prod = null;
                for (Produto p : produtos) {
                    if (p.getId() == idProd) { prod = p; break; }
                }
                if (prod == null) {
                    System.out.println("  [ERRO] Produto nao encontrado.");
                } else {
                    int qtd = lerInt("Quantidade: ");
                    pedido.adicionarItem(new ItemPedido(prod, qtd));
                    System.out.printf("  [OK] %dx %s adicionado. Subtotal: R$ %.2f%n",
                            qtd, prod.getNome(), pedido.getValorTotal());
                }
            }
        }

        if (pedido.getItens().isEmpty()) {
            System.out.println("  Pedido cancelado — nenhum item adicionado.");
            return;
        }

        pedido.setStatus("CONFIRMADO");
        pedidos.add(pedido);
        clienteSelecionado.setIdUltimoPedido(pedido.getId());

        System.out.println("\n  Pedido #" + pedido.getId() + " criado com sucesso!");
        System.out.println("  Total de pedidos criados: " + Pedido.getTotalPedidosCriados());

        // GeradorRecibo é responsável por formatar e exibir — Pedido só guarda os dados
        new GeradorRecibo(pedido).exibir();
    }

    private static void exibirPedidos() {
        System.out.println("\n--- PEDIDOS REGISTRADOS ---");
        if (pedidos.isEmpty()) {
            System.out.println("  Nenhum pedido registrado.");
            return;
        }
        for (Pedido p : pedidos) {
            System.out.println("  " + p);
        }
        System.out.println("\n  Total: " + pedidos.size() + " pedido(s).");
        System.out.println("  Instancias criadas (static): " + Pedido.getTotalPedidosCriados());
    }

    // ══════════════════════════════════════════════════════════════
    //  ITERATOR — ingredientes do estoque
    // ══════════════════════════════════════════════════════════════

    private static void menuIterator() {
        System.out.println("\n--- INGREDIENTES (ITERATOR) ---");
        System.out.println("  1 - Listar todos os ingredientes");
        System.out.println("  2 - Listar apenas ingredientes em alerta");
        int op = lerInt("Opcao: ");

        if (op == 1) {
            System.out.println("\n  Todos os ingredientes (via IngredienteIterator):");
            System.out.println("  " + "-".repeat(55));

            // Padrão Iterator em ação
            Iterator<Ingrediente> it = new IngredienteIterator(estoque);
            while (it.hasNext()) {
                Ingrediente ing = it.next();
                System.out.printf("  %-22s %.1f %-8s min:%.1f %s%n",
                        ing.getNome(), ing.getQuantidadeAtual(),
                        ing.getUnidadeMedida(), ing.getQuantidadeMinima(),
                        ing.emAlerta() ? "[ALERTA!]" : "");
            }

        } else if (op == 2) {
            System.out.println("\n  Ingredientes em ALERTA (via IngredienteEmAlertaIterator):");
            System.out.println("  " + "-".repeat(55));

            // Iterator especializado — já filtra automaticamente
            Iterator<Ingrediente> itAlerta = new IngredienteEmAlertaIterator(estoque);
            if (!itAlerta.hasNext()) {
                System.out.println("  Todos os ingredientes estao em nivel adequado.");
            }
            while (itAlerta.hasNext()) {
                Ingrediente ing = itAlerta.next();
                System.out.printf("  ⚠ %-22s %.1f %s (min: %.1f)%n",
                        ing.getNome(), ing.getQuantidadeAtual(),
                        ing.getUnidadeMedida(), ing.getQuantidadeMinima());
            }
        }
    }

    // ══════════════════════════════════════════════════════════════
    //  CLIENTES
    // ══════════════════════════════════════════════════════════════

    private static void cadastrarCliente() {
        System.out.println("\n--- CADASTRAR CLIENTE ---");
        String nome     = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String endereco = lerTexto("Endereco: ");

        Cliente c = new Cliente(nome, telefone, endereco);
        clientes.add(c);
        System.out.println("  [OK] Cliente cadastrado: " + c);
    }

    private static void listarClientes() {
        System.out.println("\n--- CLIENTES ---");
        if (clientes.isEmpty()) {
            System.out.println("  Nenhum cliente cadastrado.");
            return;
        }
        System.out.printf("  %-4s %-22s %-16s %s%n", "ID", "NOME", "TELEFONE", "ENDERECO");
        System.out.println("  " + "-".repeat(65));
        for (Cliente c : clientes) {
            System.out.printf("  %-4d %-22s %-16s %s%n",
                    c.getId(), c.getNome(), c.getTelefone(), c.getEndereco());
        }
    }

    // ══════════════════════════════════════════════════════════════
    //  DADOS DE EXEMPLO
    // ══════════════════════════════════════════════════════════════

    /** Pré-carrega o estoque com alguns ingredientes para demonstrar o Iterator. */
    private static void popularEstoque() {
        estoque.add(new Ingrediente(1, "Pao Brioche",    50,   10,  "unid"));
        estoque.add(new Ingrediente(2, "Hamburguer 180g", 4,    5,  "unid")); // alerta
        estoque.add(new Ingrediente(3, "Queijo Cheddar",  2.0,  0.5,"kg"));
        estoque.add(new Ingrediente(4, "Bacon",           0.2,  0.3,"kg"));   // alerta
        estoque.add(new Ingrediente(5, "Alface",          1.5,  0.5,"kg"));
        estoque.add(new Ingrediente(6, "Tomate",          1.2,  0.4,"kg"));
        estoque.add(new Ingrediente(7, "Refrigerante",   30,   10,  "lata"));
    }

    /** Pré-carrega o catálogo usando cada Factory. */
    private static void popularCatalogo() {
        // Hambúrgueres via HamburguerFactory
        produtos.add(hamburguerFactory.criarProduto(
                proximoIdProduto++, "X-Burguer Classico", "Classico da casa", 22.50, "Brioche", "Blend"));
        produtos.add(hamburguerFactory.criarProduto(
                proximoIdProduto++, "X-Bacon",            "Bacon artesanal",  26.00, "Australiano", "Angus"));
        produtos.add(hamburguerFactory.criarProduto(
                proximoIdProduto++, "X-Salada",           "Leve e saudavel",  21.00, "Integral", "Blend"));

        // Bebidas via BebidaFactory
        produtos.add(bebidaFactory.criarProduto(
                proximoIdProduto++, "Coca-Cola",    "Gelada",     6.00, "Refrigerante", "350"));
        produtos.add(bebidaFactory.criarProduto(
                proximoIdProduto++, "Suco Laranja", "Natural",    9.00, "Suco",         "400"));

        // Sobremesas via SobremesaFactory
        produtos.add(sobremesaFactory.criarProduto(
                proximoIdProduto++, "Milk-shake Choco", "Cremoso",  14.00, "Milk-shake", "Chocolate"));
        produtos.add(sobremesaFactory.criarProduto(
                proximoIdProduto++, "Brownie",           "Quentinho", 9.00, "Torta",     "Chocolate"));
    }

    // ══════════════════════════════════════════════════════════════
    //  UTILITÁRIOS
    // ══════════════════════════════════════════════════════════════

    private static void exibirBanner() {
        System.out.println("================================================");
        System.out.println("       HAMBURGUERIA DIAMANTINA — SISTEMA        ");
        System.out.println("       POO — 5 periodo Sistemas de Informacao   ");
        System.out.println("================================================");
    }

    /** Lê uma String não vazia do console. */
    private static String lerTexto(String prompt) {
        System.out.print("  " + prompt);
        String linha = scanner.nextLine().trim();
        while (linha.isEmpty()) {
            System.out.print("  (campo obrigatorio) " + prompt);
            linha = scanner.nextLine().trim();
        }
        return linha;
    }

    /** Lê um inteiro do console com tratamento de erro. */
    private static int lerInt(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Digite um numero inteiro valido.");
            }
        }
    }

    /** Lê um double do console com tratamento de erro. */
    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  Digite um valor numerico valido (ex: 12.50).");
            }
        }
    }
}
