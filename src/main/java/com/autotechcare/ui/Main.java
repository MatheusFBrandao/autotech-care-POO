package com.autotechcare.ui;

import com.autotechcare.service.DatabaseManager;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Ponto de entrada da aplicação AutoTech Care (Etapa 3 - JavaFX + SQLite).
 * Mantém a referência ao Stage principal e expõe métodos estáticos para
 * trocar entre a tela de Login/Boas-vindas e o layout principal do app,
 * usados pelo fluxo de Logout (Configurações) e pelo próprio Login.
 */
public class Main extends Application {

    private static Stage primaryStage;
    private static final double LARGURA_JANELA = 1100;
    private static final double ALTURA_JANELA = 720;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("AutoTech Care - Gestão Automotiva Inteligente");
        primaryStage.setMinWidth(960);
        primaryStage.setMinHeight(620);

        // Garante que o schema do SQLite já existe antes de qualquer tela
        // tentar consultar o banco (evita corrida em telas que carregam
        // dados durante a inicialização).
        DatabaseManager.getConexao();

        mostrarLogin();
        primaryStage.show();
    }

    @Override
    public void stop() {
        DatabaseManager.encerrar();
    }

    public static void mostrarLogin() {
        trocarCena(new LoginView().build());
    }

    public static void mostrarPrincipal() {
        trocarCena(new MainLayout().build());
    }

    private static void trocarCena(Parent novaRaiz) {
        Scene cena = new Scene(novaRaiz, LARGURA_JANELA, ALTURA_JANELA);
        cena.getStylesheets().add(Main.class.getResource("/styles.css").toExternalForm());
        primaryStage.setScene(cena);
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
