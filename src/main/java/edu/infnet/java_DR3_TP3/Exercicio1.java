package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio1 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities").toURL().openConnection();
        conexao.setRequestMethod("GET");

        int codigoStatus = conexao.getResponseCode();
        System.out.println("Código de status: " + codigoStatus);
        System.out.println("Resposta: " + HttpUtil.lerResposta(conexao));
        conexao.disconnect();
    }
}
