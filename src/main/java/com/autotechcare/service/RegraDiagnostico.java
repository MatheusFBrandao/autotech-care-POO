package com.autotechcare.service;

import com.autotechcare.model.Carro;
import com.autotechcare.model.CarroBateria;
import com.autotechcare.model.CarroMotor;

import java.util.List;

/**
 * Classe abstrata que representa uma "regra de conhecimento" do motor de
 * diagnóstico. Cada subclasse concentra o vocabulário técnico de uma área
 * (elétrica, mecânica/motor, freios, arrefecimento, pneus) e sabe como
 * combinar o sintoma relatado com os dados reais do veículo (quando
 * disponível) para gerar um laudo profundo, evitando respostas genéricas
 * de uma linha para problemas claramente mapeáveis.
 */
public abstract class RegraDiagnostico {

    protected final String categoria;
    protected final List<String> palavrasChave;
    protected final String causaProvavel;
    protected final String recomendacaoBase;
    protected final double probabilidadeBase;

    protected RegraDiagnostico(String categoria, List<String> palavrasChave, String causaProvavel,
                                String recomendacaoBase, double probabilidadeBase) {
        this.categoria = categoria;
        this.palavrasChave = palavrasChave;
        this.causaProvavel = causaProvavel;
        this.recomendacaoBase = recomendacaoBase;
        this.probabilidadeBase = probabilidadeBase;
    }

    public String getCategoria() {
        return categoria;
    }

    /**
     * Conta quantas palavras-chave desta regra aparecem no sintoma relatado.
     * Permite ao motor de IA escolher a regra mais aderente quando o
     * cliente combina vários termos na mesma frase (ex.: "bateria fraca e
     * painel piscando").
     */
    public int contarCorrespondencias(String sintomaEmMinusculas) {
        int score = 0;
        for (String chave : palavrasChave) {
            if (sintomaEmMinusculas.contains(chave)) {
                score++;
            }
        }
        return score;
    }

    /**
     * Define a criticidade (Baixo/Médio/Alto) considerando, sempre que
     * possível, os dados reais do veículo (vidaUtilMeses / nivelOleo) e
     * não apenas o texto do sintoma.
     */
    public abstract String getCriticidade(Carro carro);

    /**
     * Gera o laudo técnico completo (nunca uma resposta genérica de uma
     * linha) combinando a causa provável, a criticidade calculada e uma
     * recomendação de ação concreta.
     */
    public abstract String gerarLaudo(Carro carro);

    /**
     * Variante que recebe também o texto original do sintoma, permitindo
     * que regras específicas (ex.: motor/injeção) ajustem a criticidade
     * com base em palavras de urgência presentes na frase do cliente.
     * Por padrão delega para {@link #gerarLaudo(Carro)}; subclasses que
     * precisam do texto bruto sobrescrevem este método.
     */
    public String gerarLaudo(Carro carro, String sintomaOriginalEmMinusculas) {
        return gerarLaudo(carro);
    }

    protected int probabilidadePercentual() {
        return (int) Math.round(probabilidadeBase * 100);
    }

    protected boolean ehCarroBateria(Carro carro) {
        return carro instanceof CarroBateria;
    }

    protected boolean ehCarroMotor(Carro carro) {
        return carro instanceof CarroMotor;
    }
}
