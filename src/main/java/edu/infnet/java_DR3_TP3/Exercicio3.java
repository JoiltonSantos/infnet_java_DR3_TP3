package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio3 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/13").toURL().openConnection();
        conexao.setRequestMethod("GET");

        int codigoStatus = conexao.getResponseCode();
        System.out.println("Código de status: " + codigoStatus);

        if (codigoStatus == 404) {
            System.out.println("Entidade não encontrada (404).");
        }

        System.out.println("Resposta: " + HttpUtil.lerErro(conexao));
        conexao.disconnect();
    }
}
