package edu.infnet.java_DR3_TP3;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio12 {

    public static void main(String[] args) throws Exception {
        System.out.println("a) GET todos os itens");
        System.out.println(fazerGet("https://apichallenges.eviltester.com/simpleapi/items"));

        System.out.println("\nb) Gerar ISBN aleatório");
        String respostaIsbn = fazerGet("https://apichallenges.eviltester.com/simpleapi/randomisbn");
        System.out.println(respostaIsbn);

        String isbn = extrairIsbn(respostaIsbn);
        System.out.println("ISBN extraído: " + isbn);

        System.out.println("\nc) Criar item com POST");
        String corpoPost = "{\"type\": \"book\", \"isbn13\": \"" + isbn + "\", \"price\": 5.99, \"numberinstock\": 5}";
        String respostaPost = fazerComCorpo("https://apichallenges.eviltester.com/simpleapi/items", "POST", corpoPost);
        System.out.println(respostaPost);

        String id = extrairId(respostaPost);
        System.out.println("ID extraído: " + id);

        System.out.println("\nd) Atualizar item com PUT");
        String corpoPut = "{\"type\": \"book\", \"isbn13\": \"" + isbn + "\", \"price\": 9.99, \"numberinstock\": 10}";
        System.out.println(fazerComCorpo("https://apichallenges.eviltester.com/simpleapi/items/" + id, "PUT", corpoPut));

        System.out.println("\ne) Remover item com DELETE");
        HttpURLConnection conexaoDelete = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/simpleapi/items/" + id).toURL().openConnection();
        conexaoDelete.setRequestMethod("DELETE");
        System.out.println("DELETE - Código de status: " + conexaoDelete.getResponseCode());
        conexaoDelete.disconnect();
    }

    private static String fazerGet(String endereco) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(endereco).toURL().openConnection();
        conexao.setRequestMethod("GET");
        int codigoStatus = conexao.getResponseCode();
        System.out.println("Código de status: " + codigoStatus);
        String resposta = HttpUtil.lerResposta(conexao);
        conexao.disconnect();
        return resposta;
    }

    private static String fazerComCorpo(String endereco, String metodo, String corpo) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(endereco).toURL().openConnection();
        conexao.setRequestMethod(metodo);
        HttpUtil.enviarJson(conexao, corpo);
        int codigoStatus;
        String resposta;
        try {
            codigoStatus = conexao.getResponseCode();
            resposta = HttpUtil.lerResposta(conexao);
        } catch (IOException e) {
            codigoStatus = conexao.getResponseCode();
            resposta = HttpUtil.lerErro(conexao);
        }
        System.out.println(metodo + " - Código de status: " + codigoStatus);
        conexao.disconnect();
        return resposta;
    }

    private static String extrairId(String json) {
        int inicio = json.indexOf("\"id\":") + 5;
        int fim = json.indexOf(",", inicio);
        return json.substring(inicio, fim).trim();
    }

    private static String extrairIsbn(String json) {
        int inicio = json.indexOf("\"") + 1;
        int fim = json.lastIndexOf("\"");
        if (inicio > 0 && fim > inicio) {
            return json.substring(inicio, fim);
        }
        return json.trim().replaceAll("\"", "");
    }
}
