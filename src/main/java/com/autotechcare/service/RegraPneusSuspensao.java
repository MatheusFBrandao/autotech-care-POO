package com.autotechcare.service;

import com.autotechcare.model.Carro;

import java.util.List;

public class RegraPneusSuspensao extends RegraDiagnostico {

    public RegraPneusSuspensao() {
        super(
            "PNEUS_SUSPENSAO",
            List.of("vibr", "pneu", "pneus", "direção", "direcao", "trepidando", "balanceamento", "alinhamento"),
            "Possível desequilíbrio ou desgaste irregular nos pneus, ou folga na suspensão",
            "Realizar balanceamento, alinhamento e inspecionar a suspensão",
            0.70
        );
    }

    @Override
    public String getCriticidade(Carro carro) {
        return "Médio";
    }

    @Override
    public String gerarLaudo(Carro carro) {
        return "[DiagnosticoIA] Diagnóstico: " + causaProvavel + ".\n"
             + "Criticidade: " + getCriticidade(carro) + "\n"
             + "Recomendação: " + recomendacaoBase + ". Verifique também a calibragem e o desgaste da banda de rodagem,"
             + " pois vibrações persistentes em alta velocidade podem indicar dano estrutural no pneu."
             + " (Probabilidade " + probabilidadePercentual() + "%)";
    }
}
