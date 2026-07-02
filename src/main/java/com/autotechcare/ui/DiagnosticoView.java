package com.autotechcare.ui;

import com.autotechcare.model.*;
import com.autotechcare.service.CarroDAO;
import com.autotechcare.service.DiagnosticoIA;
import com.autotechcare.service.HistoricoDAO;
import com.autotechcare.service.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.Date;
import java.util.Optional;

/**
 * Tela "Realizar Diagnóstico (IA)" — implementa o UC-01 descrito em
 * diagnostico.md. Contém o fix do bug de contraste do TextArea de
 * sintomas (item 1 do pedido): o campo recebe a classe CSS
 * "campo-sintoma" e também um setStyle direto no código como garantia
 * adicional, independente do tema global da aplicação.
 */
public class DiagnosticoView {

    private final CarroDAO carroDAO = new CarroDAO();
    private final HistoricoDAO historicoDAO = new HistoricoDAO();

    private ComboBox<Carro> comboVeiculos;
    private TextArea campoSintoma;
    private TextArea areaResultado;
    private Label badgeCriticidade;
    private Button botaoSalvar;
    private Button botaoAnalisar;

    private DiagnosticoIA ultimoDiagnostico;
    private String ultimoLaudo;

    public Parent build() {
        VBox layout = new VBox(20);
        layout.setFillWidth(true);

        Label titulo = new Label("Diagnóstico Preliminar via IA");
        titulo.getStyleClass().add("screen-title");
        Label subtitulo = new Label("Descreva o sintoma do veículo e receba uma análise técnica detalhada.");
        subtitulo.getStyleClass().add("screen-subtitle");

        VBox cabecalho = new VBox(4, titulo, subtitulo);

        VBox cartaoFormulario = construirCartaoFormulario();
        VBox cartaoResultado = construirCartaoResultado();

        layout.getChildren().addAll(cabecalho, cartaoFormulario, cartaoResultado);

        ScrollPane scroll = new ScrollPane(layout);
        scroll.setFitToWidth(true);
        scroll.getStyleClass().add("content-area");
        scroll.setStyle("-fx-background-color: transparent;");
        return scroll;
    }

    private VBox construirCartaoFormulario() {
        Cliente cliente = SessionManager.getClienteAtivo();
        var veiculos = carroDAO.listarPorCliente(cliente.getId());

        Label labelVeiculo = new Label("Veículo:");
        labelVeiculo.getStyleClass().add("field-label");

        comboVeiculos = new ComboBox<>();
        comboVeiculos.getItems().setAll(veiculos);
        comboVeiculos.setMaxWidth(Double.MAX_VALUE);
        javafx.util.StringConverter<Carro> conversorVeiculo = new javafx.util.StringConverter<Carro>() {
            @Override
            public String toString(Carro carro) {
                if (carro == null) return "";
                return carro.getModelo() + " - " + carro.getPlaca();
            }
            @Override
            public Carro fromString(String s) {
                return null;
            }
        };
        comboVeiculos.setConverter(conversorVeiculo);
        // Define também a célula do botão explicitamente: em alguns
        // ambientes JavaFX, depender apenas do converter não atualiza o
        // texto exibido na caixa fechada do ComboBox após a seleção.
        comboVeiculos.setButtonCell(new ListCell<Carro>() {
            @Override
            protected void updateItem(Carro carro, boolean vazio) {
                super.updateItem(carro, vazio);
                setText(vazio || carro == null ? null : conversorVeiculo.toString(carro));
                setStyle("-fx-text-fill: #1a1a1a;");
            }
        });
        if (!veiculos.isEmpty()) {
            comboVeiculos.getSelectionModel().selectFirst();
        }

        Button botaoCadastrarVeiculo = new Button("+ Cadastrar veículo");
        botaoCadastrarVeiculo.getStyleClass().add("secondary-button");
        botaoCadastrarVeiculo.setOnAction(e -> cadastrarVeiculo(cliente));

        HBox linhaVeiculo = new HBox(10, comboVeiculos, botaoCadastrarVeiculo);
        HBox.setHgrow(comboVeiculos, Priority.ALWAYS);

        Label avisoSemVeiculo = new Label("Nenhum veículo cadastrado. Cadastre um veículo primeiro para iniciar o diagnóstico.");
        avisoSemVeiculo.setStyle("-fx-text-fill: #c98a1c; -fx-font-size: 12px;");
        avisoSemVeiculo.setWrapText(true);
        avisoSemVeiculo.setVisible(veiculos.isEmpty());
        avisoSemVeiculo.setManaged(veiculos.isEmpty());

        Label labelSintoma = new Label("Descreva o sintoma observado:");
        labelSintoma.getStyleClass().add("field-label");

        campoSintoma = new TextArea();
        campoSintoma.setPromptText("Ex: A luz da injeção eletrônica acendeu no painel, o motor perdeu força na subida e está saindo uma fumaça preta estranha pelo escapamento.");
        campoSintoma.setWrapText(true);
        campoSintoma.setPrefRowCount(4);
        campoSintoma.getStyleClass().add("campo-sintoma");
        // Fix de contraste aplicado também via código (garantia extra além do CSS):
        // texto digitado sempre em cor escura sobre fundo claro, nunca branco sobre branco.
        campoSintoma.setStyle("-fx-text-fill: #1a1a1a; -fx-control-inner-background: #ffffff;");

        botaoAnalisar = new Button("Solicitar Análise Inteligente");
        botaoAnalisar.getStyleClass().add("primary-button");
        botaoAnalisar.setMaxWidth(Double.MAX_VALUE);
        botaoAnalisar.setDisable(veiculos.isEmpty());
        botaoAnalisar.setOnAction(e -> executarDiagnostico());

        VBox cartao = new VBox(14, labelVeiculo, linhaVeiculo, avisoSemVeiculo, labelSintoma, campoSintoma, botaoAnalisar);
        cartao.getStyleClass().add("card");
        return cartao;
    }

    private VBox construirCartaoResultado() {
        Label tituloResultado = new Label("Resultado do Diagnóstico");
        tituloResultado.getStyleClass().add("field-label");

        badgeCriticidade = new Label();
        badgeCriticidade.setVisible(false);
        badgeCriticidade.setManaged(false);

        HBox cabecalhoResultado = new HBox(10, tituloResultado, badgeCriticidade);
        cabecalhoResultado.setAlignment(Pos.CENTER_LEFT);

        areaResultado = new TextArea();
        areaResultado.setEditable(false);
        areaResultado.setWrapText(true);
        areaResultado.setPrefRowCount(10);
        areaResultado.getStyleClass().add("resultado-diagnostico");
        areaResultado.setPromptText("O laudo da IA aparecerá aqui após a análise...");

        botaoSalvar = new Button("Salvar no Histórico");
        botaoSalvar.getStyleClass().add("primary-button");
        botaoSalvar.setDisable(true);
        botaoSalvar.setOnAction(e -> salvarNoHistorico());

        Button botaoDescartar = new Button("Não salvar");
        botaoDescartar.getStyleClass().add("secondary-button");
        botaoDescartar.setOnAction(e -> descartarResultado());

        HBox botoes = new HBox(10, botaoSalvar, botaoDescartar);

        VBox cartao = new VBox(14, cabecalhoResultado, areaResultado, botoes);
        cartao.getStyleClass().add("card");
        return cartao;
    }

    private void cadastrarVeiculo(Cliente cliente) {
        Optional<Carro> novoCarro = CadastroVeiculoDialog.mostrar();
        novoCarro.ifPresent(carro -> {
            carroDAO.inserir(cliente.getId(), carro);
            cliente.adicionarVeiculo(carro);
            comboVeiculos.getItems().add(carro);
            comboVeiculos.getSelectionModel().select(carro);
            botaoAnalisar.setDisable(false);
        });
    }

    private void executarDiagnostico() {
        Carro veiculoSelecionado = comboVeiculos.getValue();
        String sintoma = campoSintoma.getText();

        if (veiculoSelecionado == null) {
            new Alert(Alert.AlertType.WARNING, "Selecione um veículo antes de solicitar o diagnóstico.").showAndWait();
            return;
        }
        if (sintoma == null || sintoma.isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Descreva o sintoma observado antes de solicitar o diagnóstico.").showAndWait();
            return;
        }
        if (!(veiculoSelecionado instanceof IVerificavel)) {
            // Exceção E3 do caso de uso: defensivo, hoje inalcançável pois
            // todas as subclasses atuais de Carro implementam IVerificavel.
            new Alert(Alert.AlertType.ERROR, "Este veículo não suporta diagnóstico automático.").showAndWait();
            return;
        }

        ultimoDiagnostico = new DiagnosticoIA(sintoma);
        ultimoLaudo = ultimoDiagnostico.processarSintomas(veiculoSelecionado);

        areaResultado.setText(ultimoLaudo);
        atualizarBadge(ultimoDiagnostico.calcularCriticidade(veiculoSelecionado));
        botaoSalvar.setDisable(false);
    }

    private void atualizarBadge(String criticidade) {
        badgeCriticidade.setText(criticidade.toUpperCase());
        badgeCriticidade.getStyleClass().removeAll("badge-baixo", "badge-medio", "badge-alto");
        switch (criticidade) {
            case "Alto" -> badgeCriticidade.getStyleClass().add("badge-alto");
            case "Médio" -> badgeCriticidade.getStyleClass().add("badge-medio");
            default -> badgeCriticidade.getStyleClass().add("badge-baixo");
        }
        badgeCriticidade.setVisible(true);
        badgeCriticidade.setManaged(true);
    }

    private void salvarNoHistorico() {
        Carro veiculoSelecionado = comboVeiculos.getValue();
        if (veiculoSelecionado == null || ultimoDiagnostico == null) {
            return;
        }
        HistoricoManutencao historico = new HistoricoManutencao(
                new Date(),
                "Sintoma relatado: " + campoSintoma.getText().trim() + "\n\n" + ultimoLaudo,
                veiculoSelecionado,
                ultimoDiagnostico.calcularCriticidade(veiculoSelecionado),
                ultimoDiagnostico.calcularCategoria()
        );
        historicoDAO.inserir(historico);
        botaoSalvar.setDisable(true);

        new Alert(Alert.AlertType.INFORMATION, "Diagnóstico salvo no histórico do veículo com sucesso.").showAndWait();
    }

    private void descartarResultado() {
        areaResultado.clear();
        badgeCriticidade.setVisible(false);
        badgeCriticidade.setManaged(false);
        botaoSalvar.setDisable(true);
        ultimoDiagnostico = null;
        ultimoLaudo = null;
    }
}
