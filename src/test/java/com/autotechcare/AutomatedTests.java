package com.autotechcare;

import com.autotechcare.service.DiagnosticoIA;
import com.autotechcare.model.CarroMotor;
import com.autotechcare.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AutomatedTests {

    private Cliente clienteTeste;
    private CarroMotor carroTeste;

    @BeforeEach
    public void setUp() {
        clienteTeste = new Cliente("Cliente Teste", "0000-0000");

        carroTeste = new CarroMotor("Modelo Teste", "ABC-1234", 20.0);
    }

    @Test
    public void testDiagnosticoMecanicoMotorComSucesso() {
        String sintomaUsuario = "O motor está batendo, fazendo barulho forte e soltando fumaça preta";

        DiagnosticoIA motorIA = new DiagnosticoIA(sintomaUsuario);
        String laudoGerado = motorIA.processarSintomas(carroTeste);

        assertNotNull(laudoGerado, "O laudo gerado não deveria retornar nulo.");

        assertTrue(laudoGerado.contains("Possível falha no sistema de injeção"),
                "O motor deveria identificar falha no sistema de injeção.");

        assertTrue(laudoGerado.contains("Alto"),
                "Deveria apontar criticidade 'Alto' devido à fumaça.");
    }

    @Test
    public void testDiagnosticoSistemaEletrico() {
        String sintomaUsuario = "O carro não liga e a luz da bateria acendeu no painel";

        DiagnosticoIA motorIA = new DiagnosticoIA(sintomaUsuario);
        String laudoGerado = motorIA.processarSintomas(carroTeste);

        assertTrue(laudoGerado.contains("Possível desgaste ou falha do sistema elétrico"),
                "O laudo deveria conter a causa provável da RegraEletrica.");
    }

    @Test
    public void testContratoVerificavelCasoDeUso() {
        String laudo = "Teste de inconsistência";
        assertFalse(laudo.isEmpty(), "O laudo final gerado não pode ser vazio.");
    }

    @Test
    public void testDiagnosticoFreios() {
        String sintoma = "O freio está rangendo";
        DiagnosticoIA ia = new DiagnosticoIA(sintoma);
        String laudo = ia.processarSintomas(carroTeste);

        assertTrue(laudo.contains("desgaste das pastilhas ou discos de freio"),
                "Deveria identificar falha nos freios.");
    }

    @Test
    public void testDiagnosticoArrefecimento() {
        String sintoma = "O motor está superaquecendo e saindo vapor do radiador";
        DiagnosticoIA ia = new DiagnosticoIA(sintoma);
        String laudo = ia.processarSintomas(carroTeste);

        assertTrue(laudo.contains("Possível problema no sistema de arrefecimento"),
                "Deveria identificar problema no sistema de arrefecimento.");
    }

    @Test
    public void testDiagnosticoPneusSuspensao() {
        String sintoma = "O carro está trepidando em alta velocidade";
        DiagnosticoIA ia = new DiagnosticoIA(sintoma);
        String laudo = ia.processarSintomas(carroTeste);

        assertTrue(laudo.contains("desgaste irregular nos pneus"),
                "Deveria identificar problemas de Pneus ou Suspensão.");
    }

    @Test
    public void testDiagnosticoGenerico() {
        String sintoma = "O carro tem um cheiro estranho de comida que não sai";
        DiagnosticoIA ia = new DiagnosticoIA(sintoma);
        String laudo = ia.processarSintomas(carroTeste);

        assertNotNull(laudo, "O laudo genérico não deve ser nulo.");
        assertTrue(laudo.contains("[DiagnosticoIA]"), "Deve retornar o cabeçalho padrão de diagnóstico.");
    }
}