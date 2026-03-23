package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio8 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/10").toURL().openConnection();
        conexao.setRequestMethod("PUT");
        HttpUtil.enviarJson(conexao, "{\"name\": \"atualizado\"}");

        int codigoStatus = conexao.getResponseCode();
        System.out.println("PUT - Código de status: " + codigoStatus);
        System.out.println("PUT - Resposta: " + HttpUtil.lerResposta(conexao));
        conexao.disconnect();
    }
}
