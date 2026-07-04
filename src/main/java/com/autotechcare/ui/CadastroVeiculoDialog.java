package com.autotechcare.ui;

import com.autotechcare.model.Carro;
import com.autotechcare.model.CarroBateria;
import com.autotechcare.model.CarroMotor;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.Optional;

/**
 * Modal simples para cadastro de um novo veículo, usado tanto pelo fluxo
 * "Nenhum veículo cadastrado" (UC-01 / Fluxo A1) quanto por um botão de
 * atalho na tela de Diagnóstico.
 */
public class CadastroVeiculoDialog {

    private static boolean validarPlaca(String placa) {
        return placa != null && placa.matches("^[A-Z]{3}[0-9][A-Z][0-9]{2}$");
    }

    public static Optional<Carro> mostrar() {
        Stage modal = new Stage(StageStyle.UTILITY);
        modal.initOwner(Main.getPrimaryStage());
        modal.initModality(Modality.WINDOW_MODAL);
        modal.setTitle("Cadastrar Veículo");

        ToggleGroup grupoTipo = new ToggleGroup();
        RadioButton radioMotor = new RadioButton("Veículo a Combustão (CarroMotor)");
        radioMotor.setToggleGroup(grupoTipo);
        radioMotor.setSelected(true);
        radioMotor.setTextFill(javafx.scene.paint.Color.web("#1a1a1a"));
        RadioButton radioBateria = new RadioButton("Veículo Elétrico (CarroBateria)");
        radioBateria.setToggleGroup(grupoTipo);
        radioBateria.setTextFill(javafx.scene.paint.Color.web("#1a1a1a"));

        TextField campoModelo = new TextField();
        campoModelo.setPromptText("Modelo (ex: Onix 1.0)");

        TextField campoPlaca = new TextField();
        campoPlaca.setPromptText("Placa (ex: ABC1D23)");

        TextField campoMotor = new TextField();
        campoMotor.setPromptText("Nível de óleo (%) - ex: 3.0");

        TextField campoBateria = new TextField();
        campoBateria.setPromptText("Vida útil estimada da bateria (meses) - ex: 18");
        campoBateria.setDisable(true);
        campoMotor.setDisable(false);

        radioMotor.selectedProperty().addListener((obs, antigo, novo) -> {
            campoMotor.setDisable(!novo);
            campoBateria.setDisable(novo);
        });

        Label mensagemErro = new Label();
        mensagemErro.setStyle("-fx-text-fill: #c0392b; -fx-font-size: 11px;");
        mensagemErro.setWrapText(true);

        Button botaoSalvar = new Button("Salvar Veículo");
        botaoSalvar.getStyleClass().add("primary-button");

        Button botaoCancelar = new Button("Cancelar");
        botaoCancelar.getStyleClass().add("secondary-button");

        @SuppressWarnings("unchecked")
        Optional<Carro>[] resultado = new Optional[]{Optional.empty()};

        botaoSalvar.setOnAction(e -> {
            String modelo = campoModelo.getText();
            String placa = campoPlaca.getText().toUpperCase();
            if (modelo == null || modelo.isBlank()) {
                mensagemErro.setText("Informe o modelo do veículo.");
                return;
            }
            if (!validarPlaca(placa)) {
                mensagemErro.setText("Placa inválida! Use o formato ABC1D23.");
                return;
            }
            try {
                if (radioBateria.isSelected()) {
                    int vidaUtil = Integer.parseInt(campoBateria.getText().trim());
                    resultado[0] = Optional.of(new CarroBateria(modelo.trim(), placa, vidaUtil));
                } else {
                    double nivelOleo = Double.parseDouble(campoMotor.getText().trim().replace(",", "."));
                    if (nivelOleo < 0 || nivelOleo > 100) {
                        mensagemErro.setText("Nível de óleo deve estar entre 0% e 100%.");
                        return;
                    }
                    resultado[0] = Optional.of(new CarroMotor(modelo.trim(), placa, nivelOleo));
                }
                modal.close();
            } catch (NumberFormatException ex) {
                mensagemErro.setText("Informe um valor numérico válido para o campo específico.");
            }
        });

        botaoCancelar.setOnAction(e -> modal.close());

        javafx.scene.layout.HBox botoes = new javafx.scene.layout.HBox(10, botaoSalvar, botaoCancelar);
        botoes.setAlignment(Pos.CENTER_RIGHT);

        VBox layout = new VBox(12,
                new Label("Tipo de veículo:"),
                radioMotor, radioBateria,
                campoModelo, campoPlaca, campoMotor, campoBateria,
                mensagemErro, botoes);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #f4f6f9;");

        modal.setScene(new javafx.scene.Scene(layout, 420, 420));
        modal.showAndWait();

        return resultado[0];
    }
}
