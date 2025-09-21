package com.Livraria.modal;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Representa uma compra finalizada no sistema.
 * Contém informações sobre o cliente, os itens comprados e o valor total.
 */
public class Compra {
    private int id; // ID único da compra
    private Cliente cliente;
    private LocalDateTime dataHora;
    private List<ItemCarrinho> itensComprados;
    private BigDecimal valorTotal;

    private static int nextId = 1; // Gerador de IDs automáticos para compras

    /**
     * Construtor para uma nova compra.
     *
     * @param cliente        O cliente que realizou a compra.
     * @param itensComprados A lista de itens no momento da compra.
     * @param valorTotal     O valor total da compra.
     */
    public Compra(Cliente cliente, List<ItemCarrinho> itensComprados, BigDecimal valorTotal) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente da compra não pode ser nulo.");
        }
        if (itensComprados == null || itensComprados.isEmpty()) {
            throw new IllegalArgumentException("A compra deve ter itens.");
        }
        if (valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor total da compra deve ser positivo.");
        }

        this.id = nextId++;
        this.cliente = cliente;
        this.dataHora = LocalDateTime.now(); // Define a data e hora da criação da compra
        // Cria uma cópia defensiva para garantir que a lista de itens não seja
        // modificada externamente
        this.itensComprados = List.copyOf(itensComprados);
        this.valorTotal = valorTotal;
    }

    // Getters para todos os atributos
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    /**
     * Retorna uma lista imutável dos itens comprados.
     *
     * @return Uma lista de objetos ItemCarrinho.
     */
    public List<ItemCarrinho> getItensComprados() {
        return Collections.unmodifiableList(itensComprados);
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("----- COMPRA #").append(id).append(" -----\n");
        sb.append("Cliente: ").append(cliente.getNome()).append(" (CPF: ").append(cliente.getCpf()).append(")\n");
        sb.append("Data/Hora: ")
                .append(dataHora.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")))
                .append("\n");
        sb.append("Itens:\n");
        for (ItemCarrinho item : itensComprados) {
            sb.append("  - ").append(item.getLivro().getTitulo()).append(" (x").append(item.getQuantidade())
                    .append(") - R$")
                    .append(String.format("%.2f", item.getSubtotal())).append("\n");
        }
        sb.append("Valor Total: R$").append(String.format("%.2f", valorTotal)).append("\n");
        sb.append("----------------------------\n");
        return sb.toString();
    }

    /**
     * Sobrescreve equals e hashCode para permitir comparações de Compras
     * baseadas em seu ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Compra compra = (Compra) o;
        return id == compra.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}