package com.autotechcare.ui;

import com.autotechcare.model.Cliente;
import com.autotechcare.service.SessionManager;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.Optional;

/**
 * Aba "Configurações" do menu lateral (item 3 do pedido). Reúne dados da
 * conta, preferências gerais simuladas e o botão "Sair da Conta", que
 * encerra a sessão ativa (SessionManager.logout()) e redireciona o
 * cliente para a tela de Login/Boas-vindas.
 */
public class ConfiguracoesView {

    public Parent build() {
        Cliente cliente = SessionManager.getClienteAtivo();

        Label titulo = new Label("Configurações");
        titulo.getStyleClass().add("screen-title");
        Label subtitulo = new Label("Gerencie sua conta e preferências do AutoTech Care.");
        subtitulo.getStyleClass().add("screen-subtitle");

        VBox cabecalho = new VBox(4, titulo, subtitulo);

        VBox cartaoConta = construirCartaoConta(cliente);
        VBox cartaoPreferencias = construirCartaoPreferencias();
        VBox cartaoSessao = construirCartaoSessao();

        VBox layout = new VBox(18, cabecalho, cartaoConta, cartaoPreferencias, cartaoSessao);
        return layout;
    }

    private VBox construirCartaoConta(Cliente cliente) {
        Label rotulo = new Label("Minha Conta");
        rotulo.getStyleClass().add("field-label");

        Label nome = new Label("Nome: " + cliente.getNome());
        nome.setStyle("-fx-text-fill: #d7e2f0;");
        Label telefone = new Label("Telefone: " + cliente.getTelefone());
        telefone.setStyle("-fx-text-fill: #d7e2f0;");
        Label veiculos = new Label("Veículos cadastrados: " + cliente.getVeiculos().size());
        veiculos.setStyle("-fx-text-fill: #d7e2f0;");

        VBox cartao = new VBox(8, rotulo, nome, telefone, veiculos);
        cartao.getStyleClass().add("card");
        return cartao;
    }

    private VBox construirCartaoPreferencias() {
        Label rotulo = new Label("Preferências Gerais");
        rotulo.getStyleClass().add("field-label");

        CheckBox notificacoes = new CheckBox("Receber avisos proativos de manutenção preventiva");
        notificacoes.setSelected(true);
        notificacoes.setStyle("-fx-text-fill: #d7e2f0;");

        CheckBox ofertas = new CheckBox("Receber ofertas do Marketplace por e-mail");
        ofertas.setSelected(false);
        ofertas.setStyle("-fx-text-fill: #d7e2f0;");

        VBox cartao = new VBox(10, rotulo, notificacoes, ofertas);
        cartao.getStyleClass().add("card");
        return cartao;
    }

    private VBox construirCartaoSessao() {
        Label rotulo = new Label("Sessão");
        rotulo.getStyleClass().add("field-label");

        Label descricao = new Label("Ao sair, você precisará selecionar seu cadastro novamente para acessar o AutoTech Care.");
        descricao.setStyle("-fx-text-fill: #8a96a8; -fx-font-size: 12px;");
        descricao.setWrapText(true);

        Button botaoSair = new Button("Sair da Conta");
        botaoSair.getStyleClass().add("danger-button");
        botaoSair.setOnAction(e -> confirmarLogout());

        VBox cartao = new VBox(10, rotulo, descricao, botaoSair);
        cartao.getStyleClass().add("card");
        return cartao;
    }

    private void confirmarLogout() {
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION,
                "Tem certeza de que deseja sair da sua conta?", ButtonType.YES, ButtonType.NO);
        confirmacao.setTitle("Sair da Conta");
        confirmacao.setHeaderText(null);

        Optional<ButtonType> resposta = confirmacao.showAndWait();
        if (resposta.isPresent() && resposta.get() == ButtonType.YES) {
            SessionManager.logout();
            Main.mostrarLogin();
        }
    }
}
