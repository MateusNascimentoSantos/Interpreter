package padroescomportamentais.interpreter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    private static final String FORMULA_PADRAO = "horasExtras * 25 + salarioBase - descontos";

    @AfterEach
    void restaurarFormula() {
        Empresa.formula = FORMULA_PADRAO;
    }

    @Test
    void deveCalcularSalarioComFormula() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(2000.0);
        funcionario.setHorasExtras(10.0);
        funcionario.setDescontos(150.0);

        // 10 * 25 + 2000 - 150 = 2100
        assertEquals(2100.0, funcionario.calcularSalario());
    }

    @Test
    void deveCalcularSalarioSemHorasExtras() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(1800.0);
        funcionario.setHorasExtras(0.0);
        funcionario.setDescontos(100.0);

        // 0 * 25 + 1800 - 100 = 1700
        assertEquals(1700.0, funcionario.calcularSalario());
    }

    @Test
    void deveCalcularSalarioComOutraFormula() {
        // muda so a formula da Empresa; o interpretador continua o mesmo
        Empresa.formula = "salarioBase - descontos / 2";

        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(3000.0);
        funcionario.setHorasExtras(5.0);
        funcionario.setDescontos(200.0);

        // avaliado da esquerda para a direita: (3000 - 200) / 2 = 1400
        assertEquals(1400.0, funcionario.calcularSalario());
    }

    @Test
    void deveRetornarExcecaoComFormulaInvalida() {
        Empresa.formula = "salarioBase % descontos";

        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(1000.0);
        funcionario.setDescontos(10.0);

        try {
            funcionario.calcularSalario();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }
}
