package com.Livraria.modal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa um cliente no sistema, estendendo a classe base Usuario.
 * Contém o histórico de compras do cliente.
 */
public class Cliente extends Usuario {
    private List<Compra> historicoDeCompras = new ArrayList<>();

    /**
     * Construtor para criar um novo cliente.
     *
     * @param nome  O nome completo do cliente.
     * @param email O endereço de e-mail do cliente.
     * @param cpf   O CPF do cliente.
     * @param senha A senha do cliente.
     */
    public Cliente(String nome, String email, String cpf, String senha) {
        super(nome, email, cpf, senha);
        this.historicoDeCompras = new ArrayList<>();
    }

    /**
     * Adiciona uma compra ao histórico do cliente.
     *
     * @param compra A compra a ser adicionada.
     */
    public void adicionarCompra(Compra compra) {
        this.historicoDeCompras.add(compra);
    }

    /**
     * Retorna uma lista imutável do histórico de compras do cliente.
     *
     * @return Uma lista de objetos Compra.
     */
    public List<Compra> getHistoricoDeCompras() {
        return Collections.unmodifiableList(historicoDeCompras);
    }

    /**
     * Calcula o valor total gasto pelo cliente em todas as suas compras.
     *
     * @return O valor total gasto.
     */
    public BigDecimal calcularTotalGasto() {
        return historicoDeCompras.stream()
                .map(Compra::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String getTipoUsuario() {
        return "Cliente";
    }

    @Override
    public String toString() {
        return "Cliente " + super.toString() + " | Compras Realizadas: " + historicoDeCompras.size();
    }

    public void adicionarCompraAoHistorico(Compra compra) {
        this.historicoDeCompras.add(compra);
    }
}