package com.autotechcare.service;

import com.autotechcare.model.Cliente;

/**
 * Mantém o cliente atualmente autenticado na aplicação. Usado pela tela
 * de Configurações para implementar o botão "Sair da Conta": ao chamar
 * {@link #logout()}, a sessão é encerrada e a UI deve redirecionar o
 * usuário de volta para a tela de Login/Boas-vindas.
 */
public final class SessionManager {

    private static Cliente clienteAtivo;

    private SessionManager() {
    }

    public static void login(Cliente cliente) {
        clienteAtivo = cliente;
    }

    public static Cliente getClienteAtivo() {
        return clienteAtivo;
    }

    public static boolean estaLogado() {
        return clienteAtivo != null;
    }

    public static void logout() {
        clienteAtivo = null;
    }
}
