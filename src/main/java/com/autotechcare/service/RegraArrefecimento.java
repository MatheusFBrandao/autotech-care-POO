package com.autotechcare.service;

import com.autotechcare.model.Carro;

import java.util.List;

public class RegraArrefecimento extends RegraDiagnostico {

    public RegraArrefecimento() {
        super(
            "ARREFECIMENTO",
            List.of("superaquec", "temperatura", "quente", "ventoinha", "radiador", "fervendo"),
            "Possível problema no sistema de arrefecimento",
            "Verificar nível do radiador, mangueiras e correia/ventoinha do ventilador",
            0.75
        );
    }

    @Override
    public String getCriticidade(Carro carro) {
        return "Alto";
    }

    @Override
    public String gerarLaudo(Carro carro) {
        return "[DiagnosticoIA] Diagnóstico: " + causaProvavel + ".\n"
             + "Criticidade: " + getCriticidade(carro) + "\n"
             + "Recomendação: " + recomendacaoBase + ". Não continue rodando com o motor superaquecido: "
             + "pare em local seguro, desligue o motor e aguarde o resfriamento antes de verificar o nível do radiador."
             + " (Probabilidade " + probabilidadePercentual() + "%)";
    }
}
