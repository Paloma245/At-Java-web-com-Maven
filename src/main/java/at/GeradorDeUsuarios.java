package at;

public class GeradorDeUsuarios {

    public static Usuario criarUsuarioPadrao() {
        return new Usuario("Usuário Teste", "teste@email.com");
    }

    public static Usuario criarUsuarioComNome(String nome) {
        return new Usuario(nome, "custom@email.com");
    }
}
