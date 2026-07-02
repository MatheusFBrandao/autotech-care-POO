package com.autotechcare.model;

/**
 * Classe abstrata raiz da hierarquia de veículos (RN01: todo veículo deve
 * ser uma subclasse de Carro). Adicionamos apenas um identificador numérico
 * (chave primária) para permitir a persistência em SQLite, sem alterar o
 * contrato público original (getModelo/getPlaca/apresentarProblema).
 */
public abstract class Carro {

    protected long id = -1;
    protected String modelo;
    protected String placa;

    public Carro(String modelo, String placa) {
        this.modelo = modelo;
        this.placa = placa;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public abstract void apresentarProblema();

    /**
     * Identificador textual do "tipo" do veículo, usado pela camada de
     * persistência (coluna `tipo` da tabela carros) e pelo motor de
     * diagnóstico para decidir qual conjunto de regras priorizar.
     */
    public abstract String getTipo();
}
