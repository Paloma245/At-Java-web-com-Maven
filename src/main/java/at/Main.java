package at;

public class Main {
    public static void main(String[] args) {

        ApiClient client = new ApiClient();

        // Questão 10 - GET simples
        // client.realizarGetSimples();

        // Questão 11 - GET com parâmetros
        // client.buscarPostsPorUsuario(1);

        // Questão 12 - POST com JSON
        // client.criarPost("Meu título criado via POST", "Conteúdo do post de teste", 1);

        // Questão 14 - Iniciar servidor Javalin (CRUD de usuários)
        // Obs: Comente se estiver testando somente a API Client
        ServidorJavalin.main(args);
    }
}
