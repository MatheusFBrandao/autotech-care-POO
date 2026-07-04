package com.autotechcare.ui;

import com.autotechcare.model.Cliente;
import com.autotechcare.service.ClienteDAO;
import com.autotechcare.service.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

import java.util.List;

/**
 * Tela de Login/Boas-vindas. Como o projeto ainda não possui autenticação
 * com senha, o "login" aqui consiste em selecionar um Cliente já
 * cadastrado no SQLite ou cadastrar um novo rapidamente — mantendo a
 * consistência com o banco de dados, conforme solicitado. É também o
 * destino do botão "Sair da Conta" em Configurações.
 */
public class LoginView {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final com.autotechcare.service.CarroDAO carroDAO = new com.autotechcare.service.CarroDAO();
    private ComboBox<Cliente> comboClientes;
    private Label mensagemErro;

    public Parent build() {
        StackPane raiz = new StackPane();
        raiz.getStyleClass().add("app-background");
        raiz.setPadding(new Insets(40));

        VBox cartao = new VBox(22);
        cartao.getStyleClass().add("login-card");
        cartao.setMaxWidth(420);
        cartao.setAlignment(Pos.TOP_CENTER);

        Label titulo = new Label("AutoTech Care");
        titulo.getStyleClass().add("login-title");
        Label subtitulo = new Label("Gestão automotiva inteligente — manutenção preventiva com IA");
        subtitulo.getStyleClass().add("login-subtitle");
        subtitulo.setWrapText(true);
        subtitulo.setAlignment(Pos.CENTER);

        VBox cabecalho = new VBox(6, titulo, subtitulo);
        cabecalho.setAlignment(Pos.CENTER);

        // --- Bloco "Entrar com conta existente" ---
        Label labelEntrar = new Label("Já tenho cadastro");
        labelEntrar.getStyleClass().add("field-label");

        comboClientes = new ComboBox<>();
        comboClientes.setMaxWidth(Double.MAX_VALUE);
        comboClientes.setPromptText("Selecione seu nome");
        comboClientes.setButtonCell(new ListCell<Cliente>() {
            @Override
            protected void updateItem(Cliente cliente, boolean vazio) {
                super.updateItem(cliente, vazio);
                setText(vazio || cliente == null ? null : cliente.toString());
                setStyle("-fx-text-fill: #1a1a1a;");
            }
        });
        carregarClientes();

        Button botaoEntrar = new Button("Entrar");
        botaoEntrar.getStyleClass().add("primary-button");
        botaoEntrar.setMaxWidth(Double.MAX_VALUE);
        botaoEntrar.setOnAction(e -> autenticar(comboClientes.getValue()));

        VBox blocoEntrar = new VBox(8, labelEntrar, comboClientes, botaoEntrar);

        Separator separador = new Separator();

        // --- Bloco "Cadastrar novo cliente" ---
        Label labelNovo = new Label("Ou cadastre-se em segundos");
        labelNovo.getStyleClass().add("field-label");

        TextField campoNome = new TextField();
        campoNome.setPromptText("Nome completo");

        TextField campoTelefone = new TextField();
        campoTelefone.setPromptText("Telefone");

        Button botaoCadastrar = new Button("Cadastrar e Entrar");
        botaoCadastrar.getStyleClass().add("secondary-button");
        botaoCadastrar.setMaxWidth(Double.MAX_VALUE);
        botaoCadastrar.setOnAction(e -> cadastrarECadastrar(campoNome.getText(), campoTelefone.getText()));

        VBox blocoCadastro = new VBox(8, labelNovo, campoNome, campoTelefone, botaoCadastrar);

        mensagemErro = new Label();
        mensagemErro.setStyle("-fx-text-fill: #e2766d; -fx-font-size: 12px;");
        mensagemErro.setWrapText(true);
        mensagemErro.setVisible(false);

        cartao.getChildren().addAll(cabecalho, blocoEntrar, separador, blocoCadastro, mensagemErro);
        raiz.getChildren().add(cartao);
        return raiz;
    }

    private void carregarClientes() {
        List<Cliente> clientes = clienteDAO.listarTodos();
        comboClientes.getItems().setAll(clientes);
    }

    private void autenticar(Cliente clienteSelecionado) {
        if (clienteSelecionado == null) {
            exibirErro("Selecione um cliente cadastrado ou crie um novo cadastro abaixo.");
            return;
        }
        // Carrega os veículos persistidos para a lista em memória do
        // cliente, mantendo Cliente.getVeiculos() consistente com o
        // banco (usado, por exemplo, pela contagem em Configurações).
        carroDAO.listarPorCliente(clienteSelecionado.getId())
                .forEach(clienteSelecionado::adicionarVeiculo);
        SessionManager.login(clienteSelecionado);
        Main.mostrarPrincipal();
    }

    private void cadastrarECadastrar(String nome, String telefone) {
        String telefoneLimpo = telefone != null ? telefone.replaceAll("[^0-9]", "") : "";

        if (nome == null || nome.isBlank() || telefone == null || telefone.isBlank()) {
            exibirErro("Informe nome e telefone para concluir o cadastro.");
            return;
        }

        if (!validarTelefone(telefoneLimpo)) {
            exibirErro("Telefone inválido! Use apenas números (DDD + número).");
            return;
        }

        Cliente novoCliente = new Cliente(nome.trim(), telefoneLimpo);
        clienteDAO.inserir(novoCliente);
        SessionManager.login(novoCliente);
        Main.mostrarPrincipal();
    }

    private void exibirErro(String texto) {
        mensagemErro.setText(texto);
        mensagemErro.setVisible(true);
    }

    private boolean validarTelefone(String telefone) {
        return telefone != null && telefone.matches("^\\d{10,11}$");
    }
}
