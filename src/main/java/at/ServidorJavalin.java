package at;

import io.javalin.Javalin;

public class ServidorJavalin {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7000);

        // Endpoint da questão 13
        app.get("/hello", ctx -> ctx.result("Hello, World!"));

        // ✅ Endpoints da Questão 14 com path corrigido ({id})
        app.get("/usuarios", UsuarioApiController::listarUsuarios);
        app.get("/usuarios/{id}", UsuarioApiController::buscarUsuarioPorId);
        app.post("/usuarios", UsuarioApiController::criarUsuario);
        app.delete("/usuarios/{id}", UsuarioApiController::deletarUsuario);

        System.out.println("Servidor rodando em: http://localhost:7000");
    }
}
