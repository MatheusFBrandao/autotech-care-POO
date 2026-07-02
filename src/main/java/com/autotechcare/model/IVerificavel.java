package com.autotechcare.model;

/**
 * Contrato obrigatório (RN02) para qualquer veículo que ofereça
 * diagnóstico automático de checkup. Mantida idêntica à versão original
 * do projeto para não quebrar a compatibilidade do domínio existente.
 */
public interface IVerificavel {
    String realizarCheckup();
}
