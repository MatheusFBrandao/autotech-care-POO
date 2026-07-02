package com.autotechcare.ui;

import com.autotechcare.model.HistoricoManutencao;
import com.autotechcare.service.HistoricoDAO;
import com.autotechcare.service.SessionManager;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Tela "Visualizar Histórico de Consultas". Implementa as duas correções
 * pedidas para o bug do texto cortado por reticências (item 1 do pedido):
 *   (a) Wrap Text habilitado na coluna Descrição, com altura de linha
 *       dinâmica (a tabela não usa mais altura fixa de célula);
 *   (b) Duplo clique em qualquer linha abre um modal limpo
 *       (DetalheDiagnosticoDialog) com o laudo completo.
 */
public class HistoricoView {

    private final HistoricoDAO historicoDAO = new HistoricoDAO();
    private static final SimpleDateFormat FORMATO_EXIBICAO = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public Parent build() {
        Label titulo = new Label("Histórico de Manutenção");
        titulo.getStyleClass().add("screen-title");
        Label subtitulo = new Label("Clique duas vezes em um registro para ver o laudo completo.");
        subtitulo.getStyleClass().add("screen-subtitle");

        VBox cabecalho = new VBox(4, titulo, subtitulo);

        TableView<HistoricoManutencao> tabela = construirTabela();

        VBox layout = new VBox(18, cabecalho, tabela);
        layout.setPadding(new Insets(0));
        VBox.setVgrow(tabela, javafx.scene.layout.Priority.ALWAYS);
        return layout;
    }

    private TableView<HistoricoManutencao> construirTabela() {
        TableView<HistoricoManutencao> tabela = new TableView<>();

        long clienteId = SessionManager.getClienteAtivo().getId();
        List<HistoricoManutencao> registros = historicoDAO.listarPorCliente(clienteId);
        tabela.getItems().setAll(registros);

        // Altura de linha dinâmica em vez de fixa: necessário para o
        // Wrap Text funcionar de fato (sem isso o JavaFX continua
        // cortando o conteúdo verticalmente mesmo com wrapText=true).
        tabela.setFixedCellSize(Region.USE_COMPUTED_SIZE);
        tabela.setPlaceholder(new Label("Nenhum diagnóstico salvo ainda para este cliente."));

        TableColumn<HistoricoManutencao, String> colunaData = new TableColumn<>("Data");
        colunaData.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                FORMATO_EXIBICAO.format(c.getValue().getData())));
        colunaData.setPrefWidth(140);

        TableColumn<HistoricoManutencao, String> colunaVeiculo = new TableColumn<>("Veículo");
        colunaVeiculo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getCarro().getModelo() + " (" + c.getValue().getCarro().getPlaca() + ")"));
        colunaVeiculo.setPrefWidth(170);

        TableColumn<HistoricoManutencao, String> colunaCriticidade = new TableColumn<>("Criticidade");
        colunaCriticidade.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getCriticidade()));
        colunaCriticidade.setPrefWidth(110);

        TableColumn<HistoricoManutencao, String> colunaDescricao = new TableColumn<>("Descrição");
        colunaDescricao.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getDescricao()));
        colunaDescricao.setPrefWidth(460);
        colunaDescricao.setCellFactory(coluna -> criarCelulaComQuebraDeLinha(colunaDescricao));

        tabela.getColumns().addAll(List.of(colunaData, colunaVeiculo, colunaCriticidade, colunaDescricao));
        tabela.getStyleClass().add("table-view");
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Duplo clique na linha -> abre modal com o laudo completo.
        tabela.setRowFactory(tv -> {
            TableRow<HistoricoManutencao> linha = new TableRow<>();
            linha.setOnMouseClicked(evento -> {
                if (evento.getClickCount() == 2 && !linha.isEmpty()) {
                    DetalheDiagnosticoDialog.mostrar(linha.getItem());
                }
            });
            return linha;
        });

        return tabela;
    }

    /**
     * Célula com Label que quebra linha automaticamente e acompanha a
     * largura da coluna, permitindo que a linha cresça verticalmente em
     * vez de truncar o texto com reticências.
     */
    private TableCell<HistoricoManutencao, String> criarCelulaComQuebraDeLinha(TableColumn<HistoricoManutencao, String> coluna) {
        return new TableCell<>() {
            private final Label label = new Label();

            {
                label.setWrapText(true);
                label.getStyleClass().add("wrap-cell");
                label.prefWidthProperty().bind(coluna.widthProperty().subtract(18));
                label.setStyle("-fx-text-fill: #d7e2f0;");
                setGraphic(label);
                setText(null);
            }

            @Override
            protected void updateItem(String item, boolean vazio) {
                super.updateItem(item, vazio);
                if (vazio || item == null) {
                    label.setText(null);
                } else {
                    label.setText(item);
                }
            }
        };
    }
}
