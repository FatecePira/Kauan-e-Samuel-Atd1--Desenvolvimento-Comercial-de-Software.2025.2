package com.Livraria.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.Livraria.modal.ItemCarrinho;
import com.Livraria.modal.Livro;

/**
 * Representa o carrinho de compras de um cliente.
 * Permite adicionar, remover e atualizar itens, além de calcular o total.
 */
public class CarrinhoDeCompras {
    private List<ItemCarrinho> itens;

    public CarrinhoDeCompras() {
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

        if (livro.getQuantidadeEmEstoque() < quantidade) {
            System.out.println("Erro: Estoque insuficiente para o livro '" + livro.getTitulo() + "'. Disponível: "
                    + livro.getQuantidadeEmEstoque());
            return false;
        }

        Optional<ItemCarrinho> itemExistente = itens.stream()
                .filter(item -> item.getLivro().equals(livro))
                .findFirst();

        if (itemExistente.isPresent()) {
            ItemCarrinho item = itemExistente.get();
            item.setQuantidade(item.getQuantidade() + quantidade);
        } else {
            itens.add(new ItemCarrinho(livro, quantidade));
        }
        return true;
    }

    // Remove um livro do carrinho
    public void removerLivro(Livro livro, int quantidadeRemover) {
        // Se quantidadeRemover == 0, remove todos os itens desse livro
        // Caso contrário, remove apenas a quantidade especificada
        for (java.util.Iterator<ItemCarrinho> it = getItens().iterator(); it.hasNext();) {
            ItemCarrinho item = it.next();
            if (item.getLivro().equals(livro)) {
                if (quantidadeRemover == 0 || quantidadeRemover >= item.getQuantidade()) {
                    it.remove();
                } else {
                    item.setQuantidade(item.getQuantidade() - quantidadeRemover);
                }
                break;
            }
        }
    }

    public int getQuantidadeItens() {
        return itens.stream().mapToInt(ItemCarrinho::getQuantidade).sum();
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public void exibirCarrinho() {
        if (getItens().isEmpty()) {
            System.out.println("Seu carrinho está vazio.");
            return;
        }
        System.out.println("\n--- ITENS DO CARRINHO ---");
        getItens().forEach(item -> {
            Livro livro = item.getLivro();
            int quantidade = item.getQuantidade();
            System.out.println("Livro: " + livro.getTitulo() + " | Quantidade: " + quantidade + " | Preço unitário: R$"
                    + livro.getPreco());
        });
        System.out.println("-------------------------");
    }

    /**
     * Finaliza a compra, verificando estoque, registrando a transação,
     * atualizando o estoque dos livros e limpando o carrinho.
     *
     * @param cliente O cliente que está realizando a compra.
     * @return true se a compra foi bem-sucedida, false caso contrário.
     */
    public boolean finalizarCompra(com.Livraria.modal.Cliente cliente) {
        if (this.itens.isEmpty()) {
            System.out.println("Erro: Carrinho vazio.");
            return false;
        }

        // 1. Verificar o estoque de TODOS os itens ANTES de processar
        for (ItemCarrinho item : this.itens) {
            if (item.getLivro().getQuantidadeEmEstoque() < item.getQuantidade()) {
                System.out.println("Erro de estoque! O livro '" + item.getLivro().getTitulo() + "' não tem "
                        + item.getQuantidade() + " unidades disponíveis.");
                return false; // Aborta a compra
            }
        }

        // 2. Calcular o valor total da compra
        java.math.BigDecimal valorTotal = java.math.BigDecimal.ZERO;
        for (ItemCarrinho item : this.itens) {
            java.math.BigDecimal precoDoItem = item.getLivro().getPreco();
            java.math.BigDecimal quantidadeDoItem = new java.math.BigDecimal(item.getQuantidade());
            valorTotal = valorTotal.add(precoDoItem.multiply(quantidadeDoItem));
        }

        // 3. Criar um registro da Compra
        // Criamos uma cópia da lista de itens para o histórico não ser afetado ao
        // limpar o carrinho
        com.Livraria.modal.Compra novaCompra = new com.Livraria.modal.Compra(cliente, new ArrayList<>(this.itens),
                valorTotal);

        // 4. Atualizar o estoque dos livros
        for (ItemCarrinho item : this.itens) {
            Livro livroComprado = item.getLivro();
            int estoqueAtual = livroComprado.getQuantidadeEmEstoque();
            livroComprado.setQuantidadeEmEstoque(estoqueAtual - item.getQuantidade());
        }

        // 5. Adicionar a compra ao histórico do cliente
        cliente.adicionarCompraAoHistorico(novaCompra);

        // 6. Esvaziar o carrinho
        this.itens.clear();

        // Se chegou até aqui, a compra foi um sucesso
        return true;
    }
}
