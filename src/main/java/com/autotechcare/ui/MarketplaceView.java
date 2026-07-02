package com.autotechcare.ui;

import com.autotechcare.model.HistoricoManutencao;
import com.autotechcare.model.Produto;
import com.autotechcare.service.HistoricoDAO;
import com.autotechcare.service.MarketplaceService;
import com.autotechcare.service.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Locale;

/**
 * Aba "Marketplace" / "Parceiros" (item 4 do pedido — monetização).
 * Requisito inteligente: os produtos são reordenados e destacados de
 * acordo com a categoria do último diagnóstico salvo do cliente
 * (elétrico -> bateria/alternador em destaque; motor -> óleo/aditivos em
 * destaque). Sem histórico, exibe apenas itens genéricos de revisão.
 */
public class MarketplaceView {

    private final MarketplaceService marketplaceService = new MarketplaceService();
    private final HistoricoDAO historicoDAO = new HistoricoDAO();

    public Parent build() {
        long clienteId = SessionManager.getClienteAtivo().getId();

        Label titulo = new Label("Marketplace de Parceiros");
        titulo.getStyleClass().add("screen-title");

        Label subtitulo = new Label(construirMensagemContextual(clienteId));
        subtitulo.getStyleClass().add("screen-subtitle");
        subtitulo.setWrapText(true);

        VBox cabecalho = new VBox(4, titulo, subtitulo);

        FlowPane grade = new FlowPane();
        grade.setHgap(16);
        grade.setVgap(16);

        List<Produto> produtos = marketplaceService.getRecomendados(clienteId);
        for (Produto produto : produtos) {
            grade.getChildren().add(construirCardProduto(produto, clienteId));
        }

        VBox layout = new VBox(18, cabecalho, grade);
        VBox.setVgrow(grade, Priority.ALWAYS);
        return layout;
    }

    private String construirMensagemContextual(long clienteId) {
        HistoricoManutencao ultimo = historicoDAO.buscarUltimoPorCliente(clienteId);
        if (ultimo == null) {
            return "Você ainda não tem diagnósticos salvos — exibindo itens genéricos de revisão preventiva.";
        }
        String categoriaLegivel = switch (ultimo.getCategoria()) {
            case "ELETRICO" -> "elétricos/bateria";
            case "MOTOR" -> "de motor e óleo";
            case "FREIOS" -> "de freios";
            case "PNEUS_SUSPENSAO" -> "de pneus e suspensão";
            default -> "gerais de revisão";
        };
        return "Com base no seu último diagnóstico, destacamos primeiro os produtos " + categoriaLegivel + ".";
    }

    private VBox construirCardProduto(Produto produto, long clienteId) {
        boolean destaque = marketplaceService.ehDestaque(produto, clienteId);

        Label nome = new Label(produto.getNome());
        nome.getStyleClass().add("produto-nome");
        nome.setWrapText(true);

        Label descricao = new Label(produto.getDescricao());
        descricao.getStyleClass().add("produto-descricao");

        Label preco = new Label(String.format(Locale.of("pt", "BR"), "R$ %.2f", produto.getPreco()));
        preco.getStyleClass().add("produto-preco");

        Label parceiro = new Label("Parceiro: " + produto.getParceiro());
        parceiro.getStyleClass().add("produto-parceiro");

        VBox conteudo = new VBox(6, nome, descricao, preco, parceiro);

        VBox card = new VBox(10);
        card.setPrefWidth(240);
        card.getStyleClass().add(destaque ? "produto-card-destaque" : "produto-card");

        if (destaque) {
            Label tag = new Label("🔥 RECOMENDADO PARA VOCÊ");
            tag.getStyleClass().add("tag-destaque");
            HBox linhaTag = new HBox(tag);
            linhaTag.setAlignment(Pos.CENTER_LEFT);
            card.getChildren().addAll(linhaTag, conteudo);
        } else {
            card.getChildren().add(conteudo);
        }

        return card;
    }
}
