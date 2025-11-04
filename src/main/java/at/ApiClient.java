package at;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONArray;
import org.json.JSONObject;

public class ApiClient {

    // Questão 10 - GET simples
    public void realizarGetSimples() {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            int statusCode = conexao.getResponseCode();
            System.out.println("Status Code: " + statusCode);

            BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                resposta.append(linha).append("\n");
            }

            leitor.close();
            System.out.println("Body da resposta:");
            System.out.println(resposta.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Questão 11 - GET com parâmetros
    public void buscarPostsPorUsuario(int userId) {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts?userId=" + userId);
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                resposta.append(linha);
            }

            leitor.close();

            JSONArray jsonArray = new JSONArray(resposta.toString());
            System.out.println("Títulos dos posts do usuário " + userId + ":");

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject post = jsonArray.getJSONObject(i);
                System.out.println("- " + post.getString("title"));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Questão 12 - POST com JSON
    public void criarPost(String title, String body, int userId) {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts");
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("POST");
            conexao.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conexao.setDoOutput(true);

            JSONObject novoPost = new JSONObject();
            novoPost.put("title", title);
            novoPost.put("body", body);
            novoPost.put("userId", userId);

            try (OutputStreamWriter writer = new OutputStreamWriter(conexao.getOutputStream(), "UTF-8")) {
                writer.write(novoPost.toString());
            }

            int statusCode = conexao.getResponseCode();
            System.out.println("Status Code: " + statusCode);

            BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                resposta.append(linha).append("\n");
            }

            leitor.close();
            System.out.println("Resposta da API:");
            System.out.println(resposta.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
