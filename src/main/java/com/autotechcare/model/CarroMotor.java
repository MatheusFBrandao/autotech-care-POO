package com.autotechcare.model;

public class CarroMotor extends Carro implements IVerificavel {

    private double nivelOleo;

    public CarroMotor(String modelo, String placa, double nivelOleo) {
        super(modelo, placa);
        this.nivelOleo = nivelOleo;
    }

    public double getNivelOleo() {
        return nivelOleo;
    }

    public void setNivelOleo(double nivelOleo) {
        this.nivelOleo = nivelOleo;
    }

    @Override
    public String realizarCheckup() {
        String criticidade;
        String observacao;
        if (nivelOleo < 20.0) {
            criticidade = "Alto";
            observacao = "Nível baixo de óleo, risco de dano ao motor.";
        } else if (nivelOleo < 40.0) {
            criticidade = "Médio";
            observacao = "Nível adequado por ora, troca recomendada em breve.";
        } else {
            criticidade = "Baixo";
            observacao = "Nível adequado.";
        }
        return "Checkup Mecânico [" + modelo + "]: Verificando viscosidade do óleo e temperatura.\n"
             + "Nível atual do óleo: " + nivelOleo + "%.\n"
             + "Criticidade: " + criticidade + " - " + observacao;
    }

    @Override
    public void apresentarProblema() {
        System.out.println("Veículo a combustão " + modelo + " - Placa: " + placa
                + " | Nível de óleo: " + nivelOleo + "%.");
    }

    @Override
    public String getTipo() {
        return "MOTOR";
    }
}
