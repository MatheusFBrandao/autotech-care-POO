package com.autotechcare.ui;

import com.autotechcare.model.HistoricoManutencao;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.text.SimpleDateFormat;

/**
 * Modal/pop-up limpo exibindo o laudo completo de um registro do
 * histórico — alternativa ao Wrap Text para quando o cliente quer ver o
 * diagnóstico em uma janela maior e dedicada.
 */
public class DetalheDiagnosticoDialog {

    private static final SimpleDateFormat FORMATO = new SimpleDateFormat("dd/MM/yyyy 'às' HH:mm");

    public static void mostrar(HistoricoManutencao historico) {
        Stage modal = new Stage(StageStyle.UTILITY);
        modal.initOwner(Main.getPrimaryStage());
        modal.initModality(Modality.WINDOW_MODAL);
        modal.setTitle("Detalhes do Diagnóstico — " + historico.getCarro().getModelo());

        Label titulo = new Label(historico.getCarro().getModelo() + " (" + historico.getCarro().getPlaca() + ")");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1a1a1a;");

        Label data = new Label("Registrado em: " + FORMATO.format(historico.getData()));
        data.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        Label criticidade = new Label("Criticidade: " + historico.getCriticidade());
        criticidade.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #1a1a1a;");

        TextArea corpo = new TextArea(historico.getDescricao());
        corpo.setEditable(false);
        corpo.setWrapText(true);
        corpo.setPrefHeight(360);
        corpo.setStyle("-fx-text-fill: #1a1a1a; -fx-control-inner-background: #ffffff;");

        Button botaoFechar = new Button("Fechar");
        botaoFechar.getStyleClass().add("primary-button");
        botaoFechar.setOnAction(e -> modal.close());

        VBox rodape = new VBox(botaoFechar);
        rodape.setAlignment(Pos.CENTER_RIGHT);

        VBox layout = new VBox(12, titulo, data, criticidade, corpo, rodape);
        layout.setPadding(new Insets(22));
        layout.setStyle("-fx-background-color: #f4f6f9;");

        ScrollPane scroll = new ScrollPane(layout);
        scroll.setFitToWidth(true);

        modal.setScene(new Scene(scroll, 520, 480));
        modal.showAndWait();
    }
}
