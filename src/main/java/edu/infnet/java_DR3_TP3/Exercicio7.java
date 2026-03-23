package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio7 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexaoPost = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/10").toURL().openConnection();
        conexaoPost.setRequestMethod("POST");
        HttpUtil.enviarJson(conexaoPost, "{\"name\": \"atualizado\"}");

        int codigoStatusPost = conexaoPost.getResponseCode();
        System.out.println("POST - Código de status: " + codigoStatusPost);
        System.out.println("POST - Resposta: " + HttpUtil.lerResposta(conexaoPost));
        conexaoPost.disconnect();

        HttpURLConnection conexaoGet = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/10").toURL().openConnection();
        conexaoGet.setRequestMethod("GET");

        int codigoStatusGet = conexaoGet.getResponseCode();
        System.out.println("GET - Código de status: " + codigoStatusGet);
        System.out.println("GET - Resposta: " + HttpUtil.lerResposta(conexaoGet));
        conexaoGet.disconnect();
    }
}
