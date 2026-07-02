package com.autotechcare.service;

import com.autotechcare.model.HistoricoManutencao;
import com.autotechcare.model.Produto;
import com.autotechcare.model.Produto.Categoria;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Catálogo simulado de produtos e serviços de manutenção preventiva.
 * Requisito inteligente: a listagem é reordenada de acordo com a
 * categoria do último diagnóstico do cliente (elétrico -> destaca
 * bateria/alternador; motor -> destaca óleo/aditivos). Sem histórico,
 * apenas itens genéricos de revisão são exibidos no topo.
 */
public class MarketplaceService {

    private final HistoricoDAO historicoDAO = new HistoricoDAO();

    private static final List<Produto> CATALOGO = List.of(
        new Produto("Bateria Heliar 60Ah", "Bateria automotiva livre de manutenção, 18 meses de garantia", 459.90, Categoria.ELETRICO, "Heliar Parceiros"),
        new Produto("Alternador Remanufaturado", "Alternador revisado com garantia de 12 meses", 389.00, Categoria.ELETRICO, "RetíficaMax"),
        new Produto("Cabo de Bateria + Terminais", "Kit de cabos e terminais para reparo do sistema elétrico", 79.90, Categoria.ELETRICO, "AutoPeças Center"),

        new Produto("Óleo de Motor Premium 5W30 Sintético", "4 litros, alta proteção contra desgaste", 189.90, Categoria.MOTOR, "Lubrimax"),
        new Produto("Aditivo Anticorrosivo para Radiador", "Protege o sistema de arrefecimento contra ferrugem", 49.90, Categoria.MOTOR, "Lubrimax"),
        new Produto("Filtro de Óleo + Filtro de Ar", "Kit de filtros compatível com a maioria dos motores 1.0/1.6", 69.90, Categoria.MOTOR, "AutoPeças Center"),

        new Produto("Jogo de Pastilhas de Freio Dianteiras", "Pastilhas cerâmicas de alta durabilidade", 129.90, Categoria.FREIOS, "FrenoTop"),
        new Produto("Fluido de Freio DOT4 (500ml)", "Fluido de freio de alta performance", 34.90, Categoria.FREIOS, "FrenoTop"),

        new Produto("Balanceamento e Alinhamento", "Serviço completo de balanceamento e alinhamento de direção", 119.90, Categoria.PNEUS, "Pneu Show"),
        new Produto("Pneu Aro 15 (unidade)", "Pneu novo, índice de carga compatível com hatches e sedans", 399.90, Categoria.PNEUS, "Pneu Show"),

        new Produto("Revisão Preventiva Completa", "Checklist de 30 itens, recomendado a cada 10.000 km", 249.90, Categoria.GERAL, "AutoTech Care Oficinas"),
        new Produto("Kit Lâmpadas e Palhetas", "Reposição geral de itens de desgaste comum", 59.90, Categoria.GERAL, "AutoPeças Center")
    );

    public List<Produto> getRecomendados(long clienteId) {
        HistoricoManutencao ultimo = historicoDAO.buscarUltimoPorCliente(clienteId);
        Categoria categoriaPrioritaria = mapearCategoria(ultimo);

        List<Produto> ordenados = new ArrayList<>(CATALOGO);
        ordenados.sort(Comparator.comparing((Produto p) -> p.getCategoria() == categoriaPrioritaria ? 0 : 1)
                .thenComparing(Produto::getNome));
        return ordenados;
    }

    public boolean ehDestaque(Produto produto, long clienteId) {
        HistoricoManutencao ultimo = historicoDAO.buscarUltimoPorCliente(clienteId);
        Categoria categoriaPrioritaria = mapearCategoria(ultimo);
        return produto.getCategoria() == categoriaPrioritaria && categoriaPrioritaria != Categoria.GERAL;
    }

    private Categoria mapearCategoria(HistoricoManutencao ultimoDiagnostico) {
        if (ultimoDiagnostico == null) {
            return Categoria.GERAL;
        }
        return switch (ultimoDiagnostico.getCategoria()) {
            case "ELETRICO" -> Categoria.ELETRICO;
            case "MOTOR" -> Categoria.MOTOR;
            case "FREIOS" -> Categoria.FREIOS;
            case "PNEUS_SUSPENSAO" -> Categoria.PNEUS;
            default -> Categoria.GERAL;
        };
    }
}
