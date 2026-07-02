package com.autotechcare.service;

import com.autotechcare.model.Carro;

import java.util.List;

public class RegraFreios extends RegraDiagnostico {

    public RegraFreios() {
        super(
            "FREIOS",
            List.of("freio", "freios", "buzina", "rangendo", "chiando", "pastilha", "pastilhas"),
            "Possível desgaste das pastilhas ou discos de freio",
            "Inspecionar imediatamente o sistema de freios em uma oficina credenciada",
            0.90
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
             + "Recomendação: " + recomendacaoBase + ". O sistema de freios é item de segurança crítica: "
             + "evite rodar distâncias longas até a inspeção e verifique também o nível do fluido de freio."
             + " (Probabilidade " + probabilidadePercentual() + "%)";
    }
}
