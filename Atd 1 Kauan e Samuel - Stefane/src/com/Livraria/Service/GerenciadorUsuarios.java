package com.Livraria.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.Livraria.modal.Administrador;
import com.Livraria.modal.Cliente;
import com.Livraria.modal.Usuario;

/**
 * Gerencia o cadastro e autenticação de usuários (clientes e administradores).
 * Implementa o padrão Singleton.
 */
public class GerenciadorUsuarios {
    private static GerenciadorUsuarios instance; // Instância única do Singleton
    private List<Usuario> usuarios;
    private Usuario usuarioLogado; // Usuário atualmente logado no sistema

    /**
     * Construtor privado para o padrão Singleton.
     */
    private GerenciadorUsuarios() {
        this.usuarios = new ArrayList<>();
        this.usuarioLogado = null;
        adicionarUsuariosIniciais();
    }

    /**
     * Retorna a única instância do GerenciadorUsuarios.
     *
     * @return A instância única do GerenciadorUsuarios.
     */
    public static synchronized GerenciadorUsuarios getInstance() {
        if (instance == null) {
            instance = new GerenciadorUsuarios();
        }
        return instance;
    }

    /**
     * Adiciona um novo usuário (cliente ou administrador) ao sistema.
     * Verifica se já existe um usuário com o mesmo CPF ou e-mail.
     *
     * @param usuario O objeto Usuario a ser adicionado.
     * @return true se o usuário foi adicionado com sucesso, false caso contrário.
     */
    public boolean adicionarUsuario(Usuario usuario) {
        if (usuario == null) {
            System.out.println("Não é possível adicionar um usuário nulo.");
            return false;
        }
        // Verifica se já existe um usuário com o mesmo CPF ou e-mail
        boolean cpfExistente = usuarios.stream().anyMatch(u -> u.getCpf().equals(usuario.getCpf()));
        boolean emailExistente = usuarios.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(usuario.getEmail()));

        if (cpfExistente) {
            System.out.println("Erro: Já existe um usuário cadastrado com este CPF.");
            return false;
        }
        if (emailExistente) {
            System.out.println("Erro: Já existe um usuário cadastrado com este e-mail.");
            return false;
        }

        this.usuarios.add(usuario);
        System.out.println(usuario.getTipoUsuario() + " '" + usuario.getNome() + "' cadastrado com sucesso!");
        return true;
    }

    /**
     * Realiza o login de um usuário no sistema.
     *
     * @param email O e-mail do usuário.
     * @param senha A senha do usuário.
     * @return O objeto Usuario se o login for bem-sucedido, null caso contrário.
     */
    public Usuario fazerLogin(String email, String senha) {
        Optional<Usuario> userOptional = usuarios.stream()
                                                .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.getSenha().equals(senha))
                                                .findFirst();
        if (userOptional.isPresent()) {
            this.usuarioLogado = userOptional.get();
            System.out.println("Login bem-sucedido! Bem-vindo(a), " + usuarioLogado.getNome() + "!");
            return usuarioLogado;
        } else {
            System.out.println("E-mail ou senha inválidos.");
            this.usuarioLogado = null;
            return null;
        }
    }

    /**
     * Realiza o logout do usuário atual.
     */
    public void fazerLogout() {
        if (usuarioLogado != null) {
            System.out.println("Logout realizado. Até mais, " + usuarioLogado.getNome() + "!");
            usuarioLogado = null;
        } else {
            System.out.println("Nenhum usuário logado.");
        }
    }

    /**
     * Retorna o usuário atualmente logado.
     *
     * @return O Usuario logado, ou null se ninguém estiver logado.
     */
    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    /**
     * Verifica se o usuário logado é um Cliente.
     *
     * @return true se o usuário logado for um Cliente, false caso contrário.
     */
    public boolean isUsuarioLogadoCliente() {
        return usuarioLogado instanceof Cliente;
    }

    /**
     * Verifica se o usuário logado é um Administrador.
     *
     * @return true se o usuário logado for um Administrador, false caso contrário.
     */
    public boolean isUsuarioLogadoAdministrador() {
        return usuarioLogado instanceof Administrador;
    }

    /**
     * Retorna uma lista imutável de todos os clientes cadastrados.
     *
     * @return Uma lista de objetos Cliente.
     */
    public List<Cliente> getTodosClientes() {
        return Collections.unmodifiableList(usuarios.stream()
                                                    .filter(u -> u instanceof Cliente)
                                                    .map(u -> (Cliente) u)
                                                    .collect(Collectors.toList()));
    }

    /**
     * Retorna uma lista imutável de todos os usuários (clientes e administradores).
     *
     * @return Uma lista de objetos Usuario.
     */
    public List<Usuario> getTodosUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    /**
     * Busca um usuário pelo seu ID.
     *
     * @param idUsuario O ID do usuário.
     * @return Um Optional contendo o usuário, se encontrado; Optional.empty() caso contrário.
     */
    public Optional<Usuario> buscarUsuarioPorId(int idUsuario) {
        return usuarios.stream()
                     .filter(u -> u.getId() == idUsuario)
                     .findFirst();
    }

    /**
     * Método auxiliar para popular o gerenciador com alguns usuários iniciais.
     */
    // VERSÃO REFINADA
private void adicionarUsuariosIniciais() {
    // Adiciona usuários de teste diretamente à lista interna
    this.usuarios.add(new Cliente("Alice Silva", "alice@email.com", "11111111111", "senha123"));
    this.usuarios.add(new Cliente("Bruno Costa", "bruno@email.com", "22222222222", "senha456"));
    // Atenção: A classe Administrador precisa ter um CPF, mesmo que fictício, para evitar NullPointerException no método adicionarUsuario
    this.usuarios.add(new Administrador("Admin Master", "admin@livraria.com", "00000000000", "adminmaster"));
    }
}