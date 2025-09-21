package com.Livraria.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.Livraria.modal.CategoriaLivro;
import com.Livraria.modal.Livro;

/**
 * Gerencia o catálogo de livros da livraria.
 * Implementa o padrão Singleton para garantir uma única instância do catálogo.
 */
public class CatalogoLivros {
    private static CatalogoLivros instance; // Instância única do Singleton
    private List<Livro> livros;

    /**
     * Construtor privado para o padrão Singleton.
     */
    private CatalogoLivros() {
        this.livros = new ArrayList<>();
        adicionarLivrosIniciais();
    }

    /**
     * Retorna a única instância do CatalogoLivros.
     * Se a instância ainda não existe, uma nova é criada.
     *
     * @return A instância única do CatalogoLivros.
     */
    public static synchronized CatalogoLivros getInstance() {
        if (instance == null) {
            instance = new CatalogoLivros();
        }
        return instance;
    }

    /**
     * Adiciona um livro ao catálogo.
     *
     * @param livro O livro a ser adicionado.
     */
    public void adicionarLivro(Livro livro) {
        if (livro != null) {
            // Verifica se um livro com o mesmo ID já existe para evitar duplicatas,
            // embora o ID seja gerado automaticamente, é uma boa prática.
            if (!livros.contains(livro)) {
                this.livros.add(livro);
                System.out.println("Livro '" + livro.getTitulo() + "' adicionado ao catálogo.");
            } else {
                System.out.println("Livro '" + livro.getTitulo() + "' já existe no catálogo.");
            }
        }
    }

    /**
     * Remove um livro do catálogo pelo seu ID.
     *
     * @param idLivro O ID do livro a ser removido.
     * @return true se o livro foi removido, false caso contrário.
     */
    public boolean removerLivro(int idLivro) {
        Optional<Livro> livroParaRemover = livros.stream()
                                                .filter(l -> l.getId() == idLivro)
                                                .findFirst();
        if (livroParaRemover.isPresent()) {
            livros.remove(livroParaRemover.get());
            System.out.println("Livro '" + livroParaRemover.get().getTitulo() + "' removido do catálogo.");
            return true;
        }
        System.out.println("Livro com ID " + idLivro + " não encontrado para remoção.");
        return false;
    }

    /**
     * Busca um livro pelo seu ID.
     *
     * @param idLivro O ID do livro.
     * @return Um Optional contendo o livro, se encontrado; Optional.empty() caso contrário.
     */
    public Optional<Livro> buscarLivroPorId(int idLivro) {
        return livros.stream()
                     .filter(l -> l.getId() == idLivro)
                     .findFirst();
    }

    /**
     * Busca livros por título (case-insensitive e parcial).
     *
     * @param titulo O título (ou parte dele) a ser buscado.
     * @return Uma lista de livros que correspondem à busca.
     */
    public List<Livro> buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String tituloLowerCase = titulo.toLowerCase();
        return livros.stream()
                     .filter(l -> l.getTitulo().toLowerCase().contains(tituloLowerCase))
                     .collect(Collectors.toList());
    }

    /**
     * Busca livros por autor (case-insensitive e parcial).
     *
     * @param autor O autor (ou parte dele) a ser buscado.
     * @return Uma lista de livros que correspondem à busca.
     */
    public List<Livro> buscarPorAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String autorLowerCase = autor.toLowerCase();
        return livros.stream()
                     .filter(l -> l.getAutor().toLowerCase().contains(autorLowerCase))
                     .collect(Collectors.toList());
    }

    /**
     * Busca livros por categoria.
     *
     * @param categoria A categoria a ser buscada.
     * @return Uma lista de livros que pertencem à categoria.
     */
    public List<Livro> buscarPorCategoria(CategoriaLivro categoria) {
        if (categoria == null) {
            return Collections.emptyList();
        }
        return livros.stream()
                     .filter(l -> l.getCategoria().equals(categoria))
                     .collect(Collectors.toList());
    }

    /**
     * Retorna uma lista imutável de todos os livros no catálogo.
     *
     * @return Uma lista de objetos Livro.
     */
    public List<Livro> getTodosLivros() {
        return Collections.unmodifiableList(livros);
    }

    /**
     * Método auxiliar para popular o catálogo com alguns livros iniciais.
     */
    private void adicionarLivrosIniciais() {
        livros.add(new Livro("Clean Code", "Robert C. Martin", new java.math.BigDecimal("89.90"), CategoriaLivro.PROGRAMACAO, 10));
        livros.add(new Livro("Refactoring", "Martin Fowler", new java.math.BigDecimal("120.50"), CategoriaLivro.PROGRAMACAO, 7));
        livros.add(new Livro("A Revolução dos Bichos", "George Orwell", new java.math.BigDecimal("35.00"), CategoriaLivro.FICCAO, 25));
        livros.add(new Livro("1984", "George Orwell", new java.math.BigDecimal("40.00"), CategoriaLivro.FICCAO, 18));
        livros.add(new Livro("Dom Casmurro", "Machado de Assis", new java.math.BigDecimal("28.90"), CategoriaLivro.ROMANCE, 15));
        livros.add(new Livro("Sapiens: Uma Breve História da Humanidade", "Yuval Noah Harari", new java.math.BigDecimal("75.00"), CategoriaLivro.HISTORIA, 12));
        livros.add(new Livro("Pense e Enriqueça", "Napoleon Hill", new java.math.BigDecimal("49.90"), CategoriaLivro.AUTO_AJUDA, 20));
        livros.add(new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", new java.math.BigDecimal("25.00"), CategoriaLivro.INFANTIL, 30));
    }
}