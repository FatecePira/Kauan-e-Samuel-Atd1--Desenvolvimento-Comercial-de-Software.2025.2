package com.Livraria.modal;

import java.util.Objects;

/**
 * Classe abstrata base para todos os usuários do sistema (Clientes e Administradores).
 * Demonstra o uso de herança e encapsulamento.
 */
public abstract class Usuario {
    protected int id; // ID único do usuário
    protected String nome;
    protected String email;
    protected String cpf;
    protected String senha; // Adicionado para simular login

    private static int nextId = 1; // Gerador de IDs para usuários

    /**
     * Construtor para um novo usuário.
     *
     * @param nome O nome completo do usuário.
     * @param email O endereço de e-mail do usuário (deve ser único).
     * @param cpf O CPF do usuário (deve ser único).
     * @param senha A senha do usuário.
     */
    public Usuario(String nome, String email, String cpf, String senha) {
        this.id = nextId++;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
    }

    // Getters para os atributos
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public String getSenha() {
        return senha;
    }

    // Setters (alguns atributos podem ser atualizados)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // CPF geralmente não é alterado, mas por flexibilidade...
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    /**
     * Método abstrato para obter o tipo de usuário.
     * Demonstra polimorfismo.
     *
     * @return Uma string representando o tipo de usuário.
     */
    public abstract String getTipoUsuario();

    @Override
    public String toString() {
        return "ID: " + id +
               " | Nome: '" + nome + '\'' +
               " | Email: '" + email + '\'' +
               " | CPF: '" + cpf + '\'';
    }

    /**
     * Sobrescreve equals e hashCode para permitir comparações de Usuários
     * baseadas em seu ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return id == usuario.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}