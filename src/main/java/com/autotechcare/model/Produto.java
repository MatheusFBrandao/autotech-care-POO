package com.autotechcare.model;

/**
 * Item exibido na aba Marketplace/Parceiros. A categoria é usada pelo
 * MarketplaceService para decidir quais produtos destacar de acordo com
 * o último diagnóstico registrado do cliente.
 */
public class Produto {

    public enum Categoria {
        ELETRICO, MOTOR, FREIOS, PNEUS, GERAL
    }

    private final String nome;
    private final String descricao;
    private final double preco;
    private final Categoria categoria;
    private final String parceiro;

    public Produto(String nome, String descricao, double preco, Categoria categoria, String parceiro) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.parceiro = parceiro;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getParceiro() {
        return parceiro;
    }
}
