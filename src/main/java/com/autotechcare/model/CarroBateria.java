package com.autotechcare.model;

public class CarroBateria extends Carro implements IVerificavel {

    private int vidaUtilMeses;

    public CarroBateria(String modelo, String placa, int vidaUtilMeses) {
        super(modelo, placa);
        this.vidaUtilMeses = vidaUtilMeses;
    }

    public int getVidaUtilMeses() {
        return vidaUtilMeses;
    }

    public void setVidaUtilMeses(int vidaUtilMeses) {
        this.vidaUtilMeses = vidaUtilMeses;
    }

    @Override
    public String realizarCheckup() {
        String criticidade = vidaUtilMeses < 6 ? "Alto" : "Baixo";
        return "Checkup Elétrico [" + modelo + "]: Verificando voltagem e saúde da bateria.\n"
             + "Vida útil estimada: " + vidaUtilMeses + " meses.\n"
             + "Criticidade: " + criticidade + " - "
             + (vidaUtilMeses < 6
                ? "Sugestão de substituição da bateria."
                : "Bateria dentro do esperado, manter monitoramento preventivo.");
    }

    @Override
    public void apresentarProblema() {
        System.out.println("Veículo elétrico " + modelo + " - Placa: " + placa
                + " | Vida útil da bateria: " + vidaUtilMeses + " meses.");
    }

    @Override
    public String getTipo() {
        return "BATERIA";
    }
}
