package com.Livraria.modal;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa um livro no catálogo da livraria.
 * Aplica encapsulamento para seus atributos.
 */
public class Livro {
    private String titulo;
    private String autor;
    private BigDecimal preco;
    private CategoriaLivro categoria;
    private int quantidadeEmEstoque;
    private int id; // Identificador único para cada livro

    private static int nextId = 1; // Gerador de IDs automáticos

    /**
     * Construtor para criar uma nova instância de Livro.
     *
     * @param titulo O título do livro.
     * @param autor O autor do livro.
     * @param preco O preço unitário do livro.
     * @param categoria A categoria do livro (ex: FICCAO, PROGRAMACAO).
     * @param quantidadeEmEstoque A quantidade disponível em estoque.
     */
    public Livro(String titulo, String autor, BigDecimal preco, CategoriaLivro categoria, int quantidadeEmEstoque) {
        this.id = nextId++;
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.categoria = categoria;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    // Getters para todos os atributos
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public CategoriaLivro getCategoria() {
        return categoria;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    // Setter para quantidadeEmEstoque, pois pode ser alterado após compras/reposições
    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque >= 0) {
            this.quantidadeEmEstoque = quantidadeEmEstoque;
        } else {
            System.err.println("Erro: A quantidade em estoque não pode ser negativa.");
        }
    }

    /**
     * Diminui a quantidade em estoque do livro.
     *
     * @param quantidade A quantidade a ser removida do estoque.
     * @return true se a quantidade foi removida com sucesso, false caso contrário (estoque insuficiente).
     */
    public boolean removerEstoque(int quantidade) {
        if (this.quantidadeEmEstoque >= quantidade) {
            this.quantidadeEmEstoque -= quantidade;
            return true;
        }
        return false;
    }

    /**
     * Aumenta a quantidade em estoque do livro.
     *
     * @param quantidade A quantidade a ser adicionada ao estoque.
     */
    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidadeEmEstoque += quantidade;
        }
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Título: '" + titulo + '\'' +
               " | Autor: '" + autor + '\'' +
               " | Preço: R$" + String.format("%.2f", preco) +
               " | Categoria: " + categoria +
               " | Estoque: " + quantidadeEmEstoque;
    }

    /**
     * Sobrescreve equals e hashCode para permitir comparações de Livros
     * baseadas em seu ID (identificador único).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return id == livro.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}