package at;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ServicoEmailFakeTest {

    @Test
    void testEnviarEmail_ArmazenaRegistro() {
        ServicoEmailFake fake = new ServicoEmailFake();

        fake.enviar("teste@exemplo.com", "Olá!");

        Assertions.assertEquals(1, fake.getRegistros().size());
        Assertions.assertTrue(fake.getRegistros().get(0).contains("teste@exemplo.com"));
        Assertions.assertTrue(fake.getRegistros().get(0).contains("Olá!"));
    }
}
