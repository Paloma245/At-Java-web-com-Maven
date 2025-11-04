package at;

import io.javalin.http.Context;

import java.util.ArrayList;
import java.util.List;

public class UsuarioApiController {

    private static List<Usuario> usuarios = new ArrayList<>();

    public static void listarUsuarios(Context ctx) {
        ctx.json(usuarios);
    }

    public static void buscarUsuarioPorId(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                ctx.json(usuario);
                return;
            }
        }
        ctx.status(404).result("Usuário não encontrado");
    }

    public static void criarUsuario(Context ctx) {
        Usuario novoUsuario = ctx.bodyAsClass(Usuario.class);
        novoUsuario.setId((long) (usuarios.size() + 1));
        usuarios.add(novoUsuario);
        ctx.status(201).json(novoUsuario);
    }

    public static void deletarUsuario(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        usuarios.removeIf(usuario -> usuario.getId().equals(id));
        ctx.status(204);
    }
    public static void resetarUsuarios() {
        usuarios.clear();
    }

}
