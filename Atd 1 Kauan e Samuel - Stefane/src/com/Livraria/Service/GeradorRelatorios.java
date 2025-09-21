package com.Livraria.Service;

import com.Livraria.modal.Cliente;
import com.Livraria.modal.Compra;
import com.Livraria.modal.ItemCarrinho;
import com.Livraria.modal.Livro;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Representa o carrinho de compras de um cliente.
 * Permite adicionar, remover e atualizar itens, além de calcular o total.
 */
public class GeradorRelatorios {
    private List<ItemCarrinho> itens;

    private CatalogoLivros catalogoLivros;
    private GerenciadorUsuarios gerenciadorUsuarios;

    public GeradorRelatorios() {
        this.itens = new ArrayList<>();
    }

    /**
     * Adiciona um livro ao carrinho. Se o livro já existe, a quantidade é
     * atualizada.
     * Verifica a disponibilidade em estoque.
     *
     * @param livro      O livro a ser adicionado.
     * @param quantidade A quantidade a ser adicionada.
     * @return true se o livro foi adicionado/atualizado com sucesso, false caso
     *         contrário.
     */
    public boolean adicionarLivro(Livro livro, int quantidade) {
        if (livro == null || quantidade <= 0) {
            System.out.println("Erro: Livro inválido ou quantidade menor ou igual a zero.");
            return false;
        }

        // Verifica se o livro já está no carrinho
        Optional<ItemCarrinho> itemExistenteOpt = itens.stream()
                .filter(item -> item.getLivro().equals(livro))
                .findFirst();

        if (itemExistenteOpt.isPresent()) {
            ItemCarrinho itemExistente = itemExistenteOpt.get();
            int novaQuantidadeTotal = itemExistente.getQuantidade() + quantidade;

            if (livro.getQuantidadeEmEstoque() < novaQuantidadeTotal) {
                System.out.println("Erro: Estoque insuficiente para o livro '" + livro.getTitulo() + "'. Disponível: "
                        + livro.getQuantidadeEmEstoque() + ", no carrinho: " + itemExistente.getQuantidade());
                return false;
            }
            itemExistente.setQuantidade(novaQuantidadeTotal);
            System.out.println("Quantidade do livro '" + livro.getTitulo() + "' atualizada para " + novaQuantidadeTotal
                    + " no carrinho.");
        } else {
            if (livro.getQuantidadeEmEstoque() < quantidade) {
                System.out.println("Erro: Estoque insuficiente para o livro '" + livro.getTitulo() + "'. Disponível: "
                        + livro.getQuantidadeEmEstoque());
                return false;
            }
            itens.add(new ItemCarrinho(livro, quantidade));
            System.out.println("Livro '" + livro.getTitulo() + "' adicionado ao carrinho (x" + quantidade + ").");
        }
        return true;
    }

    /**
     * Remove uma quantidade específica de um livro do carrinho.
     * Se a quantidade for 0 ou maior que a quantidade existente, remove o item
     * completamente.
     *
     * @param livro      O livro a ser removido.
     * @param quantidade A quantidade a ser removida.
     * @return true se o livro foi removido/quantidade atualizada, false caso
     *         contrário.
     */
    public boolean removerLivro(Livro livro, int quantidade) {
        if (livro == null) {
            System.out.println("Erro: Livro inválido.");
            return false;
        }

        Optional<ItemCarrinho> itemExistenteOpt = itens.stream()
                .filter(item -> item.getLivro().equals(livro))
                .findFirst();

        if (itemExistenteOpt.isPresent()) {
            ItemCarrinho itemExistente = itemExistenteOpt.get();
            if (quantidade >= itemExistente
                    .getQuantidade() || quantidade <= 0) {
                itens.remove(itemExistente);
                System.out.println("Livro '" + livro.getTitulo() + "' removido do carrinho.");
            } else {
                itemExistente.setQuantidade(itemExistente.getQuantidade() - quantidade);
                System.out.println("Quantidade do livro '" + livro.getTitulo() + "' reduzida para "
                        + itemExistente.getQuantidade() + " no carrinho.");
            }
            return true;
        } else {
            System.out.println("Erro: Livro '" + livro.getTitulo() + "' não encontrado no carrinho.");
            return false;
        }
    }

    public GeradorRelatorios(CatalogoLivros catalogoLivros, GerenciadorUsuarios gerenciadorUsuarios) {
        this.catalogoLivros = catalogoLivros;
        this.gerenciadorUsuarios = gerenciadorUsuarios;
        this.itens = new ArrayList<>();
    }

    /**
     * Gera um relatório dos livros mais vendidos.
     */
    public void gerarRelatorioLivrosMaisVendidos() {
        // Obtenha a instância do gerenciador para acessar os dados
        GerenciadorUsuarios gerenciadorUsuarios = GerenciadorUsuarios.getInstance();
        List<Cliente> todosOsClientes = gerenciadorUsuarios.getTodosClientes();

        // 1. AGREGAR DADOS: Usaremos um Map para contar as vendas de cada livro.
        // A chave é o Livro, o valor é a quantidade total vendida.
        Map<Livro, Integer> contagemDeVendas = new HashMap<>();

        // Itere por cada cliente para ver seu histórico de compras
        for (Cliente cliente : todosOsClientes) {
            // Itere por cada compra no histórico do cliente
            for (Compra compra : cliente.getHistoricoDeCompras()) {
                // Itere por cada item dentro daquela compra
                for (ItemCarrinho item : compra.getItensComprados()) {
                    Livro livro = item.getLivro();
                    int quantidadeVendida = item.getQuantidade();

                    // Adiciona a quantidade vendida à contagem total daquele livro.
                    // O getOrDefault é uma forma segura de somar: se o livro ainda não
                    // está no mapa, ele começa com 0 e soma a quantidade.
                    contagemDeVendas.put(livro, contagemDeVendas.getOrDefault(livro, 0) + quantidadeVendida);
                }
            }
        }

        // Verifica se houve alguma venda antes de prosseguir
        if (contagemDeVendas.isEmpty()) {
            System.out.println("\nNenhuma venda registrada para gerar o relatório de livros mais vendidos.");
            return;
        }

        // 2. ORDENAR DADOS: Agora vamos ordenar os resultados.
        // Um Map não pode ser ordenado diretamente, então convertemos suas entradas
        // para uma Lista.
        List<Map.Entry<Livro, Integer>> listaParaOrdenar = new ArrayList<>(contagemDeVendas.entrySet());

        // Ordena a lista em ordem decrescente com base no valor (a quantidade vendida).
        listaParaOrdenar.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        // 3. EXIBIR RELATÓRIO: Mostra os resultados de forma formatada.
        System.out.println("\n--- RELATÓRIO: LIVROS MAIS VENDIDOS ---");

        int limite = Math.min(listaParaOrdenar.size(), 10); // Mostra o Top 10 ou menos, se houver menos livros vendidos

        for (int i = 0; i < limite; i++) {
            Map.Entry<Livro, Integer> entrada = listaParaOrdenar.get(i);
            Livro livro = entrada.getKey();
            Integer quantidade = entrada.getValue();

            System.out.printf("%d. Título: %s | Autor: %s | Unidades Vendidas: %d\n",
                    (i + 1),
                    livro.getTitulo(),
                    livro.getAutor(),
                    quantidade);
        }
        System.out.println("----------------------------------------");
    }

    public void gerarRelatorioClientesQueMaisCompraram() {

        GerenciadorUsuarios gerenciadorUsuarios = GerenciadorUsuarios.getInstance();
        List<Cliente> clientes = gerenciadorUsuarios.getTodosClientes();

        if (clientes.isEmpty()) {
            System.out.println("Não há clientes cadastrados para gerar relatório.");
            return;
        }

        List<Cliente> clientesOrdenaveis = new ArrayList<>(clientes);

        clientesOrdenaveis.sort(Comparator.comparing(Cliente::calcularTotalGasto).reversed());

        System.out.println("\n--- RELATÓRIO: CLIENTES QUE MAIS COMPRARAM ---");

        int limite = Math.min(clientesOrdenaveis.size(), 5);

        for (int i = 0; i < limite; i++) {
            Cliente cliente = clientesOrdenaveis.get(i);
            System.out.printf("%d. %s - Total Gasto: R$%.2f\n",
                    (i + 1),
                    cliente.getNome(),
                    cliente.calcularTotalGasto());
        }
        System.out.println("----------------------------------------------");
    }

    // Removed duplicate constructor

    /**
     * Gera um relatório simples do estoque de livros.
     */
    public void gerarRelatorioEstoqueLivros() {
        System.out.println("\n--- RELATÓRIO DE ESTOQUE DE LIVROS ---");
        List<Livro> livros = catalogoLivros.getTodosLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro no catálogo.");
            return;
        }
        for (Livro livro : livros) {
            System.out.println("ID: " + livro.getId() +
                    " | Título: " + livro.getTitulo() +
                    " | Estoque: " + livro.getQuantidadeEmEstoque());
        }
        System.out.println("--------------------------------------");
    }

}
