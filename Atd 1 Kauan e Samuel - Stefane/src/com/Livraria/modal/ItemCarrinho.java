package com.Livraria.modal;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa um item dentro do carrinho de compras ou de uma compra finalizada.
 * Guarda o livro e a quantidade desejada.
 */
public class ItemCarrinho {
    private Livro livro;
    private int quantidade;

    /**
     * Construtor para um novo ItemCarrinho.
     *
     * @param livro O livro a ser adicionado.
     * @param quantidade A quantidade do livro.
     */
    public ItemCarrinho(Livro livro, int quantidade) {
        if (livro == null) {
            throw new IllegalArgumentException("O livro não pode ser nulo.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.livro = livro;
        this.quantidade = quantidade;
    }

    public Livro getLivro() {
        return livro;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Setter para quantidade (pode ser ajustado no carrinho)
    public void setQuantidade(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = quantidade;
        } else {
            System.err.println("Erro: A quantidade no carrinho deve ser maior que zero.");
        }
    }

    /**
     * Calcula o subtotal deste item (preço do livro * quantidade).
     *
     * @return O subtotal do item.
     */
    public BigDecimal getSubtotal() {
        return livro.getPreco().multiply(new BigDecimal(quantidade));
    }

    @Override
    public String toString() {
        return livro.getTitulo() + " (x" + quantidade + ") - R$" + String.format("%.2f", getSubtotal());
    }

    /**
     * Sobrescreve equals e hashCode para que dois ItemCarrinho sejam considerados iguais
     * se contiverem o mesmo livro (independentemente da quantidade).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarrinho that = (ItemCarrinho) o;
        return Objects.equals(livro, that.livro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(livro);
    }
}