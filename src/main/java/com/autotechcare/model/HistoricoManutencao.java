package com.autotechcare.model;

import java.util.Date;
import java.text.SimpleDateFormat;

public class HistoricoManutencao {

    private long id = -1;
    private Date data;
    private String descricao;
    private Carro carro;
    private String criticidade;   // "Baixo" | "Médio" | "Alto" (RN: requisito de criticidade)
    private String categoria;     // "ELETRICO" | "MOTOR" | "OUTRO" - usado pelo Marketplace

    public HistoricoManutencao(Date data, String descricao, Carro carro) {
        this(data, descricao, carro, "Baixo", "OUTRO");
    }

    public HistoricoManutencao(Date data, String descricao, Carro carro, String criticidade, String categoria) {
        this.data = data;
        this.descricao = descricao;
        this.carro = carro;
        this.criticidade = criticidade;
        this.categoria = categoria;
    }

    public void gerarRelatorio() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        System.out.println("  Data       : " + sdf.format(data));
        System.out.println("  Veículo    : " + carro.getModelo() + " (" + carro.getPlaca() + ")");
        System.out.println("  Criticidade: " + criticidade);
        System.out.println("  Descrição  : " + descricao);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCriticidade() {
        return criticidade;
    }

    public String getCategoria() {
        return categoria;
    }

    public Carro getCarro() {
        return carro;
    }
}
