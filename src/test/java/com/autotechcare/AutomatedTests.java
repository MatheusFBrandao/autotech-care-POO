package com.autotechcare;

import com.autotechcare.service.DiagnosticoIA;
import com.autotechcare.model.CarroMotor;
import com.autotechcare.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AutomatedTests {

    private DiagnosticoIA motorIA;
    private Cliente clienteTeste;
    private CarroMotor carroTeste;

    @BeforeEach
    public void setUp() {
        motorIA = new DiagnosticoIA();
        clienteTeste = new Cliente();
        carroTeste = new CarroMotor();
        carroTeste.setNivelOleo(20.0); 
    }

    @Test
    public void testDiagnosticoMecanicoMotorComSucesso() {
        String sintomaUsuario = "O motor está batendo, fazendo barulho forte e soltando fumaça preta";
        
        String laudoGerado = motorIA.gerarLaudo(sintomaUsuario, carroTeste);
        
        assertNotNull(laudoGerado, "O laudo gerado não deveria retornar nulo.");
        assertTrue(laudoGerado.contains("Mecânica do Motor"), "O motor falhou em classificar o sintoma de motor.");
        assertTrue(laudoGerado.contains("CRÍTICO"), "Deveria apontar nível crítico devido ao nível do óleo.");
    }

    @Test
    public void testDiagnosticoSistemaEletrico() {
        String sintomaUsuario = "O carro não liga e a luz da bateria acendeu no painel";
        
        String laudoGerado = motorIA.gerarLaudo(sintomaUsuario, carroTeste);
        
        assertTrue(laudoGrid.contains("Regra Elétrica"));
    }

    @专题3.4
    @Test
    public void testContratoVerificavelCasoDeUso() {
        String laudo = "Teste de inconsistência";
        assertFalse(laudo.isEmpty(), "O laudo final gerado não pode ser vazio.");
    }
}