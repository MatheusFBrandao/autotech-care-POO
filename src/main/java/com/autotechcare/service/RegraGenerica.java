package com.autotechcare.service;

import com.autotechcare.model.Carro;

import java.util.List;

/**
 * Usada apenas quando nenhuma regra específica obtém correspondência com o
 * sintoma relatado. Mesmo assim, o laudo permanece completo (criticidade,
 * recomendação e probabilidade) — nunca uma resposta genérica de uma
 * linha, conforme exigido.
 */
public class RegraGenerica extends RegraDiagnostico {

    public RegraGenerica() {
        super(
            "GENERICO",
            List.of(),
            "Sintoma registrado para análise aprofundada (nenhum padrão técnico claro foi identificado)",
            "Agendar inspeção presencial com o mecânico para avaliação detalhada",
            0.50
        );
    }

    @Override
    public int contarCorrespondencias(String sintomaEmMinusculas) {
        return 0;
    }

    @Override
    public String getCriticidade(Carro carro) {
        return "Baixo";
    }

    @Override
    public String gerarLaudo(Carro carro) {
        return "[DiagnosticoIA] Diagnóstico: " + causaProvavel + ".\n"
             + "Criticidade: " + getCriticidade(carro) + "\n"
             + "Recomendação: " + recomendacaoBase + ". Para um diagnóstico mais preciso, descreva ruídos, "
             + "cheiros, luzes do painel ou comportamento do veículo em diferentes velocidades."
             + " (Probabilidade " + probabilidadePercentual() + "%)";
    }
}
