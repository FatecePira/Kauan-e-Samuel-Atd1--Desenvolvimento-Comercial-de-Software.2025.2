package com.Livraria.modal;

/**
 * Representa um administrador do sistema, estendendo a classe base Usuario.
 * Administradores podem ter permissões especiais para gerenciar o catálogo, etc.
 */
public class Administrador extends Usuario {

    /**
     * Construtor para criar um novo administrador.
     *
     * @param nome O nome completo do administrador.
     * @param email O endereço de e-mail do administrador.
     * @param cpf O CPF do administrador.
     * @param senha A senha do administrador.
     */
    public Administrador(String nome, String email, String cpf, String senha) {
        super(nome, email, cpf, senha);
    }

    @Override
    public String getTipoUsuario() {
        return "Administrador";
    }

    @Override
    public String toString() {
        return "Administrador " + super.toString();
    }
}