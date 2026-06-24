import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestValidador {

    @Test
    void casoFelizComMascara() {
        assertTrue(Validador.validarCPF("529.982.247-25"));
    }

    @Test
    void casoFelizSemMascara() {
        assertTrue(Validador.validarCPF("52998224725"));
    }

    @Test
    void entradasNulasOuVazias() {
        assertFalse(Validador.validarCPF(null));
        assertFalse(Validador.validarCPF(""));
    }

    @Test
    void espacosExternos() {
        assertTrue(Validador.validarCPF(" 529.982.247-25 "));
    }

    @Test
    void formatosInvalidos() {
        assertFalse(Validador.validarCPF("935.411.347-8"));
        assertFalse(Validador.validarCPF("935.411.347-800"));
        assertFalse(Validador.validarCPF("529.982.247-2X"));
    }

    @Test
    void sequenciasRepetidas() {
        assertFalse(Validador.validarCPF("00000000000"));
        assertFalse(Validador.validarCPF("111.111.111-11"));
    }

    @Test
    void digitosVerificadoresIncorretos() {
        assertFalse(Validador.validarCPF("529.982.247-24"));
        assertFalse(Validador.validarCPF("123.456.789-00"));
    }
}