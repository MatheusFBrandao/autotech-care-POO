package com.autotechcare.service;

import com.autotechcare.model.Carro;
import com.autotechcare.model.CarroBateria;

import java.util.List;

/**
 * Cobre sintomas elétricos: bateria, painel piscando, não liga, estalo no
 * motor de arranque, carga fraca etc. Quando o veículo associado é um
 * CarroBateria, a criticidade leva em conta a vida útil real da bateria
 * (RN do diagnóstico: vidaUtilMeses &lt; 6 meses = Alto).
 */
public class RegraEletrica extends RegraDiagnostico {

    public RegraEletrica() {
        super(
            "ELETRICO",
            List.of("bateria", "elétrico", "eletrico", "carga", "painel piscando",
                    "painel", "piscando", "não liga", "nao liga", "não pega", "nao pega",
                    "estalo", "arranque", "motor de arranque", "luz do painel", "descarregando"),
            "Possível desgaste ou falha do sistema elétrico/bateria",
            "Realizar teste de voltagem nos terminais e inspecionar o alternador",
            0.85
        );
    }

    @Override
    public String getCriticidade(Carro carro) {
        if (ehCarroBateria(carro)) {
            int vida = ((CarroBateria) carro).getVidaUtilMeses();
            return vida < 6 ? "Alto" : "Médio";
        }
        return "Médio";
    }

    @Override
    public String gerarLaudo(Carro carro) {
        StringBuilder sb = new StringBuilder();
        sb.append("[DiagnosticoIA] Diagnóstico: ").append(causaProvavel).append(".\n");
        sb.append("Criticidade: ").append(getCriticidade(carro)).append("\n");
        sb.append("Recomendação: ").append(recomendacaoBase).append(".");

        if (ehCarroBateria(carro)) {
            int vida = ((CarroBateria) carro).getVidaUtilMeses();
            if (vida < 6) {
                sb.append(" Vida útil estimada da bateria de apenas ").append(vida)
                  .append(" meses: substituição imediata é recomendada para evitar pane total.");
            } else {
                sb.append(" Vida útil estimada da bateria de ").append(vida)
                  .append(" meses: manter monitoramento preventivo a cada revisão.");
            }
        } else {
            sb.append(" Caso o sintoma persista após o teste de carga, verificar também os fusíveis e o módulo de injeção eletrônica.");
        }
        sb.append(" (Probabilidade ").append(probabilidadePercentual()).append("%)");
        return sb.toString();
    }
}
