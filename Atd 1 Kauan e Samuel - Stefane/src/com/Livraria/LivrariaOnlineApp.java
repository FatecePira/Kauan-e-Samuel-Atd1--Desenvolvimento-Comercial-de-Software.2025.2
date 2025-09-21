package com.Livraria;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.Livraria.Service.CarrinhoDeCompras;
import com.Livraria.Service.CatalogoLivros;
import com.Livraria.Service.GeradorRelatorios;
import com.Livraria.Service.GerenciadorUsuarios;
import com.Livraria.modal.Administrador;
import com.Livraria.modal.CategoriaLivro;
import com.Livraria.modal.Cliente;
import com.Livraria.modal.Livro;

/**
 * Classe principal da aplicação da Livraria Online.
 * Fornece uma interface de linha de comando para interação com o usuário.
 */
public class LivrariaOnlineApp {

    private static Scanner scanner = new Scanner(System.in);
    private static CatalogoLivros catalogoLivros = CatalogoLivros.getInstance();
    private static GerenciadorUsuarios gerenciadorUsuarios = GerenciadorUsuarios.getInstance();
    private static GeradorRelatorios geradorRelatorios = new GeradorRelatorios(catalogoLivros, gerenciadorUsuarios);

    public static void main(String[] args) {
        System.out.println("Bem-vindo à Livraria Online!");
        exibirMenuPrincipal();
    }

    /**
     * Exibe o menu principal do sistema (antes do login).
     */
    private static void exibirMenuPrincipal() {
        int opcao;
        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Fazer Login");
            System.out.println("2. Cadastrar Cliente");
            System.out.println("3. Listar Livros");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer do scanner

                switch (opcao) {
                    case 1:
                        fazerLogin();
                        break;
                    case 2:
                        cadastrarCliente();
                        break;
                    case 3:
                        listarTodosLivros();
                        break;
                    case 0:
                        System.out.println("Obrigado por usar a Livraria Online! Até mais!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = -1; 
            }

        } while (opcao != 0 && gerenciadorUsuarios.getUsuarioLogado() == null); // Continua no menu principal até logar
                                                                                // ou sair

        // Após o login, direciona para o menu específico
        if (gerenciadorUsuarios.getUsuarioLogado() != null) {
            if (gerenciadorUsuarios.isUsuarioLogadoCliente()) {
                exibirMenuCliente((Cliente) gerenciadorUsuarios.getUsuarioLogado());
            } else if (gerenciadorUsuarios.isUsuarioLogadoAdministrador()) {
                exibirMenuAdministrador((Administrador) gerenciadorUsuarios.getUsuarioLogado());
            }
        }
    }

    /**
     * Exibe o menu para um cliente logado.
     *
     * @param cliente O cliente logado.
     */

    private static void exibirMenuCliente(Cliente cliente) {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras(); 
        int opcao;
        do {
            System.out.println("\n--- MENU DO CLIENTE (" + cliente.getNome() + ") ---");
            System.out.println("1. Ver Catálogo de Livros");
            System.out.println("2. Buscar Livro por Título");
            System.out.println("3. Buscar Livro por Autor");
            System.out.println("4. Buscar Livro por Categoria");
            System.out.println("5. Adicionar Livro ao Carrinho");
            System.out.println("6. Ver Carrinho (" + carrinho.getQuantidadeItens() + " itens)");
            System.out.println("7. Remover Livro do Carrinho");
            System.out.println("8. Finalizar Compra");
            System.out.println("9. Ver Histórico de Compras");
            System.out.println("0. Fazer Logout");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        listarTodosLivros();
                        break;
                    case 2:
                        buscarLivroPorTitulo();
                        break;
                    case 3:
                        buscarLivroPorAutor();
                        break;
                    case 4:
                        buscarLivroPorCategoria();
                        break;
                    case 5:
                        adicionarLivroAoCarrinho(carrinho);
                        break;
                    case 6:
                        carrinho.exibirCarrinho();
                        break;
                    case 7:
                        removerLivroDoCarrinho(carrinho);
                        break;
                    case 8:
                        finalizarCompra(cliente, carrinho);
                        break;
                    case 9:
                        exibirHistoricoCompras(cliente);
                        break;
                    case 0:
                        gerenciadorUsuarios.fazerLogout();
                        exibirMenuPrincipal();
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = -1;
            }

        } while (opcao != 0);
    }

    /**
     * Exibe o menu para um administrador logado.
     *
     * @param administrador O administrador logado.
     */
    private static void exibirMenuAdministrador(Administrador administrador) {
        int opcao;
        do {
            System.out.println("\n--- MENU DO ADMINISTRADOR (" + administrador.getNome() + ") ---");
            System.out.println("1. Ver Catálogo de Livros");
            System.out.println("2. Adicionar Novo Livro");
            System.out.println("3. Remover Livro por ID");
            System.out.println("4. Atualizar Estoque de Livro");
            System.out.println("5. Ver Todos os Clientes");
            System.out.println("6. Gerar Relatório de Livros Mais Vendidos");
            System.out.println("7. Gerar Relatório de Clientes que Mais Compraram");
            System.out.println("8. Gerar Relatório de Estoque de Livros");
            System.out.println("9. Cadastrar Novo Administrador");
            System.out.println("0. Fazer Logout");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        listarTodosLivros();
                        break;
                    case 2:
                        adicionarNovoLivro();
                        break;
                    case 3:
                        removerLivro();
                        break;
                    case 4:
                        atualizarEstoqueLivro();
                        break;
                    case 5:
                        listarTodosClientes();
                        break;
                    case 6:
                        geradorRelatorios.gerarRelatorioLivrosMaisVendidos();
                        break;
                    case 7:
                        geradorRelatorios.gerarRelatorioClientesQueMaisCompraram();
                        break;
                    case 8:
                        geradorRelatorios.gerarRelatorioEstoqueLivros();
                        break;
                    case 9:
                        cadastrarAdministrador();
                        break;
                    case 0:
                        gerenciadorUsuarios.fazerLogout();
                        exibirMenuPrincipal();
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = -1;
            }

        } while (opcao != 0);
    }

    /**
     * Realiza o processo de login.
     */
    private static void fazerLogin() {
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        gerenciadorUsuarios.fazerLogin(email, senha);
    }

    /**
     * Permite o cadastro de um novo cliente.
     */
    private static void cadastrarCliente() {
        System.out.println("\n--- CADASTRO DE CLIENTE ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Cliente novoCliente = new Cliente(nome, email, cpf, senha);
        gerenciadorUsuarios.adicionarUsuario(novoCliente);
    }

    /**
     * Lista todos os livros disponíveis no catálogo.
     */
    private static void listarTodosLivros() {
        System.out.println("\n--- CATÁLOGO DE LIVROS ---");
        List<Livro> livros = catalogoLivros.getTodosLivros();
        if (livros.isEmpty()) {
            System.out.println("O catálogo está vazio.");
            return;
        }
        livros.forEach(System.out::println);
        System.out.println("---------------------------");
    }

    /**
     * Busca um livro por título.
     */
    private static void buscarLivroPorTitulo() {
        System.out.print("Digite o título (ou parte) do livro: ");
        String titulo = scanner.nextLine();
        List<Livro> resultados = catalogoLivros.buscarPorTitulo(titulo);
        if (resultados.isEmpty()) {
            System.out.println("Nenhum livro encontrado com este título.");
        } else {
            System.out.println("\n--- RESULTADOS DA BUSCA POR TÍTULO ---");
            resultados.forEach(System.out::println);
            System.out.println("-------------------------------------");
        }
    }

    /**
     * Busca um livro por autor.
     */
    private static void buscarLivroPorAutor() {
        System.out.print("Digite o autor (ou parte) do livro: ");
        String autor = scanner.nextLine();
        List<Livro> resultados = catalogoLivros.buscarPorAutor(autor);
        if (resultados.isEmpty()) {
            System.out.println("Nenhum livro encontrado com este autor.");
        } else {
            System.out.println("\n--- RESULTADOS DA BUSCA POR AUTOR ---");
            resultados.forEach(System.out::println);
            System.out.println("-----------------------------------");
        }
    }

    /**
     * Busca um livro por categoria.
     */
    private static void buscarLivroPorCategoria() {
        System.out.println("Categorias disponíveis:");
        for (CategoriaLivro cat : CategoriaLivro.values()) {
            System.out.println("- " + cat);
        }
        System.out.print("Digite a categoria do livro: ");
        String categoriaStr = scanner.nextLine().toUpperCase();
        try {
            CategoriaLivro categoria = CategoriaLivro.valueOf(categoriaStr);
            List<Livro> resultados = catalogoLivros.buscarPorCategoria(categoria);
            if (resultados.isEmpty()) {
                System.out.println("Nenhum livro encontrado na categoria '" + categoria + "'.");
            } else {
                System.out.println("\n--- RESULTADOS DA BUSCA POR CATEGORIA (" + categoria + ") ---");
                resultados.forEach(System.out::println);
                System.out.println("--------------------------------------------------");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Categoria inválida. Por favor, escolha uma das categorias listadas.");
        }
    }

    /**
     * Adiciona um livro ao carrinho de compras do cliente.
     *
     * @param carrinho O carrinho de compras do cliente atual.
     */
    private static void adicionarLivroAoCarrinho(CarrinhoDeCompras carrinho) {
        System.out.print("Digite o ID do livro que deseja adicionar: ");
        try {
            int idLivro = scanner.nextInt();
            System.out.print("Digite a quantidade: ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            Optional<Livro> livroOpt = catalogoLivros.buscarLivroPorId(idLivro);
            if (livroOpt.isPresent()) {
                carrinho.adicionarLivro(livroOpt.get(), quantidade);
            } else {
                System.out.println("Livro com ID " + idLivro + " não encontrado.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite números para ID e quantidade.");
            scanner.nextLine();
        }
    }

    /**
     * Remove um livro do carrinho de compras do cliente.
     *
     * @param carrinho O carrinho de compras do cliente atual.
     */
    private static void removerLivroDoCarrinho(CarrinhoDeCompras carrinho) {
        if (carrinho.getItens().isEmpty()) {
            System.out.println("Seu carrinho está vazio.");
            return;
        }
        carrinho.exibirCarrinho();
        System.out.print("Digite o ID do livro que deseja remover: ");
        try {
            int idLivro = scanner.nextInt();
            scanner.nextLine();

            Optional<Livro> livroOpt = catalogoLivros.buscarLivroPorId(idLivro);
            if (livroOpt.isPresent()) {
                System.out.print("Remover quantas unidades? (Digite 0 para remover todos): ");
                int quantidadeRemover = scanner.nextInt();
                scanner.nextLine();
                carrinho.removerLivro(livroOpt.get(), quantidadeRemover);
            } else {
                System.out.println("Livro com ID " + idLivro + " não encontrado no catálogo.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número para o ID.");
            scanner.nextLine();
        }
    }

    /**
     * Finaliza a compra do cliente.
     *
     * @param cliente  O cliente que está realizando a compra.
     * @param carrinho O carrinho de compras a ser finalizado.
     */
    private static void finalizarCompra(Cliente cliente, CarrinhoDeCompras carrinho) {
        if (carrinho.getItens().isEmpty()) {
            System.out.println("Não é possível finalizar uma compra com o carrinho vazio.");
            return;
        }

        System.out.println("Você está prestes a finalizar sua compra.");
        carrinho.exibirCarrinho();
        System.out.print("Confirmar compra? (s/n): ");
        String confirmacao = scanner.nextLine();

        if (confirmacao.equalsIgnoreCase("s")) {
            if (carrinho.finalizarCompra(cliente)) {
                System.out.println("Compra finalizada com sucesso!");
                // O carrinho é esvaziado automaticamente após a finalização
            } else {
                System.out.println("Falha ao finalizar a compra. Verifique o estoque.");
            }
        } else {
            System.out.println("Compra cancelada.");
        }
    }

    /**
     * Exibe o histórico de compras de um cliente.
     *
     * @param cliente O cliente cujo histórico será exibido.
     */
    private static void exibirHistoricoCompras(Cliente cliente) {
        System.out.println("\n--- HISTÓRICO DE COMPRAS DE " + cliente.getNome().toUpperCase() + " ---");
        List<com.Livraria.modal.Compra> historico = cliente.getHistoricoDeCompras();
        if (historico.isEmpty()) {
            System.out.println("Você ainda não realizou nenhuma compra.");
            return;
        }
        historico.forEach(System.out::println);
        System.out.println("Total gasto: R$" + String.format("%.2f", cliente.calcularTotalGasto()));
        System.out.println("-------------------------------------------------");
    }

    // --- Métodos exclusivos do Administrador ---

    /**
     * Permite ao administrador adicionar um novo livro ao catálogo.
     */
    private static void adicionarNovoLivro() {
        System.out.println("\n--- ADICIONAR NOVO LIVRO ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        BigDecimal preco = null;
        while (preco == null) {
            System.out.print("Preço: R$");
            try {
                preco = new BigDecimal(scanner.nextLine());
                if (preco.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Preço deve ser maior que zero.");
                    preco = null;
                }
            } catch (NumberFormatException e) {
                System.out.println("Preço inválido. Use o formato 00.00");
            }
        }

        CategoriaLivro categoria = null;
        while (categoria == null) {
            System.out.println("Categorias disponíveis: " + java.util.Arrays.toString(CategoriaLivro.values()));
            System.out.print("Categoria: ");
            String categoriaStr = scanner.nextLine().toUpperCase();
            try {
                categoria = CategoriaLivro.valueOf(categoriaStr);
            } catch (IllegalArgumentException e) {
                System.out.println("Categoria inválida. Tente novamente.");
            }
        }

        int estoque = -1;
        while (estoque < 0) {
            System.out.print("Quantidade em estoque: ");
            try {
                estoque = scanner.nextInt();
                scanner.nextLine();
                if (estoque < 0) {
                    System.out.println("Estoque não pode ser negativo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                scanner.nextLine();
                estoque = -1;
            }
        }

        Livro novoLivro = new Livro(titulo, autor, preco, categoria, estoque);
        catalogoLivros.adicionarLivro(novoLivro);
        System.out.println("Livro adicionado com sucesso!");
    }

    /**
     * Permite ao administrador remover um livro do catálogo pelo ID.
     */
    private static void removerLivro() {
        System.out.print("Digite o ID do livro a ser removido: ");
        try {
            int idLivro = scanner.nextInt();
            scanner.nextLine();
            catalogoLivros.removerLivro(idLivro);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            scanner.nextLine();
        }
    }

    /**
     * Permite ao administrador atualizar a quantidade em estoque de um livro.
     */
    private static void atualizarEstoqueLivro() {
        System.out.print("Digite o ID do livro para atualizar o estoque: ");
        try {
            int idLivro = scanner.nextInt();
            scanner.nextLine();

            Optional<Livro> livroOpt = catalogoLivros.buscarLivroPorId(idLivro);
            if (livroOpt.isPresent()) {
                Livro livro = livroOpt.get();
                System.out
                        .println("Livro: " + livro.getTitulo() + " | Estoque atual: " + livro.getQuantidadeEmEstoque());
                System.out.print("Digite a nova quantidade em estoque: ");
                int novoEstoque = scanner.nextInt();
                scanner.nextLine();

                if (novoEstoque >= 0) {
                    livro.setQuantidadeEmEstoque(novoEstoque);
                    System.out.println(
                            "Estoque do livro '" + livro.getTitulo() + "' atualizado para " + novoEstoque + ".");
                } else {
                    System.out.println("A quantidade em estoque não pode ser negativa.");
                }
            } else {
                System.out.println("Livro com ID " + idLivro + " não encontrado.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite números inteiros.");
            scanner.nextLine();
        }
    }

    /**
     * Lista todos os clientes cadastrados no sistema.
     */
    private static void listarTodosClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        List<Cliente> clientes = gerenciadorUsuarios.getTodosClientes();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        clientes.forEach(System.out::println);
        System.out.println("-------------------------");
    }

    private static void cadastrarAdministrador() {
        System.out.println("\n--- CADASTRO DE NOVO ADMINISTRADOR ---");
        System.out.print("Para confirmar sua identidade, digite sua senha de administrador atual: ");
        String senhaConfirmacao = scanner.nextLine();

        // Pega o admin logado e verifica se a senha confere
        if (gerenciadorUsuarios.getUsuarioLogado().getSenha().equals(senhaConfirmacao)) {

            System.out.println("Autenticação confirmada. Prossiga com o cadastro do novo admin.");

            System.out.print("Nome do novo administrador: ");
            String nome = scanner.nextLine();

            System.out.print("E-mail do novo administrador: ");
            String email = scanner.nextLine();

            System.out.print("Senha para o novo administrador: ");
            String senha = scanner.nextLine();

            // A classe Administrador precisa de um CPF no construtor.
            // Podemos usar um valor padrão ou pedir um.
            System.out.print("CPF para o novo administrador (pode ser fictício): ");
            String cpf = scanner.nextLine();

            // Crie o novo administrador (verifique se os parâmetros do construtor batem)
            Administrador novoAdmin = new Administrador(nome, email, cpf, senha);

            // Adiciona o novo usuário usando o gerenciador
            gerenciadorUsuarios.adicionarUsuario(novoAdmin);

        } else {
            System.out.println("Senha incorreta. Operação de cadastro cancelada.");
        }
    }

}