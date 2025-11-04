package at;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import okhttp3.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioApiControllerTest {

    private Javalin app;

    @BeforeEach
    public void setup() {
        app = Javalin.create(config -> {
            config.jsonMapper(new io.javalin.json.JavalinJackson());  // Usa Jackson como JSON Mapper
        });


        app.get("/usuarios", UsuarioApiController::listarUsuarios);
        app.get("/usuarios/{id}", UsuarioApiController::buscarUsuarioPorId);
        app.post("/usuarios", UsuarioApiController::criarUsuario);
        app.delete("/usuarios/{id}", UsuarioApiController::deletarUsuario);


        UsuarioApiController.resetarUsuarios();
    }


    @Test
    public void testCriarUsuarioComSucesso() {
        JavalinTest.test(app, (server, client) -> {
            String json = """
                {
                    "nome": "Paloma Costa",
                    "email": "paloma@example.com"
                }
                """;

            Response response = client.post("/usuarios", json);

            assertEquals(201, response.code());
            assertTrue(response.body().string().contains("Paloma Costa"));
        });
    }


    @Test
    public void testBuscarUsuarioInexistente() {
        JavalinTest.test(app, (server, client) -> {
            Response response = client.get("/usuarios/999");

            assertEquals(404, response.code());
            assertEquals("Usuário não encontrado", response.body().string());
        });
    }
}
