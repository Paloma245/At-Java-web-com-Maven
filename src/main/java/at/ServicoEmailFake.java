package at;

import java.util.ArrayList;
import java.util.List;

public class ServicoEmailFake implements ServicoEmail {

    private final List<String> registros = new ArrayList<>();

    @Override
    public void enviar(String destinatario, String mensagem) {
        registros.add("Para: " + destinatario + " | Msg: " + mensagem);
    }

    public List<String> getRegistros() {
        return registros;
    }
}
