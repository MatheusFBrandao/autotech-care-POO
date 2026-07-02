package com.autotechcare.service;

import com.autotechcare.model.Carro;
import com.autotechcare.model.IVerificavel;

import java.util.List;

/**
 * Etapa 3: motor de diagnóstico expandido. Mantém a assinatura pública
 * original (construtor com o sintoma relatado e o método
 * processarSintomas()) para compatibilidade com o domínio existente, mas
 * agora consulta uma base de conhecimento composta por várias regras
 * polimórficas (ver {@link RegraDiagnostico}) e combina palavras-chave de
 * forma inteligente: se mais de uma área aparece na mesma frase, vence a
 * regra com maior número de termos correspondentes.
 *
 * Quando um veículo é informado (processarSintomas(Carro)), o laudo da IA
 * é combinado com o resultado de realizarCheckup() (IVerificavel),
 * reproduzindo o comportamento de "— Checkup automático —" já validado
 * nos protótipos de tela.
 */
public class DiagnosticoIA {

    private static final List<RegraDiagnostico> BASE_DE_CONHECIMENTO = List.of(
        new RegraEletrica(),
        new RegraMecanicaMotor(),
        new RegraFreios(),
        new RegraArrefecimento(),
        new RegraPneusSuspensao()
    );

    private static final RegraDiagnostico REGRA_FALLBACK = new RegraGenerica();

    private final String sintomaRelatado;

    public DiagnosticoIA(String sintomaRelatado) {
        this.sintomaRelatado = sintomaRelatado == null ? "" : sintomaRelatado.toLowerCase().trim();
    }

    /**
     * Compatibilidade com a assinatura original: gera apenas o laudo da
     * IA, sem veículo associado e sem checkup automático.
     */
    public String processarSintomas() {
        return processarSintomas(null);
    }

    /**
     * Gera o laudo da IA considerando o veículo associado (para ajustar
     * criticidade com base em dados reais) e, quando o veículo implementa
     * IVerificavel, anexa o resultado do checkup automático.
     */
    public String processarSintomas(Carro carroAssociado) {
        if (sintomaRelatado.isEmpty()) {
            return "[DiagnosticoIA] Nenhum sintoma foi informado. Descreva o que está acontecendo com o veículo para receber um diagnóstico.";
        }

        RegraDiagnostico melhorRegra = encontrarMelhorRegra();
        String laudoIA = melhorRegra.gerarLaudo(carroAssociado, sintomaRelatado);

        if (carroAssociado instanceof IVerificavel verificavel) {
            return laudoIA + "\n\n— Checkup automático —\n" + verificavel.realizarCheckup();
        }
        return laudoIA;
    }

    /**
     * Retorna apenas a criticidade calculada para o sintoma/veículo atual,
     * útil para a UI (ex.: cor do badge na tela de diagnóstico) e para o
     * registro no histórico sem precisar reprocessar o texto inteiro.
     */
    public String calcularCriticidade(Carro carroAssociado) {
        return encontrarMelhorRegra().getCriticidade(carroAssociado);
    }

    /**
     * Categoria vencedora ("ELETRICO", "MOTOR", "FREIOS", "ARREFECIMENTO",
     * "PNEUS_SUSPENSAO" ou "GENERICO"). Usada pelo MarketplaceService para
     * recomendar produtos relacionados ao último diagnóstico do cliente.
     */
    public String calcularCategoria() {
        return encontrarMelhorRegra().getCategoria();
    }

    private RegraDiagnostico encontrarMelhorRegra() {
        RegraDiagnostico melhor = null;
        int melhorScore = 0;
        for (RegraDiagnostico regra : BASE_DE_CONHECIMENTO) {
            int score = regra.contarCorrespondencias(sintomaRelatado);
            if (score > melhorScore) {
                melhorScore = score;
                melhor = regra;
            }
        }
        return melhor != null ? melhor : REGRA_FALLBACK;
    }
}
