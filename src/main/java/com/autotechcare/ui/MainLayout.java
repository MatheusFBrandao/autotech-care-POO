package com.autotechcare.ui;

import com.autotechcare.service.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Layout principal do app, exibido após o login. Contém o menu lateral de
 * navegação (Diagnóstico IA, Histórico, Marketplace/Parceiros e
 * Configurações) e uma área de conteúdo central que é substituída de
 * acordo com a aba selecionada.
 */
public class MainLayout {

    private final BorderPane raiz = new BorderPane();
    private final VBox areaConteudo = new VBox();

    private Button botaoDiagnostico;
    private Button botaoHistorico;
    private Button botaoMarketplace;
    private Button botaoConfiguracoes;

    public Parent build() {
        raiz.getStyleClass().add("app-background");
        raiz.setLeft(construirSidebar());
        raiz.setTop(construirTopbar());

        areaConteudo.getStyleClass().add("content-area");
        VBox.setVgrow(areaConteudo, Priority.ALWAYS);
        raiz.setCenter(areaConteudo);

        mostrarDiagnostico();
        return raiz;
    }

    private VBox construirSidebar() {
        Label marca = new Label("AutoTech Care");
        marca.getStyleClass().add("sidebar-brand");
        Label slogan = new Label("Manutenção preventiva com IA");
        slogan.getStyleClass().add("sidebar-subtitle");
        slogan.setWrapText(true);

        VBox cabecalho = new VBox(2, marca, slogan);
        cabecalho.setPadding(new Insets(4, 4, 24, 4));

        botaoDiagnostico = criarBotaoNav("🔧  Diagnóstico IA", this::mostrarDiagnostico);
        botaoHistorico = criarBotaoNav("📋  Histórico", this::mostrarHistorico);
        botaoMarketplace = criarBotaoNav("🛒  Marketplace", this::mostrarMarketplace);
        botaoConfiguracoes = criarBotaoNav("⚙️  Configurações", this::mostrarConfiguracoes);

        VBox menu = new VBox(6, botaoDiagnostico, botaoHistorico, botaoMarketplace, botaoConfiguracoes);

        VBox sidebar = new VBox(cabecalho, menu);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPrefWidth(230);
        return sidebar;
    }

    private Button criarBotaoNav(String texto, Runnable acao) {
        Button botao = new Button(texto);
        botao.getStyleClass().add("nav-button");
        botao.setMaxWidth(Double.MAX_VALUE);
        botao.setOnAction(e -> acao.run());
        return botao;
    }

    private HBox construirTopbar() {
        Label saudacao = new Label("Olá, " + SessionManager.getClienteAtivo().getNome());
        saudacao.getStyleClass().add("topbar-user");

        HBox topbar = new HBox(saudacao);
        topbar.getStyleClass().add("topbar");
        topbar.setAlignment(Pos.CENTER_LEFT);
        return topbar;
    }

    private void marcarAtivo(Button ativo) {
        for (Button b : new Button[]{botaoDiagnostico, botaoHistorico, botaoMarketplace, botaoConfiguracoes}) {
            b.getStyleClass().remove("nav-button-active");
        }
        ativo.getStyleClass().add("nav-button-active");
    }

    private void mostrarDiagnostico() {
        marcarAtivo(botaoDiagnostico);
        trocarConteudo(new DiagnosticoView().build());
    }

    private void mostrarHistorico() {
        marcarAtivo(botaoHistorico);
        trocarConteudo(new HistoricoView().build());
    }

    private void mostrarMarketplace() {
        marcarAtivo(botaoMarketplace);
        trocarConteudo(new MarketplaceView().build());
    }

    private void mostrarConfiguracoes() {
        marcarAtivo(botaoConfiguracoes);
        trocarConteudo(new ConfiguracoesView().build());
    }

    private void trocarConteudo(Parent novoConteudo) {
        areaConteudo.getChildren().setAll(novoConteudo);
        VBox.setVgrow(novoConteudo, Priority.ALWAYS);
    }
}
