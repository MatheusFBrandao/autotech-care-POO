package com.autotechcare.service;

import com.autotechcare.model.Carro;
import com.autotechcare.model.CarroMotor;

import java.util.List;

/**
 * Cobre sintomas de motor: injeção eletrônica, fumaça, motor falhando,
 * perda de força, consumo elevado de óleo. Sintomas de fumaça/injeção
 * geram laudo de urgência (Alto), conforme solicitado.
 */
public class RegraMecanicaMotor extends RegraDiagnostico {

    public RegraMecanicaMotor() {
        super(
            "MOTOR",
            List.of("óleo", "oleo", "fumaça", "fumaca", "injeção", "injecao",
                    "motor falhando", "perda de força", "perda de forca", "perdeu força",
                    "perdeu forca", "engasgando", "falha no motor", "vazamento de óleo",
                    "vazamento de oleo"),
            "Possível falha no sistema de injeção/combustão ou consumo elevado de óleo",
            "Realizar diagnóstico de bicos injetores, verificar juntas e trocar o óleo",
            0.85
        );
    }

    private boolean ehUrgente(String sintomaEmMinusculas) {
        return sintomaEmMinusculas.contains("fumaça") || sintomaEmMinusculas.contains("fumaca")
            || sintomaEmMinusculas.contains("injeção") || sintomaEmMinusculas.contains("injecao")
            || sintomaEmMinusculas.contains("motor falhando");
    }

    @Override
    public String getCriticidade(Carro carro) {
        if (ehCarroMotor(carro)) {
            double nivel = ((CarroMotor) carro).getNivelOleo();
            if (nivel < 1.0) return "Alto";
            if (nivel < 2.5) return "Médio";
            return "Baixo";
        }
        return "Médio";
    }

    @Override
    public String gerarLaudo(Carro carro) {
        return gerarLaudo(carro, "");
    }

    @Override
    public String gerarLaudo(Carro carro, String sintomaOriginal) {
        boolean urgente = ehUrgente(sintomaOriginal);
        String criticidadeCalculada = urgente ? "Alto" : getCriticidade(carro);

        StringBuilder sb = new StringBuilder();
        sb.append("[DiagnosticoIA] Diagnóstico: ").append(causaProvavel).append(".\n");
        sb.append("Criticidade: ").append(criticidadeCalculada).append("\n");
        sb.append("Recomendação: ").append(recomendacaoBase).append(".");

        if (urgente) {
            sb.append(" ATENÇÃO: fumaça e/ou luz de injeção indicam risco de dano ao motor. ")
              .append("Reduza a velocidade, evite acelerações bruscas e leve o veículo a uma inspeção presencial com urgência.");
        }

        if (ehCarroMotor(carro)) {
            double nivel = ((CarroMotor) carro).getNivelOleo();
            if (nivel < 1.0) {
                sb.append(" Nível de óleo medido em ").append(nivel)
                  .append("%, abaixo do mínimo seguro: pare o veículo e verifique o óleo antes de continuar rodando.");
            } else if (nivel < 2.5) {
                sb.append(" Nível de óleo medido em ").append(nivel)
                  .append("%: programe a troca em breve para evitar desgaste prematuro.");
            } else {
                sb.append(" Nível de óleo medido em ").append(nivel)
                  .append("%, dentro do esperado; o sintoma relatado pode estar associado a outro componente (ex.: velas ou bicos injetores).");
            }
        }
        sb.append(" (Probabilidade ").append(probabilidadePercentual()).append("%)");
        return sb.toString();
    }
}
